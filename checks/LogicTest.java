package dev.worldw1.pacehud;

public class LogicTest {
    public static void main(String[] args) {
        var stats=new FrameStats();
        assert stats.average()==0;
        stats.add(60);stats.add(120);
        assert stats.average()==90;
        for(int i=0;i<19;i++)stats.add(120);
        assert stats.average()==120;
        stats.clear();
        assert stats.average()==0;
    }
}
