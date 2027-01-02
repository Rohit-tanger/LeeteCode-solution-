class Solution {
    public int secondHighest(String s) {
        
        HashSet<Character> set  = new HashSet<>();
        for(int i=0;i<s.length();i++){
                char ch = s.charAt(i);
           if (Character.isDigit(ch)) {
                set.add(ch);
            }
        }
          
     if (set.size() < 2) {
            return -1;
        }
        List<Character> list = new ArrayList<>(set);
        Collections.sort(list);
        return list.get(list.size()-2)- '0';
    }
}