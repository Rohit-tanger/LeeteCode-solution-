class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> ans  = new ArrayList<>();
        Arrays.sort(nums);
        boolean visited[] = new boolean[nums.length];
        perm(nums ,res,ans, visited );
        return res;
    }
     public static void perm(int []nums , List<List<Integer>> res , List<Integer>ans , boolean [] visited ){

            if( ans.size()==nums.length){
                res.add( new ArrayList<>(ans));
                return;
            }

            for(int i=0;i<nums.length;i++){
                if(visited[i]== true) continue; 

                if( i >0 && nums[i] == nums[i-1] && visited[i-1]== false) continue;

                ans.add(nums[i]);
                visited[i] = true;

                perm(nums ,res,ans,visited);

                ans.remove(ans.size()-1);
                visited[i]= false; // backtrack

            }
     }
}