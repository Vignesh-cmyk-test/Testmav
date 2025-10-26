package week3.day1;

import java.util.Arrays;

public class Finduplicatenumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	/*	
		() - Constructor - paranthesis bracket - To write input argument
		{ - To solve a problem under method
		}
		[] - Generic/Array 
		}
		
		*/
		//1. Static array
		
		int[] input = {12,24,45,23,67,78,45,23};
		
		/* Need to find the duplicates in the provide input 
		 * Need to iterate - for
		 * Write logic using if condition
		 * print 
		 */
/*		
		//Outer loop
		for (int i = 0; i < input.length; i++) {
			
			//Inner loop
			for (int j = i+1; j < input.length; j++) {
				
				//If input[i] == input[j]
				if (input[i]==input[j]) {
					
					System.out.println(input[i]);
					
				}
				
			}
			
			
		}
		
		*/
		
		//Alternate method

		 Arrays.sort(input);
		
		for (int i = 0; i < input.length-1; i++) {
			
			if (input[i] == input[i+1]) {
				
				System.out.println(input[i]);
				
			}
			
		}

	}

}
