package week3.day1;

import java.util.HashSet;
import java.util.Set;

public class Removedupsfortwoinputs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/* First need to pass through set array
		 * Then compare the two set arrays
		 * for loop 
		 * Based on comparison - identify common names & remove it 
		 */
		
		//Input 1
		String [] input1 = {"David","Ramesh","Ravi","David","Mani"};
		
		//Input 2
		String [] input2 = {"Rahul","Ramesh","Mani","anand","Beckam","Rahul"};
		
		//Create set arrays for two inputs
		Set<String> set1 = new HashSet<String>();
		
		Set<String> set2 = new HashSet<String>();
		
		//Iterate the inputs 
		
		for (String name1 : input1) {
			
			set1.add(name1);
			
		}
		
		System.out.println(set1);
		
		for (String name2 : input2) {
			
			set2.add(name2);
			
		}
		
		System.out.println(set2);
		
		//Find duplicate - Create a set & add the existing set to this set
		Set<String> duplicate = new HashSet<String>(set1);
		
		//It retains all  the common data - using retainAll method
		duplicate.retainAll(set2);
		
		System.out.println(duplicate);
		
		//Remove all the duplicates from set - Only common data are removed
		set1.removeAll(duplicate);
		set2.removeAll(duplicate);
		
		
		for (String names1 : set1) {
			
			System.out.println(names1);
			
		}
		
		for (String names2 : set2) {
			
			System.out.println(names2);
			
		}

	}

}
