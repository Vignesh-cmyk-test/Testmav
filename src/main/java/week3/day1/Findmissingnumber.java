package week3.day1;

import java.util.Arrays;

public class Findmissingnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		//Find the missing number 
		/* Sort the array
		 * Iteterate
		 * Wrire logic 
		 * print 
		 * break;
		 * 1,2,3,4,5,6,7,9
		
		7+1 =8
		
		8==9
		Print this number
		 * 
		 */
		
		
		int [] num = {2,3,5,9,6,7,4,1};
		
		
		 Arrays.sort(num);
		 
		 //iterate each number 
		 for (int i = 0; i < num.length; i++) {
			 
			 if (num[i]+1 != num[i+1]) {
				 
				 System.out.println(num[i]+1);
				 
				 break;
				
			}
			
		}

	}

}
