package Patterns;

import java.util.Scanner;

public class p {

    //Easy Level
    public static void pattern1(int n) {
        // *****
        // *****
        // *****
        // *****
        // *****
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void pattern2(int n) {
        // *
        // **
        // ***
        // ****
        // *****
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void pattern3(int n) {
        // 1
        // 12
        // 123
        // 1234
        // 12345
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    public static void pattern4(int n) {
        // 1
        // 22
        // 333
        // 4444
        // 55555
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i);
            }
            System.out.println();
        }
    }

    public static void pattern5(int n) {
        // *****
        // ****
        // ***
        // **
        // *
        for (int i = 1; i <= n; i++) {
            for (int j = i; j <= n; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void pattern6(int n) {
        // 12345
        // 1234
        // 123
        // 12
        // 1
        for (int i = 1; i <= n; i++) {
            for (int j = i; j <= n; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    //Medium Level
    public static void pattern7(int n) {
        //     *
        //    ***
        //   *****
        //  *******
        // *********
        int a = n-1; // number of spaces
        int b = n; // where j ends in every loop for j
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= b; j++) {
                if (j <= a) {
                    System.out.print(" ");
                } else {
                    System.out.print("*");

                }
            }
            b++;
            a--;
            System.out.println();
        }
    }

    public static void pattern8(int n) {
        // *********
        //  *******
        //   *****
        //    ***
        //     *
        int a = 0;
        int b = n*2 - 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= b; j++) {
                if (j <= a) {
                    System.out.print(" ");
                } else {
                    System.out.print("*");

                }
            }
            b--;
            a++;
            System.out.println();
        }
    }

    public static void pattern9(int n) {
        //     *
        //    ***
        //   *****
        //  *******
        // *********
        int nsp = n-1; // number of spaces, n-1 -> 0 then 0 to n-1
        int nstr = 1; // no. of stars, 1 -> n then n -> 1 
        // int b = n; // where j ends in every loop for j
        for (int i = 1; i <= n*2; i++) {
            for (int j = 1; j <= nsp + nstr; j++) {
                if (j <= nsp) {
                    System.out.print(" ");
                } else {
                    System.out.print("*");
                }
            }
            if(i < n) {
                nstr += 2;
                nsp--;
            }if (i == n) {
                
            } else {
                nstr -= 2;
                nsp++;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        //Easy Level
        int x = scn.nextInt();
        // pattern1(x);
        // pattern2(x);
        // pattern3(x);
        // pattern4(x);
        // pattern5(x);
        // pattern6(x);

        //Medium Level
        // pattern7(x);
        // pattern8(x);
        pattern9(x);

    }
}
