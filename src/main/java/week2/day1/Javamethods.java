package week2.day1;

public class Javamethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	//	1. Store the text - String literal
		String company = "Accenture Is Good comPany";
		System.out.println(company);
		
	//	2. String object 		
		String var = new String("Google is a very good company");
		System.out.println(var);
		
  // 3. Get the length of the text
		int length = company.length();
		
		int length2 = var.length();
		
		System.out.println("String object:" + length2);
		
		System.out.println("String literal:" + length);
		
	//4. To charArray
		char[] charArray = var.toCharArray();
		
		System.out.println(charArray);
		
	//5. Convert to lowercase
		String lowerCase = company.toLowerCase();
		
		System.out.println(lowerCase);
		
		//6. Convert to uppercase
		
		String upperCase = company.toUpperCase();
		
		System.out.println(upperCase);
		
		//6. .Contains method 
		
		boolean contains = company.contains("Is");
		
		System.out.println("Check whether the text is present:" + contains);
		
		//7. String ends with 
		boolean endsWith = company.endsWith("anY");
		
		System.out.println(endsWith);
		
		//8. Starts with 
		boolean startsWith = var.startsWith("Google");
		
		System.out.println(startsWith);
		
		//9 Find the index of the character 
		
		int indexOf = company.indexOf('c');
		
		System.out.println(indexOf);
		
		//10. Exact match - with case sensitivity
		boolean equals = company.equals("Accenture Is Good ComPany");
		
		System.out.println(equals);
		
		//11. Equals Ignore case
		boolean equalsIgnoreCase = company.equalsIgnoreCase("accenture is Good ComPany");
		
		System.out.println(equalsIgnoreCase);
		
		//12. Character resides at index - CharAt
		char charAt = company.charAt(11);
		
		System.out.println(charAt);
		
		//13. Replace
		String replace = company.replace('A', 'B').replace('c', 'x').replace('t', 'y');
		System.out.println(replace);
		
		//14.Replace All 
		
		String replaceAll = var.replaceAll("[Ggy]", "O");
		
		System.out.println(replaceAll);
		
		//15. Find last index of a provided test
		
		int len = company.length()-1;
		
		System.out.println(len);
		
		//16 Data.split 
		String[] split = company.split(" ");
		
		
	}

}
