package ru.vsu.cs.OOP.zavalenkov_a_yu.g14.PrettyPrint;

public class JsonParser {

    private final String text;
    private int current;

    public JsonParser(String text) {
        if (text == null) {
            throw new NullException("строка не может быть null");
        }
        this.text = text;
        this.current = 0;
    }

    private boolean isEnd() {
        return current >= text.length();
    }

    private char currentChar() {
        if (isEnd()) {
            throw new IndexOutBoundsException("Неожиданный конец строки");
        }
        return text.charAt(current);
    }

    private void skipSpace() {
        while (!isEnd()) {
            char symbol = currentChar();
            if (symbol == ' ' || symbol == '\n' || symbol == '\r' || symbol == '\t') {
                current++;
            } else {
                break;
            }
        }
    }


    private void expect(char expected) {
        skipSpace();
        char actual = currentChar();
        if (actual != expected) {
            throw new TypeException(" ожидался символ " + expected + ", но найден " + actual);
        }
        current++;
    }

    private String parseString() {
        expect('"');
        StringBuilder result = new StringBuilder();

        while (true) {
            char symbol = currentChar();
            current++;

            if (symbol == '"') {
                return result.toString();
            }
            if (symbol == '\\') {
                char escaped = currentChar();
                current++;

                switch (escaped) {
                    case '"':
                        result.append('"');
                        break;
                    case '\\':
                        result.append('\\');
                        break;
                    case '/':
                        result.append('/');
                        break;
                    case 'b':
                        result.append('\b');
                        break;
                    case 'f':
                        result.append('\f');
                        break;
                    case 'n':
                        result.append('\n');
                        break;
                    case 'r':
                        result.append('\r');
                        break;
                    case 't':
                        result.append('\t');
                        break;
                    default:
                        throw new ParseException("Ошибка парсинга");
                }
            } else {
                result.append(symbol);
            }
        }
    }
    private int parseInt() {
        skipSpace();
        int sign = 1;
        int result = 0;

        if (currentChar() == '-') {
            sign = -1;
            current++;
        }
        while (!isEnd()) {
            char symbol = currentChar();
            if (symbol < '0' || symbol > '9') {
                break;
            }
            int digit = "0123456789".indexOf(symbol);
            result = result * 10 + digit;
            current++;
        }
        return result * sign;
    }

    private Object parseLiteral() {
        skipSpace();
        String word = "";

        while (!isEnd()) {
            char symbol = currentChar();
            if (symbol < 'a' || symbol > 'z') {
                break;
            }
            word = word + symbol;
            current++;
        }
        switch (word) {
            case "true":
                return true;
            case "false":
                return false;
            case "null":
                return null;
            default:
                throw new ParseException(word);
        }
    }

    private JsonObj parseObject() {
        JsonObj object = new JsonObj();
        expect('{');
        skipSpace();
        if (currentChar() == '}') {
            current++;
            throw  new NullException("Строка пустая");
        }

        while (true) {
            String key = parseString();
            expect(':');
            Object value = parseValue();
            object.put(key, value);
            skipSpace();
            char symbol = currentChar();

            if (symbol == '}') {
                current++;
                return object;
            }
            if (symbol != ',') {
                throw new ParseException("ожидалась ',' или '}'");
            }
            current++;
        }
    }

    private JsonArray parseArray() {
        JsonArray array = new JsonArray();
        expect('[');
        skipSpace();
        if (currentChar() == ']') {
            current++;
            return array;
        }

        while (true) {
            Object value = parseValue();
            array.add(value);
            skipSpace();
            char symbol = currentChar();

            if (symbol == ']') {
                current++;
                return array;
            }
            if (symbol != ',') {
                throw new ParseException("Ожидалась ',' или ']'");
            }
            current++;
        }
    }

    private Object parseValue() {
        skipSpace();
        char symbol = currentChar();
        
        if (symbol == '"') {
            return parseString();
        }
        if (symbol == '-' || (symbol >= '0' && symbol <= '9')) {
            return parseInt();
        }
        if (symbol == 't' || symbol == 'f' || symbol == 'n') {
            return parseLiteral();
        }
        if (symbol == '{') {
            return parseObject();
        }
        if (symbol == '[') {
            return parseArray();
        }
        throw new TypeException("Не известный тип данных");
    }

    public JsonObj parseDocument() {
        return parseObject();
    }
}