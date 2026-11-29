package ru.vsu.cs.OOP.zavalenkov_a_yu.g14.task1;

import java.util.*;

public class JsonObj {
    private final Map<String,String> values = new LinkedHashMap<>();

    private Object getValue(String key){
        if(!values.containsKey(key)){
            throw new NotFoundKeyExeption("ключ не найден");
        }
        else{
            return values.get(key);
        }
    }

}
