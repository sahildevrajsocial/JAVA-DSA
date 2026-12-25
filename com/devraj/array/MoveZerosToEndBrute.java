package com.devraj.array;
import java.util.*;

class MoveZerosToEndB {
    public int[] func(int[] arr) {
        List<Integer> temp = new ArrayList<>();
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] != 0) temp.add(arr[i]);
        }

        for(int i = 0; i < temp.size(); i++) {
            arr[i] = temp.get(i);
        }

        for(int i = temp.size(); i < arr.length; i++) {
            arr[i] = 0;
        }
        return arr;
    }
}

public class MoveZerosToEndBrute {
    public static void main(String[] args) {
        int[] arr = {1,0,2,3,2,0,0,4,5,1};
        MoveZerosToEndB mztb = new MoveZerosToEndB();
        System.out.println(Arrays.toString(mztb.func(arr)));
    }
}
