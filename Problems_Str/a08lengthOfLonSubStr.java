import java.util.HashSet;
import java.util.Set;

public class a08lengthOfLonSubStr {
    static int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int left = 0, maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            // Agar char repeat ho gaya to left move karte rahenge
            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }
            // Current character add karo
            set.add(s.charAt(right));

            // Window ka size check karo
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }

    public static void main(String[] args) {
        String str = "abcabcbb";
        System.out.println(lengthOfLongestSubstring(str)); // Output: 3
    }
}
