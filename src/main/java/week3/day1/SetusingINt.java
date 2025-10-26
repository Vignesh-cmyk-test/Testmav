package week3.day1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class SetusingINt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/* Multiple numbers with duplicates
		 * Remove the duplicates
		 * Number match case
		 */
		
		int[] numbers = {10,12,15,17,12,1,4,5,9,1,3,14,76,56,67,76,2,6,7,8};
		
		Set<Integer> unique = new TreeSet<Integer>();
		
		for (int i = 0; i < numbers.length; i++) {
			
			unique.add(numbers[i]);
			
		}
		
		System.out.println(unique);
		
		//Use the get command to find the data
		
		List<Integer> allnumber = new ArrayList<Integer>(unique);
		
		//To find the first missing number
		for (int i = 1; i <= allnumber.size(); i++) {
			
			if (i != allnumber.get(i-1) ) {
				
				System.out.println(i);
				break;
			}
	
		}

	}

}