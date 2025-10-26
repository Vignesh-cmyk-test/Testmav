package week1.day1;

public class Runninground {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Ruuning round for loop 
		
		for (int i = 0; i <=50; i++) {
			
			if (i == 0) {
				System.out.println("Nuetral number:" + i);
				
			}else if (i%2 == 0) {
				
				System.out.println("Even number:" + i);
				
			} else {
				System.out.println("This is odd number:" + i);
			}
			
		}

	}

  }
