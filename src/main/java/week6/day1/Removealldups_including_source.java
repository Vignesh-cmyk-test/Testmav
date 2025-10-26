package week6.day1;

import java.util.HashSet;

import java.util.Set;

public class Removealldups_including_source {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	/*	String name = "TesT";
		
		String lower = name.toLowerCase();
		
		for(int i=0;i<=name.length()-1;i++) {
			
			char ch = name.charAt(i);
			
			int count =0;
			
			for(int j=0;j<name.length();j++) {
				
				char ch1 = name.charAt(j);
				
				if(ch1==ch) {
					
					count++;
					
					
				}

			}
			
			if(count==1) {
				
				System.out.println(ch);
			}
		}*/
		
		String name = "Testet";
		
		String lower = name.toLowerCase();
		
		for(int i=0;i<lower.length();i++) {
			
			char ch = lower.charAt(i);
			
			int count = 0;
			
			for(int j=0;j<=lower.length()-1;j++) {
				
				char ch1 = lower.charAt(j);
				
				if(ch == ch1) {
					
					count++;
				}
			}
			
			if(count==1) {
				
				System.out.println(ch);
			}
		}
	}

}
