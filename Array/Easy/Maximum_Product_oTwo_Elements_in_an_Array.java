package Array.Easy;

public class Maximum_Product_oTwo_Elements_in_an_Array {
    public int maxProduct(int[] nums) {

        int maxans = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                int ans = (nums[i] - 1) * (nums[j] - 1);
                if (maxans < ans) {
                    maxans = ans;
                }
            }
        }
        return maxans;
    }
    
}
