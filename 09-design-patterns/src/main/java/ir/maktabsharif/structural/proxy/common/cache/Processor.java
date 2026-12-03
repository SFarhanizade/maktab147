package ir.maktabsharif.structural.proxy.common.cache;

public class Processor {
    public int process(int num) {
        IO.println("real process");
        return num * 2;
    }
}