package week1.day1;

public class Comparison {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/* Comparison operators 
		 * 
		 *   Input - 1  =   output - 1 (1=1)
		 *   1 input  = output 2  - (1==2)
		 *   
		 *   ==	equal to	x == 8	false 
		 *   !=	not equal	x != 8	true	
		 *   >	greater than	x > 8	false	
             <	less than	x < 8	true	
             >=	greater than or equal to	x >= 8	false	
             <=	less than or equal to	x <= 8	true
             1+2 =3 to add one value to another 
             2-1 =1 = Minus the value
             6/2 = 3 To divide the value (Quotient)
             7%2 = (Here remainder is 1 )
		 *   


		 *  Need to find whether this number is odd or even
		 * Condition
		 * If - Logic writing place
		 *  This is the place where statements are written
		 * For loop - Iteration
		 * 
		 * Need to divide the number by 2 if the remained is 0 - even 
		 * If it is odd then the remainder is 1 
		 * 
		 * 
		 */
		
		int numb = 3;
		
		if(numb == 0) {
			System.out.println("Neutral number:" + numb);
		}
		
		else if (numb%2 == 0) {
			System.out.println("This is even number:" + numb);
			
		}else {
			System.out.println("This is odd number:" + numb);
		} 
		 
		
	}
 }

	
