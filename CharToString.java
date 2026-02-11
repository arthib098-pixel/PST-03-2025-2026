package PST;

public class CharToString {

    static class Converter {
        static void convert(char c) {
            String str1 = String.valueOf(c);
            System.out.println("Converted String: " + str1);
        }
    }

    public static void main(String[] args) {
        char ch = 'a';
        Converter.convert(ch);
    }
}
