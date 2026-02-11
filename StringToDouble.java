package PST;

public class StringToDouble {
	static class Converter{
		static void convert(String str) {
			  double num = Double.parseDouble(str); 

		
			
			System.out.println("Orginal String value:" +str);
			System.out.println("Converted double value:" +num);
		}
}	
	

	public static void main(String[] args) {
	String str="56.78";
	
	Converter.convert(str);
	}

}
