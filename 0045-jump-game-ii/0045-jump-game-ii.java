class Solution {
    public int jump(int[] nums) {

        

        int jumps = 0;
        int longest = 0;
        int end = 0;

        if(nums.length == 0 || nums.length == 1) return 0;

        for(int i = 0; i < nums.length -1; i++){
            longest = Math.max(longest, i + nums[i]);

            if(i == end){
                jumps++;

                end = longest;
            }
        }
        return jumps;
    }
}