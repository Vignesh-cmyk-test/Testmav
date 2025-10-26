package week4.day1;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Findoccurencesofnames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*Need to find the duplicate names & get how many times it is present 
		 * 
		 * 
		 */
		
		String [] names = {"Rahul","David","Rahul","Arul","Arul","Srini","Arul"};
		
		
		Map<String,Integer> map = new HashMap<String,Integer>();
		
		
		for (String name : names) {
			
			map.put(name, map.getOrDefault(name, 0)+1);
			
		}
		
		//System.out.println(map);
		
		int duplicatecount = 0;
		
		for (Map.Entry<String, Integer> entry : map.entrySet()) {
			String key = entry.getKey();
			Integer val = entry.getValue();
			
			if (entry.getValue()>1) {
				
				System.out.println(entry.getKey()+" :appears: "+ entry.getValue());
				
				duplicatecount++;
				
			}
			
			if (duplicatecount == 0) {
				
				System.out.println("No duplicates names");
				
			}
			
		}
		
		
		
		

	}

}
