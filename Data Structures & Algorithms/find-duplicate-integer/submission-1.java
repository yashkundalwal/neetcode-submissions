class Solution {
    public int findDuplicate(int[] nums) 
    {
        int i = 0;
        int j = 0;
        int duplicate = 0;

        for(i = 0 ; i < nums.length ; i++)
        {
            for(j = i ; j < nums.length ; j++)
            {
                if(nums[i] == nums[j] && j != i)
                {
                    duplicate = nums[i];
                    break;
                }
            }
        }  

        return duplicate;
    }
}
