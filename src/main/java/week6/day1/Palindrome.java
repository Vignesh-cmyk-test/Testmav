package week6.day1;

public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*
		 * String name = "madam";
		 * 
		 * char[] chars = name.toCharArray();
		 * 
		 * StringBuilder sb = new StringBuilder();
		 * 
		 * for(int i=chars.length-1; i>=0;i--) {
		 * 
		 * sb.append(chars[i]);
		 * 
		 * }
		 * 
		 * if(name.equalsIgnoreCase(sb.toString())) {
		 * 
		 * System.out.println("Palindrome"); }else {
		 * 
		 * System.out.println("Non Palindrome"); }
		 */
		
		
		//Check palindrome
		
		String name = "sir";
		
		char [] chars = name.toCharArray();
		
		StringBuilder str = new StringBuilder();
		
		for(int i=chars.length-1;i>=0;i--) {
			
			str.append(chars[i]);
			
		}
			
			if(name.equals(str.toString())) {
				
				System.out.println("Palindrome");
			}else {
				
				System.out.println("Non-Palindrome");
			}
		}  
			
		}
			
 
		
	 

 
