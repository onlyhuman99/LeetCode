class Solution {
    public int removeElement(int[] nums, int val) {
        int ans = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] != val) ans++;
            else nums[i] = Integer.MAX_VALUE;
        }

        Arrays.sort(nums);
        return ans;

    }
}