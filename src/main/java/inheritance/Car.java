package inheritance;

public class Car extends Vehicle {
	
	
	//Turn AC
	public void turnOnAC() {
		
	}
	
	//steeringcontrol
	public void steeringControl() {
		
	}
	
	
	public void turnOnRadio(String radio) {
		
		if (radio.equalsIgnoreCase("Channel 1")) {
			
		} else if(radio.equals("Channel2")) {
		
		}else {
			System.out.println("No Radio");
		}
	}
	

}
