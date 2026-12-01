package ru.vsu.cs.OOP.zavalenkov_a_yu.g14.PrettyPrint;

import java.util.*;

public class JsonArray {
    private final List<Object> values = new ArrayList<>();

    public int size() {
        return values.size();
    }

    public void add(Object value) {
        values.add(value);
    }

    private  Object getValue(int index) {
        if (index >= values.size() || index < 0) {
            throw new IndexOutBoundsException("индекс" + index + " выходит за границы массива" +values.size());
        }
        return values.get(index);
    }
    public int getInt(int index) {
        Object value = getValue(index);
        if (value == null) {
            throw new NullException("Элемент с индексом " + index + " равен null");
        }
        if (!(value instanceof Integer)) {
            throw new TypeException("Элемент с индексом " + index + ": ожидался int");
        }
        else  {
            return (Integer) value;
        }
    }

    public String getString(int index) {
        Object value = getValue(index);
        if (value == null) {
            throw new NullException("Элемент с индексом " + index + " равен null");
        }
        if (!(value instanceof String)) {
            throw new TypeException("Элемент с индексом " + index + ": ожидалась String");
        }
        else {
            return (String) value;
        }
    }

    public boolean getBoolean(int index) {
        Object value = getValue(index);
        if (value == null) {
            throw new NullException("Элемент с индексом " + index + " равен null");
        }
        if (!(value instanceof Boolean)) {
            throw new TypeException("Элемент с индексом " + index + ": ожидался boolean");
        }
        else {
            return (Boolean) value;
        }
    }

    public JsonObj getObject(int index) {
        Object value = getValue(index);
        if (value == null) {
            throw new NullException("Значение ключа = null");
        }
        if (value instanceof JsonObj) {
            return (JsonObj) value;
        }
        else {
            throw new TypeException("Ключ" + index + "ожидался другой тип");
        }
    }

    public JsonArray getArray(int index) {
        Object value = getValue(index);
        if (value == null) {
            throw new NullException("Значение ключа = null");
        }
        if (value instanceof JsonArray) {
            return (JsonArray) value;
        }
        else {
            throw new TypeException("Ключ" + index + "ожидался другой тип");
        }
    }

    public boolean isInt(int index) {
        if (index < 0 || index >= values.size()) {
            return false;
        }
        Object value = values.get(index);
        if (value instanceof Integer) {
            return true;
        }
        return false;
    }

    public boolean isString(int index) {
        if (index < 0 || index >= values.size()) {
            return false;
        }
        Object value = values.get(index);
        if (value instanceof String) {
            return true;
        }
        return false;
    }

    public boolean isBoolean(int index) {
        if (index < 0 || index >= values.size()) {
            return false;
        }
        Object value = values.get(index);
        if (value instanceof Boolean) {
            return true;
        }
        return false;
    }

    public boolean isObject(int index) {
        if (index < 0 || index >= values.size()) {
            return false;
        }
        Object value = values.get(index);
        if (value instanceof JsonObj) {
            return true;
        }
        return false;
    }

    public boolean isArray(int index) {
        if (index < 0 || index >= values.size()) {
            return false;
        }
        Object value = values.get(index);
        if (value instanceof JsonArray) {
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        String result = "[";

        for (int i = 0; i < values.size(); i++) {
            if (i > 0) {
                result += ",";
            }
            Object value = values.get(i);
            if (value == null) {
                result += "null";
            } else if (value instanceof String) {
                result += "\"" + value + "\"";
            } else {
                result += value.toString();
            }
        }
        result += "]";
        return result;
    }
}
