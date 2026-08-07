package Array.Easy;

import java.util.Arrays;

public class Array_Partition {
   
    public int arrayPairSum(int[] nums) {
        Arrays.sort(nums);
        int ans = 0;
        for(int i=0;i<nums.length-1;i+=2){
            ans += nums[i];
        }
        return ans;
    }

}
