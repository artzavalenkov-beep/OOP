package ru.vsu.cs.OOP.zavalenkov_a_yu.g14.PrettyPrint;

public class JsonDoc {
    private final JsonObj root;

    public JsonDoc(String json) {
        JsonParser parser =  new JsonParser(json);
        this.root = parser.parseDocument();
    }
    public JsonObj getRoot() {
        return root;
    }
}
