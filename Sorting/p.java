package Sorting;

import java.util.Scanner;

public class p {
    public static int[] selectionSort(int[] arr) {
        for(int i = 0; i < arr.length; i++) {
            int min = i;
            for(int j = i; j < arr.length; j++) {
                if(arr[j] < min) {
                    //swap
                    int temp = arr[i];
                    arr[j] = arr[i];
                    arr[i] = temp;
                }
            }
        }
        return arr;
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int x = scn.nextInt();
        int[] inputArr = new int[x];
        for(int i = 0; i < x; i++) {
            inputArr[i] = scn.nextInt();
        }

        int[] res = selectionSort(inputArr);
        for(int i = 0; i < res.length; i++) {
            System.out.print(res[i] + " ");
        }
    }
}