class Solution {
    public int numJewelsInStones(String s, String st) {
        HashSet<Character> set = new HashSet<>();
int n = s.length();
int m  = st.length();
int count=0;
        for(int i=0;i<n;i++){
            set.add(s.charAt(i));
        }
        for(int i=0;i<m;i++){
            if(set.contains(st.charAt(i))) count++;
        }

        return count;
    }
}