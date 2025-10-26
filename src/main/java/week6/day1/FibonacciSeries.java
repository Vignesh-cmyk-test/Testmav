package week6.day1;

public class FibonacciSeries {
	
    public static void main(String[] args) {
    	
       int n = 10; // Number of times in the Fibonacci series
        
        int first = 0; 
        
        int second = 1;

        for (int i = 0; i < n; i++) {
            
            // Calculate the next term
            int next = first + second;
            
            first = second;
            
            second = next;
            
            System.out.print(next + " ");
          } 
    
       }
   }
