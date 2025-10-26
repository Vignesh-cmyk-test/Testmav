package inheritance;

public class Vehicle {
	
	/*   Vehicle 
	 *   1. applyBrake 
	 *   2. engineIgnite
	 *   3. soundHorn
	 *   4. validateBs6
	 *   
	 *   Vehicle - Car - (BMW, Audi)
	 *   Vehicle - Auto - (Bajaj, Normal auto)
	 * 
	 */
	//applyBrake
       public void applyABSBrake() {
		
		System.out.println("Normal Brake");
	
	}
	
	//engineIgnite
	public void engineIgnite() {
		
		System.out.println("Engine ignited");
		
	}
	
	//SoundHorn
	public void soundHorn() {
		
	}
	
	//Validatiton
	public boolean validateBS6() {
		
		return true;
	}
	

}
