package week2.day1;

public class Findduplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*Need to find whether duplicate in provided input 
		 * Find the duplicates text 
		 * 1. How many available in text just print once the character
		 * 2. If there is no duplicates then print "No dupliate"
		 */
		
		String text = "TesT";
		
		//Split the text into character
		char[] charArray = text.toCharArray();
		
		//Assume 0 duplicate
		boolean dupfound = false;
		
		//Outer for loop
		for (int i = 0; i < charArray.length; i++) {
			
			//Inner for loop
			for (int j = i+1; j < charArray.length; j++) {
				
				//
				if (charArray[i] == charArray[j]) {
					
					System.out.println("Duplicate available:" + charArray[i]);
					
					dupfound = true;
					
					break;					
				}
				
			}
		
		//To find first duplicate alone or switch to find all duplicates
		 if (dupfound=true) 
				break; 	
		} 
		
		// !symbol represents false considering the previous dupfound as true
	
		if (dupfound=false) 
			
			System.out.println("No duplicate found"); 
		
	}

}
