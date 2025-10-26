package week4.day1;

import java.util.HashMap;
import java.util.Map;

public class Mapping {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*Mapping 
		 *  To handle multiple data mapping is used 
		 *  Product = price mapping 
		 *  Employee  = Employee ID
		 * Two different data's collorabate together & mapped 
		 *
		 *Types of maps 
		 *  1. HashMap  (Backend)
		 *  2. LinkedHashMap (Order as per user provided)
		 *  3. TreeMap (Alphabhetical order based output)
		 *  
		 * 1. put 
		 * 2. remove
		 * 3. size
		 * 4. contains
		 * 5. isEmpty
		 * 6. clear 
		 * 7. get
		 */
		//String = Key,  Integer = Value
		
		
		Map<String,Integer> cars = new HashMap<String,Integer>();
		
		cars.put("Swift", 500000);
		cars.put("Ford", 600000);
		cars.put("Bolero", 780000);
		cars.put("Venue", 800000);
		cars.put("Audi", 9000000);
		
		
		//cars.remove("Bolero");
		
		int size = cars.size();
		
		System.out.println(size);
		
		System.out.println(cars.get("Audi"));
		
		//Yes or No based on Key input 
		System.out.println(cars.containsKey("Bolero"));
		
		//Yes or No based on Value input 
		System.out.println(cars.containsValue(400000));
		
		System.out.println(cars.isEmpty());
		
		
		//cars.clear();
		
		System.out.println(cars.get("Swift"));
		
		System.out.println(cars);
		
		
		
		
	}

}
