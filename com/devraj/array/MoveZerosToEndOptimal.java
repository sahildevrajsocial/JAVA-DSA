package com.devraj.array;
import java.util.*;

class MoveZerosToEndO {
    public int[] func(int[] arr) {
        int j = -1;
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] == 0) {
                j = i;
                break;
            }
        }
        for(int i = j+1; i < arr.length; i++ ) {
            if(arr[i] != 0) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
        }
        return arr;
    }
}

public class MoveZerosToEndOptimal {
    public static void main(String[] args) {
        int[] arr = {1,0,2,3,2,0,0,4,5,1};
        MoveZerosToEndO mztO = new MoveZerosToEndO();
        System.out.println(Arrays.toString(mztO.func(arr)));
    }
}
