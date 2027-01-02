package dev.worldw1.pacehud;

final class FrameStats {
    private final int[] values = new int[20];
    private int cursor, count, total;
    void add(int fps) {
        total -= values[cursor];
        values[cursor] = Math.clamp(fps,0,100000);
        total += values[cursor];
        cursor = (cursor+1)%values.length;
        count = Math.min(count+1, values.length);
    }
    int average() {return count==0 ? 0 : Math.round((float)total/count);}
    void clear() {java.util.Arrays.fill(values,0);cursor=count=total=0;}
}
