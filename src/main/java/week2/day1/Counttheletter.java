package week2.day1;

import java.util.Iterator;

public class Counttheletter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/* Text = motivate
		 * Need to run code to find the duplicates in the text 
		 */
		
	String text = "motivatetee";
		
		//Pass the variable that need to be found
		char search = 'e';
		
		//Count of the variable at starting
		int count = 0;
		
		//Need to split into characters	
		char[] charArray = text.toCharArray();
		
		//Run loop
		for (int i = 0; i < charArray.length; i++) {
			
			//Confirm whether it equals the search character
			if (charArray[i] == search ) {
				
				//To find count iterate the number
				
				count++;
				//break;
			}
			
		}
		
		System.out.println(search +" = "+count);
		

		
	}

}
