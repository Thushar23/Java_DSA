package test;

public class Solution {
    public String romanToInt(String s) {
        int index = -1;
        StringBuilder value = new StringBuilder(); // Using StringBuilder for efficient string construction
        
        // Loop through the string and find the first occurrence of ';'
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ';') {
                index = i; // Set the index when ';' is found
                break;  // Exit the loop once the first occurrence of ';' is found
            }
        }
        
        // If ';' was found, extract the substring after the ';'
        if (index != -1) {
            for (int i = index + 1; i < s.length(); i++) {
                value.append(s.charAt(i)); // Append the characters after ';'
            }
            return value.toString();  // Return the processed string
        } else {
            // If no ';' is found, return the original string
            return s;
        }
    }

    public static void main(String[] args) {
        // Instantiate the Solution class
        Solution solution = new Solution();

        // Test cases
        String[] testCases = {"returned;on-hold", "in-transit", "delivered;returned;on-hold"};

        // Loop through each test case and print the result
        for (String testCase : testCases) {
            String result = solution.romanToInt(testCase);
            System.out.println("Original string: " + testCase + " => Processed: " + result);
        }
    }
}
