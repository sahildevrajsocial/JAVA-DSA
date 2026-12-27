package com.devraj.array;
import java.util.*;

class FindMissingNumberBT {
    public int func(int[] arr) {
        int[] freq = new int[arr.length+1];

        for(var num:arr) {
            freq[num] = 1;
        }

        for(int i = 0; i <= arr.length; i++) {
            if(freq[i] != 1) return i;
        }
        return -1;
    }
}

public class FindMissingNumberBetter {
    public static void main(String[] args) {
        int[] arr = {0,1,2,3,5};
        FindMissingNumberBT fmnb = new FindMissingNumberBT();
        System.out.println(fmnb.func(arr));
    }
}
