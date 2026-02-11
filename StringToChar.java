package PST;

public class StringToChar {
	


    static class Converter {
        static void convert(char c) {
            String str1 = String.valueOf(c);
            System.out.println("Converted String: " + str1);
        }
    }

   

	public static void main(String[] args) {
		String str ="r";
		char ch = str.charAt(0);   
        Converter.convert(ch);
    }
}