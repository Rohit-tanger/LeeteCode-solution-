class Solution {
    public boolean isAdjacentDiffAtMostTwo(String s) {
        int diff =0;
        for(int i=0;i<s.length()-1;i++){
            diff = Math.abs(s.charAt(i+1)-s.charAt(i));
            if(diff >2) return false;
        }
  

        return true;
    }
}