package oops;

public class Finalmobileoutput {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Object can be stored for only concrete classes
		Redmi mobile = new Redmi();
		
		mobile.sendSms(null);
		
		mobile.makeCall(null);
		
		Androidmobile mob = new Redmi();
		
		mob.storeNumber();
		
		
		
		/*  object cannot be stored for Abstract or interface class
		 * 
		 * Homework 
		 * 
		 * Create interface class = SmartTv
		 * Samsung & sony - concrete class
		 * implement the methods in interface to concrete class
		 * 
		 * Create a abstract method in any one of the concrete class
		 * 
		 * Create runner class - create a object for the samsung & sony class 
		 * And get the methods from the runner class
		 * 
		 * 
		 */

	}

}
