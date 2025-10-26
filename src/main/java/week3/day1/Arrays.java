package week3.day1;

import java.util.ArrayList;
import java.util.List;

public class Arrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		/* Array
		 * 1. Static array
		 * 2. dynamic array
		 *  
		 *  Static 
		 *  int[] number = {12.13.14};
		 *  String [] names = {Babu,david,nila};
		 * 
		 * dynamic array
		 * 1. List Array 
		 * 2. Set Array 
		 */
		
		//String can be added as object & literal
		
		//String literal array - You can create the number upto your wish - multiple data can be inserted
		String [] names = {"Sharmi","david","balu","thayagu","nithish","raj"};
		
		char [] character = {'c','K'};
		
	
		//String object array - Need to determine the total data 
		String[] name = new String[6];
		
		//Need to provide inputs
		
		name[0] = "Name0";
		name[1] = "Name1";
		name[2] = "Name2";
		name[3] = "Name3";
		name[4] = "Name4";
		name[5] = "Name5";
		
		System.out.println(name[5]);
		
		
		/*  List array
		 *  1. add
		 *  2. remove
		 *  3. contains
		 *  4. clear
		 *  5. isEmpty
		 *  6. get
		 *  7. size
		 * 
		 * 
		 * 
		 */
		//
		List<String> lst = new ArrayList<String>();
		
		lst.add("Anbu");
		lst.add("Raghu");
		lst.add("Rajesh");
		lst.add("Ravi");
		lst.add("test");
		lst.add("dff");
		lst.add("test");
		
		lst.add(1,"Arasu");
		
	//	lst.remove("Raghu");  
		
		System.out.println(lst.contains("Ravi"));
		
		System.out.println(lst.get(1));
		
		System.out.println(lst.isEmpty());
		
		int size = lst.size();
		
		System.out.println(size);
		
		System.out.println(lst);
		
		
		
		
	}

}
