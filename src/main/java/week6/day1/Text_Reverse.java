package week6.day1;

import java.util.Arrays;

public class Text_Reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*
		 * String name = "Welcome to capgemini";
		 * 
		 * StringBuilder str = new StringBuilder();
		 * 
		 * String[] spl = name.split(" ");
		 * 
		 * for(int i=spl.length-1;i>=0;i--) {
		 * 
		 * System.out.print(spl[i]+" "); }
		 */
		
	/*	int[] numbers = {12, 34, 56, 76, 98, 65};

       int max = numbers[0];
        int secondMax = numbers[0];

        // First loop: Find the max value
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }

        // Second loop: Find the second max (less than max)
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > secondMax && numbers[i] < max) {
                secondMax = numbers[i];
            }
        }

        System.out.println("Second largest number: " + secondMax);  */
        
        int[] numbers = {12, 34, 56, 76, 98, 65};
        
        
        int max = numbers[0];
        
        int secondmax = numbers[0];
        
        for(int i=1;i<=numbers.length-1;i++) {
        	
        	if(numbers[i]>max) {
        		
        		 max = numbers[i];
        		
        	}
        }
        
     for(int i=0;i<=numbers.length-1;i++) {
    	 
    	 if(numbers[i]>secondmax && numbers[i]<max) {
    		 
    		 secondmax = numbers[i];
    	 }
     }
        
       System.out.println("Second max number is: " +secondmax);
	}

}
