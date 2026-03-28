import java.util.ArrayList;
import java.util.HashMap;

/**
 * Find all palindrome triplets in an array of unique words
 */
public class PalindromeTriplets {
    /**
     * Find all palindrome triplets and return them as strings
     * @param words input words to evaluate
     * @return palindrome triplets found
     */
    public static ArrayList<String> findPalindromeTriplets(String[] words) {
        //result stores all valid palindrome triplets
        ArrayList<String> result = new ArrayList<String>();
        //wordToIndex stores each word in lowercase as the key and its index in the array as the value
        HashMap<String, Integer> wordToIndex = new HashMap<String, Integer>();
        //seenTriplets used to prevent duplicate triplets (if key already in map, don't add it again)
        HashMap<String, Boolean> seenTriplets = new HashMap<String, Boolean>();
        //second array that stores all words in lowercase
        String[] lowerWords = new String[words.length];

        //go through each word in original array
        for (int i = 0; i < words.length; i++) {
            //convert current word to lowercase and store its index into HashMap
            lowerWords[i] = words[i].toLowerCase();
            wordToIndex.put(lowerWords[i], i);
        }

        //try every ordered pair of indices (i, j)
        for (int i = 0; i < lowerWords.length; i++) {
            for (int j = i + 1; j < lowerWords.length; j++) {
                //skip cases where i and j are the same
                if (i == j) {
                    continue;
                }
                //combine the first two word into one string
                String combined = lowerWords[i] + lowerWords[j];

                //try every possible split position in combined string
                for (int split = 0; split <= combined.length(); split++) {
                    //check whether right side of split is palindrome
                    if (isPalindrome(combined, split, combined.length()-1)) {
                        //take left side of split and reverse left side
                        String leftPart = combined.substring(0, split);
                        String neededWord = reverseString(leftPart);
                        //use HashMap to quickly check whether needed word exists (if exists, k will be index)
                        Integer k = wordToIndex.get(neededWord);

                        //make sure needed word actually exists and has different index than i and j
                        if (k != null && k != i && k != j) {
                            //build triplet {i, j, k}
                            String triplet = "{" + i + ", " + j + ", " + k + "}";
                            //only add triplet if we haven't seen it before
                            if (!seenTriplets.containsKey(triplet)) {
                                result.add(triplet);
                                //mark triplet as seen
                                seenTriplets.put(triplet, true);
                            }
                        }
                    }
                }
            }
        }
        //return all triplets found
        return result;
    }

    /**
     * Check whether part of string is a palindrome
     */
    private static boolean isPalindrome(String text, int left, int right) {
        //keep comparing characters from both ends of substring and move inward until pointers meet
        while (left < right) {
            //if characters at the two ends do not match, then substring is not a palindrome
            if (text.charAt(left) !=  text.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        //if all matching pairs are equal, the substring is a palindrome
        return true;
    }

    /**
     * Reverses string to be readable
     */
    private static String reverseString(String s) {
        //empty string initialized
        String reversed = "";
        //move through original string from last character to first character
        for (int i = s.length() - 1; i >= 0; i--) {
            //add each character onto end of reversed, one char at a time
            reversed += s.charAt(i);
        }
        //return reversed version
        return reversed;
    }

    /**
     * Print triplets in required format
     */
    private static void printTriplets(ArrayList<String> triplets) {
        System.out.print("[ ");

        for (int i = 0; i < triplets.size(); i++) {

            System.out.print(triplets.get(i));
            if (i <  triplets.size() - 1) {
                System.out.print(", ");
            }
        }

        System.out.println(" ]");
    }

}
