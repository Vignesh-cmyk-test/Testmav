package week3.day1;

public class Twosum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/* int[] num = {3,4,5,7,2,5,3,6,1};
		 * 
		 * Need to check whether any number sum to be 7 
		 */
		
		int[] num = {7,4,5,7,6,2,3};
		
		int N = 7;
		
		boolean bmatch = false;
		
		//Outer for loop 
		for (int i = 0; i < num.length; i++) {
			
			//Inner for loop 
			 for (int j = i+1; j < num.length; j++) {
				 
				 if (num[i] + num[j] == N) {
					 
					 bmatch = true;
					 
					 System.out.println("Condition pass" + num[i]);
					 
					 break;
				 } 
					
				} 
			 
		 //To validate for multiple times
			 if (bmatch=true) 				 
				 break; 
			
		}
		
		if(bmatch==false)
			System.out.println("Condition Fail");
		

	}

}
