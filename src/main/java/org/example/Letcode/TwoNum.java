package org.example.Letcode;

import java.util.Arrays;

public class TwoNum {
    public Integer[] Solution(int[] nums, int target){
        for(int i = 0; i < nums.length;  i++){
            for(int j = 1; j < nums.length;  j++){
                if(nums[i] + nums[j] == target){
                    return new Integer[]{i,j};
                }
            }
        }
        return new Integer[]{};
    }

    public static void main(String[] args) {
        TwoNum twoNum = new TwoNum();
        System.out.println(Arrays.toString(twoNum.Solution(new int[]{2,7,11,15} ,9)));
        System.out.println(Arrays.toString(twoNum.Solution(new int[]{3,2,4} ,6)));
    }
}
