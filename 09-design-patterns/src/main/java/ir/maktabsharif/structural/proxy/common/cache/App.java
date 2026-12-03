package ir.maktabsharif.structural.proxy.common.cache;

class App {
    void main() {
        Processor processor = new CachedProcessor();
        IO.println(processor.process(2));
        IO.println(processor.process(2));
        IO.println(processor.process(3));
        IO.println(processor.process(3));
        IO.println(processor.process(5));
        IO.println(processor.process(5));
        IO.println(processor.process(5));
    }
}