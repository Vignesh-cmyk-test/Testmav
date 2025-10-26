package week2.day1;

public class Reversestring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//String need to be reversed
		
		//String input = "Reversed now added";
		
		// desreveR
		
		//Use to charArray
	/*	
		char[] charArray = input.toCharArray();
		
		//Iterate
		
		for (int i = charArray.length-1 ; i >=0; i--) {
			char c = charArray[i];
			
			System.out.print(c);  
			
			
		}  
	} */
			
			//String reverse but based on words
		
		
		String input = "Reversed now added";
		
			//Just split text using spaces
		String[] split = input.split(" ");
			
			//Iterate 
			for (int j = split.length-1; j >=0; j--) {
				String str = split[j];
				
				System.out.print(str + " ");
				
			} 
			
			
		
}
}
	
	
	


		

	


