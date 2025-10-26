package week6.day1;

public class Prime {

	public static void main(String[] args) {
   /*     int limit = 50;
      //  System.out.println("Prime numbers up to " + limit + " are:");
       for(int num = 1; num <= limit; num++) {
            boolean isPrime = false;
            for(int i = 2; i <= Math.sqrt(num); i++) {
                if(num % i == 0) {
                    isPrime = true;
                    break;
                }
            }
            if(!isPrime) {
                System.out.print(num + " ");
            }
        }  
        */
        int limit = 100;
        
      for(int i=2;i<=limit;i++) {
    	  
    	  boolean isPrime = false;
    	  
    	  for(int k=2;k<=Math.sqrt(i);k++) {
    		  
    		  if(i%k==0) {
    			  
    			  isPrime = true;
    			  
    			//  System.out.println(i+ " ");
    		  }
    	  }
    	  
      if(!isPrime) {
    		  
    		  System.out.print(i+" ");
    	  } 
      }
        
    }

 }
