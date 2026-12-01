class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        
        int i=0;
        int count =0;
        for(int j=0;j<nums.length;j++){

            if(nums[j]==0){
                i = j+1;// agar 0 mila to j ke age se start hoga len
            }
            else{ // nhi to max len count kar lo
            count = Math.max(count ,j-i+1);
        }
        }
        return count;
    }
}