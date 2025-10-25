package Hash;

import java.awt.RenderingHints;
import java.util.HashMap;
import java.util.Scanner;

public class p {

    public static void countFreq(int[] arr) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int key = arr[i];
            if (hm.containsKey(key)) {
                int val = hm.get(key);
                hm.put(key, ++val);
            } else {
                hm.put(key, 1);
            }
        }
        for (int key : hm.keySet()) {
            System.out.println(key + "->" + hm.get(key));
        }
    }

    public static void highestLowestFreq(int[] arr) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        int lowestVal = Integer.MAX_VALUE;
        int lowestKey = 0;
        int highestVal = Integer.MIN_VALUE;
        int highestKey = 0;

        for (int i = 0; i < arr.length; i++) {
            int key = arr[i];
            if (hm.containsKey(key)) {
                int val = hm.get(key);
                hm.put(key, ++val);
            } else {
                hm.put(key, 1);
            }
        }
        for (int key : hm.keySet()) {
            if (hm.get(key) < lowestVal) {
                lowestVal = hm.get(key);
                lowestKey = key;
            }
            if (hm.get(key) > highestVal) {
                highestVal = hm.get(key);
                highestKey = key;
            }
        }
        System.out.println(highestKey + " " + lowestKey);
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int x = scn.nextInt();
        int[] inputArray = new int[x];
        for (int i = 0; i < x; i++) {
            inputArray[i] = scn.nextInt();
        }
        // countFreq(inputArray);
        highestLowestFreq(inputArray);
    }
}
