package ru.vsu.cs.OOP.zavalenkov_a_yu.g14.task1;

import java.util.*;

public class JsonObj {
    private final Map<String,Object> values = new LinkedHashMap<>();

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

    public boolean isInt(String key) {
        return values.get(key) instanceof Integer;
    }
    public boolean isString(String key) {
        return values.get(key) instanceof String;
    }
    public boolean isBoolean(String key) {
        return values.get(key) instanceof Boolean;
    }
}
