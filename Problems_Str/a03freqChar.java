import java.util.*;

public class a03freqChar {
    static void freqChar(String str) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }
        for(Character key : map.keySet()){
            System.out.println(key+"->"+map.get(key));
        }
    }

    public static void main(String[] args) {
        String str = "programming";
        freqChar(str);
    }
}
