package ams.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class JsonUtil {
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    // read a list of objects from file, return empty list on error or missing file
    public static <T> List<T> readList(String path, Class<T> clazz) {
        File f = new File(path);
        if (!f.exists()) {
            return new ArrayList<>();
        }

        try (Reader reader = new FileReader(f)) {
            Type listType = TypeToken.getParameterized(List.class, clazz).getType();
            List<T> list = gson.fromJson(reader, listType);
            if (list == null) return new ArrayList<>();
            return list;
        } catch (Exception e) {
            System.out.println("JsonUtil.readList error for " + path + " : " + e.getMessage());
            return new ArrayList<>();
        }
    }

    // write list to file (overwrites)
    public static <T> void writeList(String path, List<T> list) {
        try {
            File f = new File(path);
            File parent = f.getParentFile();
            if (parent != null && !parent.exists()) parent.mkdirs();

            try (Writer writer = new FileWriter(f)) {
                gson.toJson(list, writer);
            }
        } catch (Exception e) {
            System.out.println("JsonUtil.writeList error for " + path + " : " + e.getMessage());
        }
    }
}
