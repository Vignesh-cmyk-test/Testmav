package week6.day1;

public class Removedupchars {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String name = "TesT";

		char[] chars =  name.toCharArray();
		
		boolean bfound = false;
		
		for(int i=0;i<=chars.length;i++) {
			
			for(int j=i+1;j<=chars.length-1;j++) {
				
				if(chars[i] == chars[j]) {
					
					bfound = true;
					
					System.out.println(chars[i]);
					
					break;
				} 
			}
			
			if(bfound=true) 
			
			//System.out.println(chars[i]);
			
				break;
			
		} 
		
		if(bfound=false) 
			
			System.out.println("No dups");
		
			
		}
		
	 }

 
