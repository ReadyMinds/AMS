package ams.utils;

import java.util.UUID;

public class IdGenerator {
    public static String generate(String prefix) {
        String id = UUID.randomUUID().toString().replace("-", "").substring(0, 8);
        return prefix + "_" + id;
    }
}
