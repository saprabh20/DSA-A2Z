package Recursion;

import java.util.ArrayList;
import java.util.Scanner;

public class p {

    public static void printName(int n) {
        if (n == 0) {
            return;
        }
        printName(n - 1);
        System.out.println("Saprabh: " + n);
    }

    public static void printTillN(int n) {
        if (n == 0) {
            return;
        }
        printTillN(n - 1);
        System.out.println(n);
    }

    public static void printFromN(int n) {
        if (n == 0) {
            return;
        }
        System.out.println(n);
        printFromN(n - 1);
    }

    public static int sumTillN(int n) {
        if (n == 0) {
            return 0;
        }
        return n + sumTillN(n - 1);
    }

    public static int factorial(int n) {
        if (n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    public static void reverseArray(int[] arr, int i, int j) {
        if (i == j) {
            return;
        }
        //swap
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        reverseArray(arr, i + 1, j - 1);
    }

    public static boolean isStringPalindrome(String s, int i, int j) {
        if(s.isEmpty()) {
            return true;
        }
        if (i < j) {
            if (!Character.isLetterOrDigit(s.charAt(i))) {
                i++;
            } else if (!Character.isLetterOrDigit(s.charAt(j))) {
                j--;
            } else {
                if (s.charAt(i) != s.charAt(j)) {
                    return false;
                }
                return isStringPalindrome(s, i + 1, j - 1);
            }
        }
        return true;
    }

    //THREE METHODS FOR FIBONACCI
    //non recursive for logic
    public static void fibonacciNonRecursive(int n) {
        int a = 0;
        int b = 1;
        System.out.print("0 1 ");
        for (int i = 2; i <= n; i++) {
            int c = a + b;
            a = b;
            b = c;
            System.out.print(c + " ");
        }
    }

    //recursive
    public static int fibonacci(int n) {
        //fibonacci(n) = fibonacci(n-1) + fibonacci(n-2)
        if (n <= 1) {
            return n;
        } else {
            return fibonacci(n - 1) + fibonacci(n - 2);
        }

    }

    static int first = 0;
    static int second = 1;

    static void fibonacci2(int n) {
        if (n > 0) {
            System.out.print(first + " ");
            int next = first + second;
            first = second;
            second = next;
            fibonacci2(n - 1);
        }
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        String input = scn.nextLine();
        // int x = scn.nextInt();
        // int[] inputArray = new int[x];
        // for(int i = 0; i < x; i++) {
        //     inputArray[i] = scn.nextInt();
        // }

        // printName(x);
        // printTillN(x);
        // printFromN(x);
        // System.out.println(sumTillN(x));
        // System.out.println(factorial(x));
        // reverseArray(inputArray, 0, x-1);
        // for(int i = 0; i < x; i++) {
        //     System.out.println(inputArray[i]);
        // }
        System.out.println(isStringPalindrome(input, 0, input.length() - 1));

        // for(int i = 0; i <= x; i++) {
        //     System.out.println(fibonacci(i));
        // }
        // fibonacci2(x);
    }
}
