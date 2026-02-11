package PST;

public class DoubleToString {
	static class Converter {
		static void  convert(double num) {
			String str = Double.toString(num);

            System.out.println("Original double value: " + num);
            System.out.println("Converted String value: " + str);
			
		}
	}
	
	
	
	

	public static void main(String[]args) {
		
		double num =23.45;
		  Converter.convert(num);
		
	}
}
	
