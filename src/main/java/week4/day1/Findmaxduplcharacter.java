package week4.day1;

import java.util.HashMap;
import java.util.Map;

public class Findmaxduplcharacter {

	private static char charAt;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/* T=2
		 * e =3
		 * 
		 * Need to find maximum duplicate character & print
		 * 
		 * 
		 */
		
		String name = "TesTeT";
		
	Map<Character, Integer> map = new HashMap<Character, Integer>();
		
		int maxvalue = 0;
		
		char[] charArray = name.toCharArray();
		
		for (int i = 0; i < charArray.length; i++) {
			
			char c = charArray[i];
			
			map.put(c, map.getOrDefault(c, 0)+1);
			
			Integer number = map.get(c);
			
			if(number>maxvalue) {
				
				 charAt = c;
				 
				maxvalue = number;
				
			}		
		}
		
		System.out.println(charAt);	
	}

}
