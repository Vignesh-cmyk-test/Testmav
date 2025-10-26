package week1.day1;

public class TanPan {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/* number 1 to 100
		 * Divisible by 3 = Tan
		 * Divisible by 5 = Pan
		 * Divisible by 3&5 = Tanpan
		 * 
		 * 
		 * 
		 * 
		 * 
		 */
		
		//int num = 100;
		
		for (int i = 0; i <=100; i++) {
			
			if (i%5 == 0 && i%3==0) {
				System.out.println("Divisible by 3&5 Tanpan:" + i);
				
			}else if (i%3==0) {
				System.out.println("Divisible by 3 Pan:" + i);
				
			} else if (i%5==0) {
				
				System.out.println("Divisible by both 5 Tan:" + i);
				
			} 

			}
			
		}

	}


