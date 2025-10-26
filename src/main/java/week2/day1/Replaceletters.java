package week2.day1;

import java.util.Iterator;

public class Replaceletters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String input = "Testerasiofghu";
		
	/*	//Remove the vowels (a,e,i,o,u)
		//Just remove the char
		
        String replaceAll = input.replaceAll("[aeiou]", " ");
		
		System.out.println(replaceAll); */
		
		//Alternate solution
		char[] charArray = input.toCharArray();
		
		for (int i = 0; i < charArray.length; i++) {
			
			if (charArray[i] == 'a' || charArray[i] == 'e' || charArray[i] == 'i' || charArray[i] == 'o' || charArray[i] == 'u'){
			
				
		}else {
			System.out.print(charArray[i]);
		}
			
		}
		
		

	}

}
