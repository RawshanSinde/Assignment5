import java.util.ArrayList;

/**
 * Radix Sort for Strings in lexicographic order.
 */
public class RadixSort {
    //return maximum length, in number of digits, out of all array elements
    private static int radixGetMaxLength(String[] array) {
        int maxLength = 0;
        //count every string in array
        for (String s : array) {
            //if current string is longer than the longest one seen so far, update max length
            if (s.length() > maxLength) {
                maxLength = s.length();
            }
        }
        //return maximum length found
        return maxLength;
    }

    /**
     * Radix sorting algorithm for strings
     */
    public static void radixSort(String[] array) {
        //create 256 ASCII buckets for each ASCII character
        ArrayList<ArrayList<String>> buckets = new ArrayList<>();
        for (int i = 0; i < 256; i++) {
            buckets.add(new ArrayList<>());
        }
        //find longest string length existing in array
        int maxLength = radixGetMaxLength(array);

        //process from right to left (least significant to most significant)
        for (int pos = maxLength - 1; pos >= 0; pos--) {
            //place strings into buckets
            for (String s : array) {
                //bucket index stores the bucket the string belongs in
                int bucketIndex;
                //check if this string has a character at position pos
                if (pos < s.length()) {
                    //if character exists, use ASCII value as bucket number
                    bucketIndex = s.charAt(pos);
                } else {
                    //if string is too short to have a character in this position, place in bucket 0
                    bucketIndex = 0;
                }
                //add the string into the correct bucket
                buckets.get(bucketIndex).add(s);
            }

            //copy all bucket contents into original array
            int index = 0;

            for (int i = 0; i < 256; i++) {
                //go through every string in current bucket
                for (String s : buckets.get(i)) {
                    //put string back into the array in sorted bucket order
                    array[index++] = s;
                }
                //clear the bucket so its empty before next pass
                buckets.get(i).clear();
            }
        }
    }
}