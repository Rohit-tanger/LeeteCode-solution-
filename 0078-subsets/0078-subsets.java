class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();

            List<Integer> ans = new ArrayList<>();

            subset(nums ,list,ans ,0);
            return list;
    }
    public static void subset(int nums[], List<List<Integer>> list,List<Integer> ans , int idx ){
        
       list.add(new ArrayList<>(ans));

        for(int i=idx;i<nums.length;i++){

             ans.add(nums[i]); // sabse add karo

                   subset(nums, list,ans ,i+1); // uspe possiblity ko explore kro

                ans.remove(ans.size()-1); // usko hta kr aur possiblity dekho piche walon ke liye
        }

    }
}
/*
                  []
                  |
              Add 1
                  |
                 [1]
                /   \
           Add 2    Add 3
             |        |
           [1,2]    [1,3]
             |
           Add 3
             |
          [1,2,3]

          */