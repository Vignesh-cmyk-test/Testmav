package week4.day1;

import java.util.HashMap;
import java.util.Map;

public class Findalloccurences {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/* Need to find how many times duplicates are present
		 * Output: M = 1, a=1,p=2,e=1,d=1
		 * 
		 */
		
		String name = "Mappedep";
		
		Map<Character,Integer> map = new HashMap<Character,Integer>();
		
		char[] charArray = name.toCharArray();
		
		for (int i = 0; i < charArray.length; i++) {
			
			
			if (map.containsKey(charArray[i])) {
				
				Integer value = map.get(charArray[i]);
				
				int newvalue = value+1;
				
				map.put(charArray[i], newvalue);
				
			} else {
				
				map.put(charArray[i], 1);
			}
					
		}
		
		System.out.println(map);

	}

}
