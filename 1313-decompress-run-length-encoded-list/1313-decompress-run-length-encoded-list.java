class Solution {
    public int[] decompressRLElist(int[] nums) {
       int index = 0;
       int size = 0;
       for(int i = 0; i < nums.length; i += 2) {
        size = size + nums[i];
        }
        int[] ans = new int[size];
        for(int i = 0; i < nums.length; i += 2) {
            for(int j = 0; j < nums[i]; j++) {
                ans[index] = nums[i+1];
            index++;
            }
            
            }
         
       return ans;
    }
}