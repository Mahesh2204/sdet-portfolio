package DSA;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

public class MoveZeros {

    @Test
     void MoveZerotoLast(){  //move the zeros to last leetcode283

        int[] nums={1,0,3,0,11,12};
        int write=0;
        int size=nums.length;
        for(int i:nums){
            if(i!=0){
                nums[write]=i;
                write++;
            }
        }
        for(int i=write;i<size;i++){
            nums[i]=0;
        }
        System.out.println(Arrays.toString(nums));
    }

}
