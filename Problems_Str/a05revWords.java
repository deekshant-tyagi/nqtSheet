public class a05revWords {
    // 1st way
    static String reverseWords(String s) {
        String[] words = s.trim().split(" "); // split by spaces
        // words = ["I", "love", "Java"]
        StringBuilder sb = new StringBuilder();

        for (int i = words.length - 1; i >= 0; i--) {
            sb.append(words[i]);
            if (i > 0)
                sb.append(" ");
        }

        return sb.toString();
    }

    // 2nd way
    static void revWords(String s){
        StringBuilder res = new StringBuilder();
        String arr[] = s.trim().split(" ");
        for(int i=arr.length-1; i>=0; i--){
            if (res.length() == 0) {
                res.append(arr[i]);
            }else{
                res.append(" ");
                res.append(arr[i]);
            }
        }
        System.out.println(res.toString());
    }
    public static void main(String[] args) {
        String str = "I love Java";
        // System.out.println(reverseWords(str));
        revWords(str);
    }

}
