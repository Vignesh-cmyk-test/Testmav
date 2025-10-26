package week4.day1;

import java.util.HashMap;
import java.util.Map;

public class Findallnumberoccurence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] data = {3,6,7,3,8,9,21,56,66,11,9,66};
		
		Map<Integer,Integer> map = new HashMap<Integer,Integer>();
		
	/*	for (int i = 0; i < data.length; i++) {
	 * 
			int j = data[i];
			
			if (map.containsKey(j)) {
				
				Integer value = map.get(j);
				
				int newvalue = value+1;
				
				map.put(j, newvalue);
				
			} else {
				
				map.put(j, 1);
			}

		}
		
		System.out.println(map); */
		
		for (int i = 0; i < data.length; i++) {
			
			map.put(data[i], map.getOrDefault(data[i], 0)+1);
			
		}
		
		System.out.println(map);
		

	}

 }
