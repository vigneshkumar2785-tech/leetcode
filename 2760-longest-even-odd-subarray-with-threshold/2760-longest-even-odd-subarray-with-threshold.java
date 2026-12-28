class Solution {
    public int longestAlternatingSubarray(int[] nums, int threshold) {
      int maxl = 0;
      for(int i=0;i<nums.length;i++)
      {
        if(nums[i] %2 != 0 || nums[i] >threshold)
        {
            continue;
        }
      
      int len = 1;
      for(int j =i+1; j<nums.length;j++)
      {
        if(nums[j]>threshold)
        {
            break;
        }
        if(nums[j]%2 == nums[j-1]%2)
        {
            break;
        }
        len++;
      }
      maxl = Math.max(maxl,len);
    }
    return maxl;
    }
}