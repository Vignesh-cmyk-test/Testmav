package week1.day1;

public class Meth {
	
	//Mobile active or not 
	public static boolean phoneStatus (boolean bcheck) {
	 
		if(bcheck) {
			System.out.println("Phone is on");
		}else {
			System.out.println("Phone is off");
		}
		return bcheck;
		
	}
	
	public short getBatteryPercent () {
		return 10;
	}
	
	public String findPhonetype (String phoneType) {
		if(phoneType.equals("Android")) {
			System.out.println("Android Mobile");
			
		}else if (phoneType.equals("I Phone")){
			System.out.println("I Phone");
			
		}else {
			System.out.println("windows mobile");
		}
		return null;
		
	}
	
	public void getMobileTheme() {
		System.out.println("My theme is usual");
	}
	
	protected static String isCurved (String Curved) {
		
		if(Curved.equalsIgnoreCase("Moto edge 60")) {
			
			System.out.println("It is curved model");
		}else {
			
			System.out.println("Non curved");
		}
		
		return null;
	}
	
	//Method calling 
	
	
	
	//1.Meth - class name
	//2. data - object 
	//3. new - store the data 
	//4. Meth - Store in the same class
	
	public static void main(String[] args) {
		
		//create an object for method/class
		Meth data = new Meth();
		
		data.getMobileTheme();
		
		boolean ps = data.phoneStatus(true);
		
		//System.out.println(ps);
		
		short Batt = data.getBatteryPercent();
		
		System.out.println("This is battery percentage:" + Batt);
		
	data.findPhonetype("Android");
	
	data.isCurved("Moto edge 60");
		
		//System.out.println(Phonety);
	
	
	}

}
