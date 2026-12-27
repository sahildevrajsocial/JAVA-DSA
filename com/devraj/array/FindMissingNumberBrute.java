package com.devraj.array;
import java.util.*;

class FindMissingNumberB {
    public int func(int[] arr) {
        for(int i = 0; i <= arr.length; i++) {
            int flag = 0;
            for(int j = 0; j < arr.length; j++) {
                if(arr[j] == i) {
                    flag = 1;
                    break;
                }
            }
            if(flag == 0) return i;
        }
        return -1;
    }
}
public class FindMissingNumberBrute {
    public static void main(String[] args) {
        int[] arr = {0,1,2,3,5};
        FindMissingNumberB fmnb = new FindMissingNumberB();
        System.out.println(fmnb.func(arr));
    }
}
