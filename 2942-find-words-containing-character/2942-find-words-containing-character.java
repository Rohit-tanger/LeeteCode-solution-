class Solution {
    public List<Integer> findWordsContaining(String[] words, char x) {
        List<Integer> list  = new ArrayList<>();
      
       //  char arr[] = words.toCharArray();
         int n = words.length;
         String s2 =""+x;
        for(int i=0;i<n;i++){
            if(words[i].contains(s2)){
                list.add(i);
            }
        }
        return list;
    }
}