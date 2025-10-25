package BasicMaths;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class p {
    public static int countDigits(int n){
        int count = 0;
        int num = n;
        while(num != 0) {
            num = num/10;
            count++;
        }   
        // System.out.println(count);
        return count;
    }

    public static int reverseDigits(int n){
        int num = n;
        int reversedNumber = 0;
        int count = countDigits(n);
        while(num != 0) {
            int a = num%10;
            reversedNumber = reversedNumber + a*(int)Math.pow(10, count-1);
            num = num/10;
            count--;
        }   
        return reversedNumber;
    }

    public static boolean isPalindrome(int n) {
        boolean result = false;
        int reversedNumber = reverseDigits(n);
        if(n == reversedNumber) {
            result = true;
        }
        return result;
    }

    public static int gcd(int x, int y) {
        int min;
        int gcd = 1;
        if(x < y) {
            min = x;
        } else {
            min = y;
        }
        for(int i = 2; i <= min; i++) {
            if(x%i == 0 && y%i == 0) {
                gcd = i;
            }
        }
        return gcd;
    }

    public static boolean isArmstrong(int n) {
        boolean result = false;
        int num = n;
        int val = 0;
        int digitCount = countDigits(n);
        while(num != 0) {
            int a = num%10;
            val = val + (int)Math.pow(a, digitCount);
            num = num/10;
        }
        if(val == n) {
            result = true;
        }
        return result;
    }

    public static List<Integer> getDivisors(int n) {
        List<Integer> res = new ArrayList<>();
        for(int i = 1; i <= n/2; i++) {
            if(n%i == 0 ){
                res.add(i);
            }
        }
        res.add(n);
        return res;
    }

    public static boolean isPrime(int n) {
        boolean res = true;
        if(n == 1) {
            res = false;
        }
        for(int i = 2; i <= n/2; i++) {
            if(n%i == 0) {
                res = false;
            }
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int x = scn.nextInt();
        // int y = scn.nextInt();
        
        // System.out.println(countDigits(x));
        
        // reverseDigits(x);
        
        // System.out.println(isPalindrome(x));
        
        // System.out.println(gcd(x, y));
        
        // System.out.println(isArmstrong(x));
        
        // List<Integer> divisorsArr = getDivisors(x);
        // for(int i = 0; i < divisorsArr.size(); i++) {
        //     System.out.println(divisorsArr.get(i));
        // }

        System.out.println(isPrime(x));

    

    }
}
