class Solution {
    public int removeDuplicates(int[] nums) {

        int n = nums.length;
        int cnt =1;
        
        int i=0;

        for(int j : nums){
            if(j != nums[i]){
                i++;
                nums[i] = j;
                cnt++;
            }
        }
    return cnt;
    }
}