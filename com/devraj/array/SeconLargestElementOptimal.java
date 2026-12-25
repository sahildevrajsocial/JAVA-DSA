package com.devraj.array;

class SecondLargestOptimal {
    public int SecondLargest(int[] arr) {
        int largest = arr[0];
        int slargest = -1;

        for(int i = 0; i < arr.length; i++) {
            if(arr[i] > largest) {
                slargest = largest;
                largest = arr[i];
            }
            else if(arr[i] > slargest && arr[i] != largest) {
                slargest = arr[i];
            }
        }
        return slargest;
    }
}

public class SeconLargestElementOptimal {
    public static void main(String[] args) {
        int[] arr = {3,2,4,5,3,2,6,7,8,4,5,0,4,5};
        SecondLargestOptimal slo = new SecondLargestOptimal();
        System.out.println(slo.SecondLargest(arr));
    }
}
