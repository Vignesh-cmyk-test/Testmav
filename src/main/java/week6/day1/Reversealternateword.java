package week6.day1;

public class Reversealternateword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	/*	String name = "Yesterday was the best day planet";
		
		String[] spl = name.split(" ");
		
		for(int i=0;i<spl.length;i+=2) {
			
			StringBuilder bui = new StringBuilder(spl[i]);
			
			spl[i] = bui.reverse().toString();

		}
		
		String res = String.join(" ", spl);
		
		System.out.println(res);	*/
		
		String name = "Need to check whether alternate reverse works";
		
		String[] spl = name.split(" ");
		
		for(int i=1;i<spl.length;i+=2) {
			
			StringBuilder str = new StringBuilder(spl[i]);
			
			spl[i] = str.reverse().toString();
			
		}
		
		String res = String.join(" ", spl);
		
		System.out.println(res);
		
	}

  }
