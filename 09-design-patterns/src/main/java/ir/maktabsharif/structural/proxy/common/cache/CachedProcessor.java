package ir.maktabsharif.structural.proxy.common.cache;

import java.util.HashMap;
import java.util.Map;

public class CachedProcessor extends Processor {
    private final Map<Integer, Integer> cache = new HashMap<>();

    @Override
    public int process(int num) {
        Integer result = cache.get(num);
        if (result == null) {
            result = super.process(num);
            cache.put(num, result);
        }
        return result;
    }
}