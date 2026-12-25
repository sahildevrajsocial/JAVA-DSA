package com.devraj.array;
import java.util.*;

class RemoveDuplicatesB {
    public int func(int[] arr) {
        Set<Integer> s = new TreeSet<>();
        for(int i = 0; i < arr.length; i++) {
            s.add(arr[i]);
        }
        int k = s.size();

        int j = 0;

        for (int val : s) {
            arr[j] = val;
            j++;
        }
        return k;
    }
}

public class RemoveDuplicatesFromSortedArrayBrute {
    public static void main(String[] args) {
        int[] arr = {1,1,2,2,2,3,3};
        RemoveDuplicatesB rdb = new RemoveDuplicatesB();
        System.out.println(rdb.func(arr));
    }
}
