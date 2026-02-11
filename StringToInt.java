package PST;


public class StringToInt {
    
    static class Converter {
        static void convert(String str) {
           int num = Integer.parseInt(str);
          
            System.out.println("Converted integer value: " + num);
        }
    }

    public static void main(String[] args) {
        
        String str = "567";
        System.out.println("String value: " + str);
        
        
        Converter.convert(str);
    }
}
