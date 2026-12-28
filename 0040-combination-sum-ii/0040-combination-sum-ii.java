class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(candidates);
        List<Integer>ans  = new ArrayList<>();
        comb(candidates , target ,ans ,res,0);
        return res;
    }
     public static void comb(int [] nums , int target ,List<Integer>ans,  List<List<Integer>> res , int index){

        if( target== 0){
            res.add( new ArrayList<>(ans));
            return;
        }

        for(int i=index ;i < nums.length;i++){
            if (i > index && nums[i] == nums[i - 1]) continue;
            if(nums[i]<=target){
                ans.add(nums[i]);
                comb(nums, target-nums[i], ans , res,i+1);
                ans.remove(ans.size()-1);
            }
        }
     }
}