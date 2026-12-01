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

    @Override
    public String toString() {
        PrettyJson format = new PrettyJson("    ", "\n");
        return format.format(root.toString());
    }

    public void print() {
        System.out.println(toString());
    }
}
