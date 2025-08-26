import java.util.*;

public class a12starPattern {
    // 1st pattern
    // *
    // **
    // ***
    // ****
    static void pattern1(int n) {
        for (int i = 1; i <= n; i++) {
            for (int star = 1; star <= i; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // 2 pattern
    // ****
    // ***
    // **
    // *
    static void pattern2(int n) {
        for (int i = 1; i <= n; i++) {
            for (int s = 1; s <= n - i + 1; s++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // 3 pattern
    // 1
    // 12
    // 123
    // 1234
    static void pattern3(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    // 4 character pattern
    // A
    // BC
    // DEF
    // GHIJ
    static void pattern4(int n) {
        char ch = 'A';
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
    }

    //5 print hollow rect pattern
    // *****
    // *   *
    // *   *
    // *****
    static void hollowRect(int rows, int cols){
        for(int i=1; i<=rows; i++){
            for(int j=1; j<=cols; j++){
                if ( i==1 || i==rows || j==1 || j==cols) {
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    
    //6 - Inverted rotated half pyramid
    //     *
    //    **
    //   ***
    //  ****
    // *****
    static void InvRotHlfPyr(int n){
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            for(int k=1; k<=i; k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    // 7 inverted half pyramid with no
    // 12345
    // 1234
    // 123
    // 12
    // 1
    static void InvHalPyrNo(int n){
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i+1; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
    
    //8 floyds triangle pattern
    // 1 
    // 2 3
    // 4 5 6
    // 7 8 9 10
    static void floydsTriPatt(int n){
        int k=1;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                System.out.print(k+" ");
                k++;
            }
            System.out.println();
        }
    }
    
    // 9 zero one triangle
    // 1
    // 01
    // 101
    // 0101
    // 10101
    static void zeroOneTri(int n){
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                if ((i+j)%2==0) {
                    System.out.print('1');
                }else{
                    System.out.print('0');
                }
            }
            System.out.println();
        }
    }

    //10 butterfly pattern
    // *        *
    // **      **
    // ***    ***
    // ****  ****
    // **********
    // **********
    // ****  ****
    // ***    ***
    // **      **
    // *        *
    static void butterflyPatt(int n){
        // first half
        for(int i=1; i<=n; i++){
            // star - i
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            //  space - 2*(n-i)
            for(int j=1; j<=2*(n-i); j++){
                System.out.print(" ");
            }
            // star - i
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        // second half mirror image 
        // just change the outer loop
        for(int i=n; i>=1; i--){
            // star - i
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            //  space - 2*(n-i)
            for(int j=1; j<=2*(n-i); j++){
                System.out.print(" ");
            }
            // star - i
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    //11 - solid rhombus
    //     *****
    //    *****
    //   *****
    //  *****
    // *****
    static void solidRhom(int n){
        for(int i=1; i<=n; i++){
            // spaces (n-1)
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            // star n
            for(int j=1; j<=n; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    // 12 - hollow rhombus
    //     *****
    //    *   *
    //   *   *
    //  *   *
    // *****
    static void hollowRomb(int n){
        for(int i=1; i<=n; i++){
            // stars n-i
            for(int j=1; j<=(n-i); j++){
                System.out.print(" ");
            }
            // hollow rect
            for(int j=1; j<=n; j++){
                if (i==1 || i==n || j==1 || j==n) {
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    
    // 13 diamond pattern
    //    *
    //   ***
    //  *****
    // *******
    // *******
    //  *****
    //   ***
    //    *
    static void diaPatt(int n){
        // 1st half
        for(int i=1; i<=n; i++){
            // space
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            // star
            for(int j=1; j<=(2*i)-1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        // 2nd half mirror image
        for(int i=n; i>=1; i--){
            // space
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            // star
            for(int j=1; j<=(2*i)-1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    // 14 Reverse diamond pattern
    // *******
    //  *****
    //   ***
    //    *
    //    *
    //   ***
    //  *****
    // *******
    static void revDiaPatt(int n){   
        // 2nd half mirror image
        for(int i=n; i>=1; i--){
            // space
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            // star
            for(int j=1; j<=(2*i)-1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
         // 1st half
        for(int i=1; i<=n; i++){
            // space
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            // star
            for(int j=1; j<=(2*i)-1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        // System.out.print("Enter rows - ");
        // int n = sc.nextInt();

        // 1st pattern
        // pattern1(n);

        // 2 pattern
        // pattern2(n);

        // 3 pattern
        // pattern3(n);

        // 4 pattern
        // pattern4(4);

        // 5 pattern
        // hollowRect(4, 5);

        // 6 pattern
        // InvRotHlfPyr(5);

        //7 pattern
        // InvHalPyrNo(5);

        //8 pattern 
        // floydsTriPatt(4);

        //9 pattern
        // zeroOneTri(5);
        
        //10 pattern
        // butterflyPatt(5);

        // 11 pattern
        // solidRhom(5);

        // 12 hollow rhombus
        // hollowRomb(5);
        
        // 13 diamond pattern
        // diaPatt(4);

        // 14 rev diamond pattern
        revDiaPatt(4);
    }
}