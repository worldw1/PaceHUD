package dev.worldw1.pacehud;

import java.io.IOException;
import java.nio.file.Files;
import java.util.Properties;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

public final class PaceHUD implements ClientModInitializer {
    private final Properties config = new Properties();
    private int number(String key,int fallback) {
        try { return Integer.decode(config.getProperty(key)); }
        catch (RuntimeException invalid) { return fallback; }
    }
    public void onInitializeClient() {
        var path = FabricLoader.getInstance().getConfigDir().resolve("pacehud.properties");
        config.setProperty("color","0x78E9CE");
        config.setProperty("x","8"); config.setProperty("y","8");
        config.setProperty("fps","true"); config.setProperty("sprint","true");
        config.setProperty("background","true");
        config.setProperty("average","false");
        config.setProperty("warnBelow","0");
        try {
            if (Files.exists(path)) {
                try(var input=Files.newInputStream(path)) { config.load(input); }
            } else {
                try(var output=Files.newOutputStream(path)) { config.store(output,"PaceHUD - edit while Minecraft is closed"); }
            }
        } catch (IOException | IllegalArgumentException error) {
            System.err.println("PaceHUD config: "+error.getMessage());
        }
        int warnBelow=number("warnBelow",0);
        int color=0xff000000 | number("color",0x78e9ce);
        int left=number("x",8), top=number("y",8);
        boolean fps=Boolean.parseBoolean(config.getProperty("fps"));
        boolean sprint=Boolean.parseBoolean(config.getProperty("sprint"));
        boolean background=Boolean.parseBoolean(config.getProperty("background"));
        boolean average=Boolean.parseBoolean(config.getProperty("average"));
        FrameStats stats=new FrameStats();
        if(average && fps) net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.END_CLIENT_TICK.register(mc->{
            if(mc.player==null)stats.clear();
            else if(mc.player.tickCount%5==0)stats.add(mc.getFps());
        });
        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("pacehud","readout"),(gui,time)->{
            var mc=Minecraft.getInstance();
            if(mc.player==null || mc.screen!=null || mc.player.isSpectator() || mc.options.hideGui || (!fps && !sprint)) return;
            var text=new java.util.StringJoiner("  |  ");
            if(fps) text.add(average ? stats.average()+" avg FPS" : mc.getFps()+" FPS");
            if(sprint) {
                boolean toggle=mc.options.toggleSprint().get();
                String key=mc.options.keySprint.isDown() ? "ON":"OFF";
                text.add((toggle?"Toggle ":"Hold ")+key);
                text.add(mc.player.isSprinting()?"Sprinting":"Not sprinting");
            }
            String line=text.toString();
            int width=mc.font.width(line);
            int x=Math.max(4,Math.min(left,gui.guiWidth()-width-4));
            int y=Math.max(4,Math.min(top,gui.guiHeight()-13));
            if(background) gui.fill(x-4,y-3,x+width+4,y+11,0xb5101520);
            gui.drawString(mc.font,line,x,y,fps && (average?stats.average():mc.getFps())<warnBelow ? 0xffff806e : color,true);
        });
    }
}
