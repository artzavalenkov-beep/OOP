package ru.vsu.cs.OOP.zavalenkov_a_yu.g14.PrettyPrint;

import java.util.*;

public class JsonObj {
    private final Map<String,Object> values = new LinkedHashMap<>();

    void put(String key, Object value) {
        values.put(key, value);
    }

    private Object getValue(String key){
        if(!values.containsKey(key)){
            throw new NotFoundKeyExeption("ключ не найден");
        }
        else{
            return values.get(key);
        }

    }

    public int getInt(String key){
        Object  value = getValue(key);
        if(value == null){
            throw new RuntimeException("Ключ = null");
        }
        if(value instanceof Integer){
            return (Integer)value;
        }
        else{
            throw new TypeException("Ключ" + key + "ожидался другой тип");
        }
    }

    public String getString(String key) {
        Object value = getValue(key);
        if (value == null) {
            throw new RuntimeException("Ключ = null");
        }
        if (value instanceof String) {
            return (String) value;
        } else {
            throw new TypeException("Ключ" + key + "ожидался другой тип");
        }
    }

    public Boolean getBoolean(String key) {
        Object value = getValue(key);
        if (value == null) {
            throw new RuntimeException("Ключ = null");
        }
        if (value instanceof Boolean) {
            return (Boolean) value;
        } else {
            throw new TypeException("Ключ" + key + "ожидался другой тип");
        }
    }

    public JsonObj getObject(String key) {
        Object value = getValue(key);
        if (value == null) {
            throw new NullException("Значение ключа = null");
        }
        if (value instanceof JsonObj) {
            return (JsonObj) value;
        }
        else {
            throw new TypeException("Ключ" + key + "ожидался другой тип");
        }
    }

    public JsonArray getArray(String key) {
        Object value = getValue(key);
        if (value == null) {
            throw new NullException("Значение ключа = null");
        }
        if (value instanceof JsonArray) {
            return (JsonArray) value;
        }
        else {
            throw new TypeException("Ключ" + key + "ожидался другой тип");
        }
    }

    public boolean isInt(String key) {
        Object value = getValue(key);
        if (value instanceof Integer) {
            return true;
        }
        else {
            return false;
        }
    }

    public boolean isString(String key) {
        Object value = getValue(key);
        if (value instanceof String) {
            return true;
        } else {
            return false;
        }
    }

    public boolean isBoolean(String key) {
        Object value = getValue(key);
        if (value instanceof Boolean) {
            return true;
        } else {
            return false;
        }
    }

    public boolean isObject(String key) {
        Object value = getValue(key);
        if (value instanceof JsonObj) {
            return true;
        }
        else {
            return false;
        }
    }

    public boolean isArray(String key) {
        Object value = getValue(key);
        if (value instanceof JsonArray) {
            return true;
        }
        else {
            return false;
        }
    }

    @Override
    public String toString() {
        String result = "{";
        boolean first = true;

        for (String key : values.keySet()) {
            if (!first) {
                result += ",";
            }
            first = false;
            Object value = values.get(key);
            result += "\"" + key + "\":";
            if (value == null) {
                result += "null";
            } else if (value instanceof String) {
                result += "\"" + value + "\"";
            } else {
                result += value.toString();
            }
        }
        result += "}";
        return result;
    }
}
