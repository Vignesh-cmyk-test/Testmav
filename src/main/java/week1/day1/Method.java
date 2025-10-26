package week1.day1;

public class Method {

	public static void main(String[] args) {
		
		
		// TODO Auto-generated method stub
		
		/* Methods 
		 *  1. Access Modifier 
		 *  2. return type - (Primitive or non primitive or void)
		 *  3. method name - lowercase continue withcaps
		 *  4. input argument 
		 *  
		 *  
		 *    Access modifier 
		 *    1. public - Anyone can access
		 *    2. Private - Only members of the same class can access
		 *    3. Protected - Members from same package can access
		 *    4. Default - Only classes from same package
		 * 
		 * 
		 * 
		 * Public modifier 
		 *   Main gate, visiting area 
		 * Private modifier
		 *  Car parking 
		 * Protected 
		 *  Gym, lift 
		 * Default 
		 *  Classes from same package can access 
		 * 
		 * Return type 
		 *  Either primitive data type or non primitive type & void 
		 *  
		 * 3. Method name
		 * Starts with lowercase - unique name
		 * 
		 * 4. Input argument 
		 * 
		 *   Provide the data type & variable (String is best option)
		 *
		 * 
		 * 
		 * 
		 * 
		 * 
		 * 
		 * 
		 * 
		 * 
		 */
		
		// Need to create an object to call the reference
		Meth data = new Meth();
		
		
     	data.findPhonetype("Android");
		
		short batteryPercent = data.getBatteryPercent();
		
		System.out.println(batteryPercent);
		
		data.phoneStatus(true);
		
		data.getMobileTheme();
		
		Meth.isCurved("Nokia");

	  }

    }
