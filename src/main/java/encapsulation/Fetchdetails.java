package encapsulation;

public class Fetchdetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Carddetails det = new Carddetails();
		
		String creditCardNumber = det.getCreditCardNumber();
		
		System.out.println(creditCardNumber);
		
		det.setCreditCardNumber(creditCardNumber);
		
		
		
	}

}
