package com.ffucks;

import com.ffucks.model.Person;
import com.ffucks.util.ReflectionUtils;

public class Application {

    public static void main(String[] args) throws Exception {
        Person p = new Person();
        int iterations = 1_000_000;

        long startNoCache = System.currentTimeMillis();
        for (int i = 0; i < iterations; i++) {
            ReflectionUtils.setWithoutCache(p, "setName", "Fabio");
        }
        long timeNoCache = System.currentTimeMillis() - startNoCache;

        long startWithCache = System.currentTimeMillis();
        for (int i = 0; i < iterations; i++) {
            ReflectionUtils.setWithCache(p, "setName", "Fabio");
        }
        long timeWithCache = System.currentTimeMillis() - startWithCache;

        System.out.println("No Cache: " + timeNoCache + " ms");
        System.out.println("With cache: " + timeWithCache + " ms");
        System.out.printf("It is: %.2fx faster%n", (double) timeNoCache / timeWithCache);
    }
}
