package com.devraj.array;
import java.util.*;

class RemoveDuplicatesO {
    public int func(int[] arr) {
        int i = 0;
        for(int j = 1; j < arr.length; j++) {
            if(arr[i] != arr[j]) {
                arr[i+1] = arr[j];
                i++;
            }
        }
        return ++i;
    }
}
public class RemoveDuplicatesFromSortedArrayOptimal {
    public static void main(String[] args) {
        int[] arr = {1,1,2,2,2,3,3};
        RemoveDuplicatesO rdo = new RemoveDuplicatesO();
        System.out.println(rdo.func(arr));
    }
}
