package com.ffucks.util;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public class ReflectionUtils {

    private static final Map<String, Method> methodCache = new HashMap<>();

    public static void setWithCache(Object target, String methodName, Object value) throws Exception {
        String key = target.getClass().getName() + "#" + methodName;
        Method method = methodCache.get(key);

        if (method == null) {
            method = target.getClass().getMethod(methodName, value.getClass());
            method.setAccessible(true);
            methodCache.put(key, method);
        }

        method.invoke(target, value);
    }

    public static void setWithoutCache(Object target, String methodName, Object value) throws Exception {
        Method method = target.getClass().getMethod(methodName, value.getClass());
        method.setAccessible(true);
        method.invoke(target, value);
    }
}
