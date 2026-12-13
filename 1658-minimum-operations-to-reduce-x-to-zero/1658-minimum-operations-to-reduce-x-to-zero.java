class Solution {
    public int minOperations(int[] nums, int x) {
        
        int total = 0;
        int n= nums.length;
        for(int i=0;i<n;i++){
            total+=nums[i];
        }

        int target = total -x;
            if(target<0) return -1;
        int left =0;
        int sum =0;
        int maxlen =-1;
        for(int r=0;r<n;r++){
                sum+=nums[r];
            while(sum >target){
                    sum = sum-nums[left];
                    left++;
            }
            if(sum== target){
                maxlen =Math.max(maxlen,r-left+1);
            }
            
        }
        if(maxlen ==-1) return -1;
        return n-maxlen;
    }
}