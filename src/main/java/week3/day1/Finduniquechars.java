package week3.day1;

import java.util.HashSet;
import java.util.Set;

public class Finduniquechars {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*
		 * 
		 * Input = TesTed - need to find the unique chars
		 */
		
		String input = "TesTedr";
		
		Set<Character> unique = new HashSet<Character>();
		
		char[] charArray = input.toCharArray();
		
		for (int i = 0; i < charArray.length; i++) {
			
			if (!unique.add(charArray[i])) {
				
				unique.remove(charArray[i]);
			}
			
			
		}
		
		System.out.println(unique);

	    }

    }
