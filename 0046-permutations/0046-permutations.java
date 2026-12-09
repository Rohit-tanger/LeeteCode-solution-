class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> ques = new ArrayList<>();
        for (int num : nums) {
            ques.add(num);
        }
        per(ques, new ArrayList<>(), result);
        return result;
    }

    public static void per(List<Integer> ques, List<Integer> ans, List<List<Integer>> result) {
        if (ques.size() == 0) {
            result.add(new ArrayList<>(ans));
            return;
        }

        for (int i = 0; i < ques.size(); i++) {
            int val = ques.get(i);

            // Build remaining list without element at index i (like s1 + s2)
            List<Integer> rem = new ArrayList<>(ques);
            rem.remove(i);

            // Build next answer list (like ans + ch)
            List<Integer> nextAns = new ArrayList<>(ans);
            nextAns.add(val);

            per(rem, nextAns, result);
        }
    }
}