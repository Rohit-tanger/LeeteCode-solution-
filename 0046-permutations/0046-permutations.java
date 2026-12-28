class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> cp = new ArrayList<>(); // cureent permutation
        boolean visited[] = new boolean[nums.length];

        per(nums,result,cp,visited);
        return result;
    }
    public static void per(int nums[] , List<List<Integer>> result ,List<Integer> cp, boolean visited[]){

        // base case socho
        if(cp.size()==nums.length){
            result.add( new ArrayList<>(cp));
            return;
        }
        
         for(int i=0;i<nums.length;i++){

            if(visited[i]==true) continue;

              cp.add(nums[i]); // ans ko add kro
            visited[i]= true;

                 per(nums,result,cp,visited); // explore

                 cp.remove(cp.size()-1); // backtrack
                 visited[i]= false;
         }
    }
}