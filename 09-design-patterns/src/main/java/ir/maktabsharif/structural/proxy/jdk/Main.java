package ir.maktabsharif.structural.proxy.jdk;

import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;

public class Main {
    void main() {
        Map<String, String> proxyMap = (Map<String, String>) Proxy.newProxyInstance(
                Main.class.getClassLoader(), new Class[]{Map.class},
                new DynamicInvocationHandler(new HashMap<>()));

        proxyMap.put("1", "a");
        proxyMap.put("2", "b");
        proxyMap.put("3", "c");
        proxyMap.put("4", "d");
        proxyMap.get("1");

        IO.println(proxyMap);
    }
}
