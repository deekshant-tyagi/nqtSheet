public class a07allSubStr {
    static void allSubStr(String str){
        int n = str.length();
        for(int i = 0; i<n; i++){
            for(int j=i+1; j<=n; j++){
                System.out.println(str.substring(i, j));
            }
        }
    }
    public static void main(String[] args) {
        String str = "abc";
        allSubStr(str);
    }
}
