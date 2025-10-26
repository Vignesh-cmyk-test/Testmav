package oops;

public class Polymorphism {
	
	/*  Carry Lunch 
	 * 
	 * Pot lunch 
	 * 
	 * carryLunch
	 * 1. No pot luck - Take lunch only for me
	 * 2. 3 members  - Including me 2 extra lunch 
	 * 3. Upto 10 members - I can cook for upto 10 members
	 * 4. More than members - Order from zomato 
	 * 
	 */
	
	//Argument 1
	/*
	 * No pot luck 
	 */
	public void carryLunch ( ) {
		System.out.println("I Will carry lunch for myself");
	}
	
	//Argument 2
	/* Upto 10 members or no pot luck 
	 */
	public void carryLunch(String occasion) {
		
		if (occasion.equalsIgnoreCase("pot luck")) {
			
			System.out.println("I will carry lunch for my entire team");
			
		}else {
			
			System.out.println("Carry lunch only for me");
		}
		
	}
		
		
		//Argument 3
		
		public void carryLunch(String occasion,int number) {
			
			if (occasion.equalsIgnoreCase("pot luck") && number>10 ) {
				
				System.out.println("I have to order from swiggy");
				
			}else if (occasion.equalsIgnoreCase("pot luck") && number<10) {
				
				System.out.println("I can take lunch upto 10 peoples");
				
			} else {
				
				System.out.println("Bring lunch only for me");
			}
			
			

		}
		
		public static void main(String[] args) {
			
			Polymorphism pol = new Polymorphism();
			
			//pol.carryLunch();
			
			//pol.carryLunch("pot luck");
			
			pol.carryLunch("pot luc", 11);
			
		}
			
		}
