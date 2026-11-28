package ru.vsu.cs.OOP.zavalenkov_a_yu.g14.task1;

import java.util.*;

public class JsonObj {
    private final Map<String,String> values = new LinkedHashMap<>();

    public void put(String key, String value) {
        values.put(key, value);
    }
    public String getString(String key) {
        String value = values.get(key);

        if (value == null) {
            throw new IllegalArgumentException("ключ не найден: "+key);
        }
        return value;
    }
    public int getInt(String key) {
        String value = getString(key);

        try {

    }
}
