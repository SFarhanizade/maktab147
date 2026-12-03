package ir.maktabsharif.structural.proxy.jdk;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Map;

public class DynamicInvocationHandler implements InvocationHandler {

    private final Map<?, ?> map;

    public DynamicInvocationHandler(Map<?, ?> map) {
        this.map = map;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args)
            throws Throwable {
        var start = System.nanoTime();
        Object result = method.invoke(map, args);
        var end = System.nanoTime();

        IO.println("method[%s] - took %dms".formatted(method.getName(), (int) ((end - start) * Math.pow(10, -6))));
        return result;
    }
}