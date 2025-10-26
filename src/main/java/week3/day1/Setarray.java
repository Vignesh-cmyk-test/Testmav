package week3.day1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Setarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/* Set Array 
		 * 
		 * 1. add
		 * 2. remove
		 * 3. size
		 * 4. contains
		 * 5. isEmpty
		 * 6. clear 
		 * 
		 * set varies from list 
		 * 1. get - command not available in set array
		 * 2. Setarray does not allow duplicates 
		 * 
		 *  Types of arrays in set 
		 *  1. Hashset  (Backend)
		 *  2. LinkedHashset (Order as per user provided)
		 *  3. Treeset (Alphabhetical order based output)
		 */
		
		List<String> lst = new ArrayList<String>();
		
		
		
		Set<String> setarr = new TreeSet<String>();
		
		setarr.add("David");
		setarr.add("rinku");
		setarr.add("Ravi");
		setarr.add("David");
		setarr.add("kamal");
		setarr.add("Arasu");
		
		System.out.println(setarr);

	}

}
