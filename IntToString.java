package PST;

import PST.StringToInt.Converter;

public class IntToString {
	static class Convert {
		static void Converter(Integer num) {
		String str = Integer.toString(num);
		System.out.println("Converted string value: " +str);
		
		}
	}
    public static void main(String[] args) {

        String num = "789";
        
        
        System.out.println("Integer value:" +num);
        
        Converter.convert(num);
    }
}
        
        
       
       
