package week6.day1;

public class ReverseIntermittent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String name = "I will move forward always";
		
		String[] spl = name.split(" ");
		
		for(int i=0;i<=spl.length;i++) {
			
			StringBuilder str = new StringBuilder(spl[3]);
			
			spl[3] = str.reverse().toString();
	
			String result = String.join(" ", spl);
			
			System.out.println(result);
			
			break;

		}
		
	//	String result = String.join(" ", spl);

	}

}
