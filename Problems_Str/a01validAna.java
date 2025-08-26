import java.util.*;

// convert string in array
// toCharArray() → har character alag alag
// split(" ") → har word alag alag

public class a01validAna {

    // using sort method
    static void validAna(String a, String b) {
        // If lengths are different → not anagrams
        if (a.length() != b.length()) {
            System.out.println("Not Anagram");
            return;
        }

        // Convert strings to char array and sort
        char[] arr1 = a.toCharArray();
        char[] arr2 = b.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        // Compare sorted arrays
        if (Arrays.equals(arr1, arr2)) {
            System.out.println("Anagram");
        } else {
            System.out.println("Not Anagram");
        }

    }

    // without inbuilt func
    static boolean validAnagram(String a, String b) {
        HashMap<Character, Integer> map = new HashMap<>();
        if (a.length() != b.length()) {
            return false;
        }
        for (int i = 0; i < a.length(); i++) {
            char ch = a.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        for (int i = 0; i < b.length(); i++) {
            char ch = b.charAt(i);
            if (map.get(ch) != null) {
                if (map.get(ch) == 1) {
                    map.remove(ch);
                } else {
                    map.put(ch, map.get(ch) - 1);
                }
            } else {
                return false;
            }
        }
        return map.isEmpty();
    }

    public static void main(String[] args) {
        String a = "tulip";
        String b = "liput";
        // validAna(a, b);
        System.out.println(validAnagram(a, b));
    }

}
