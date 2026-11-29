package ru.vsu.cs.OOP.zavalenkov_a_yu.g14.task1;

import java.util.*;

public class JsonObj {
    private final Map<String,String> values = new LinkedHashMap<>();

    public void put(String key, String value) {
        values.put(key, value);
    }
}
