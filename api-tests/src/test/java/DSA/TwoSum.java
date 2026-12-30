package DSA;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {
    static void twoSum(int[] num,int target){
        HashMap<Integer,Integer> n=new HashMap<>();
        int output=0;
        for(int i=0;i< num.length;i++){
            output=target-num[i];
            if(n.containsKey(output)){
                System.out.println(Arrays.toString( new int[]{n.get(output),i}));

            }
            n.put(num[i],i);
        }
    }
    public static void  main(String[] args){
        int[]num={0,1,3,5,6};
        int[]num2={3,3};
        twoSum(num,11);
        twoSum(num2,6);
    }
}
