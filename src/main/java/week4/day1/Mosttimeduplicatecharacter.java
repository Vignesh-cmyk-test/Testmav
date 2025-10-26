package week4.day1;

import java.util.HashMap;

public class Mosttimeduplicatecharacter {
	
    public static void main(String[] args) {
        String name = "Testedet";
        
        // Create a HashMap to store character frequencies
        HashMap<Character, Integer> frequencyMap = new HashMap<>();
        
        // Loop through the string and populate the frequency map
        for (char c : name.toCharArray()) {
        	
            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
        }
        
        // Initialize variables to track the most frequent character
        char mostFrequentChar = name.charAt(0);
        
        int maxCount = 0;
        
        // Find the character with the maximum frequency
        for (char c : frequencyMap.keySet()) {
        	
            if (frequencyMap.get(c) > maxCount) {
            	
                maxCount = frequencyMap.get(c);
                
                mostFrequentChar = c;
            }
        }
        
        // Print the most frequent character and its count
        System.out.println("The most frequent character is: " + mostFrequentChar);
        
        System.out.println("It appears " + maxCount + " times.");
    }
}
