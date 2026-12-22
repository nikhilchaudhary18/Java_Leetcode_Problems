class Solution {
    public int thirdMax(int[] nums) {
        int count=1;
        Arrays.sort(nums);
        int n = nums.length-1;
        int max = nums[n];
        for(int i=n-1;i>=0;i--){
            if(nums[i]!=nums[i+1]) count++;
               
            if(count == 3) return nums[i];
        
        }
        return max;
    }
}