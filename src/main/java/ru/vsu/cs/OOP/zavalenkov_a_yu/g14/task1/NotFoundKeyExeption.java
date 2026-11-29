package ru.vsu.cs.OOP.zavalenkov_a_yu.g14.task1;

public class NotFoundKeyExeption extends RuntimeException{
    public NotFoundKeyExeption(String message){
        super(message);
    }
}
