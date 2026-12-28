class Solution {
    public int[] applyOperations(int[] nums) {
        int n = nums.length;
        int left = 0;
        int right = 1;
         while(right < n)
        {
            if(nums[left] == nums[right])
            {
                nums[left] = nums[left]*2;
                nums[right] = 0;
            }
            left++;
            right++;
        }
         left = 0;
        for(right = 0; right < n;right++)
        {
            if(nums[right] !=0)
            {
                nums[left] = nums[right];
                left++;
            }
        }
        while(left < n)
        {
            nums[left] = 0;
            left++;

        }
        return nums;

    }
}