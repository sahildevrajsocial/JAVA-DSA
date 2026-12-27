package com.devraj.array;
import java.util.*;

class FindMissingNumberO1 {
    public int func(int[] arr) {
        int n = arr.length;
        int sumOfN = n * (n+1) / 2;
        int sum = 0;
        for(int i = 0; i < n; i++) {
            sum += arr[i];
        }

        int missingNumber = sumOfN - sum;
        return missingNumber;

    }
}
public class FindMissingNumberOptimal1 {
    public static void main(String[] args) {
        int[] arr = {0,1,2,3,5};
        FindMissingNumberO1 fmno = new FindMissingNumberO1();
        System.out.println(fmno.func(arr));
    }
}
