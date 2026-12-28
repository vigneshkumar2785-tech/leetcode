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
         right = 0; 
         while(right < n)
        {
            if(nums[right] !=0)
            {
               int temp = nums[left];
               nums[left] = nums[right];
               nums[right] = temp;
               left++;
               right++;
            }
            else
            {
                right++;
            }
        }
       
        return nums;

    }
}