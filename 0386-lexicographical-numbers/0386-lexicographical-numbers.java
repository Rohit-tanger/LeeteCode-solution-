class Solution {
    public List<Integer> lexicalOrder(int n) {
        List<Integer> list = new ArrayList<>();
        
        for(int i=1;i<=9;i++){
            lex(n,i,list);
        }
        return list;
    }
    public static void lex(int n , int curr,  List<Integer> list){
        if(curr>n){
          return;
        }
            list.add(curr);
        for(int i=0;i<=9;i++){
            lex(n,curr*10+i,list);
        }
    }
}