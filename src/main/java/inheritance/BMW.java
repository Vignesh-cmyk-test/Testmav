package inheritance;

public class BMW extends Car{
	
	//ABS brake
	public void turnOnRadio() {
		
	}
	
	public void applyABSBrake() {
		
		System.out.println("Apply ABS Brake");
	
	}
	
	public static void main(String[] args) {
		
	
	Car vehc = new Car();
	
	vehc.applyABSBrake();
	
	
	
	
	
	}

}
