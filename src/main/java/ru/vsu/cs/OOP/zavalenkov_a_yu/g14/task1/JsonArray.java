package ru.vsu.cs.OOP.zavalenkov_a_yu.g14.task1;

import java.util.*;

public class JsonArray {
    private final List<Object> values = new ArrayList<>();

    public int size() {
        return values.size();
    }

    private  Object getValue(int index) {
        if (index >= values.size() || index < 0) {
            throw new IndexOutBoundsException("индекс" + index + " выходит за границы массива" +values.size());
        }
        return values.get(index);
    }
}
