package com.devraj.array;
import java.util.*;

class LeftRotate {
    public int[] rotation(int[] arr, int k) {
        int n = arr.length;
        k = k % n;
        int[] temp = new int[k];

        //storing
        for(int i = 0; i < k; i++) {
            temp[i] = arr[i];
        }

        //shift
        for(int i = k; i < n; i++) {
            arr[i - k] = arr[i];
        }

        //copy
        for(int i = 0; i < k; i++) {
            arr[n-k+i] = temp[i];
        }
        return arr;
    }
}

public class LeftRotateArrayByKPlacesBrute {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8};
        LeftRotate lr = new LeftRotate();
        System.out.println(Arrays.toString(lr.rotation(arr, 3)));
    }
}
