package DSA;

import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {

    static boolean containsDuplicate(int[] nums) {
        Set<Integer> dup=new HashSet<>();
        for(int i=0;i< nums.length;i++){
            if(!dup.add(nums[i]))
                return true;
        }
        return false;
    }
    public static void main(String[] args) {
        int[] first = {1, 2, 3, 1};
        boolean result = containsDuplicate(first);   // call and store
        System.out.println(result);                  // true
    }
}
