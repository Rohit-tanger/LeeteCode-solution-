class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> list  = new ArrayList<>();
        generate(n,0,0,"",list);
    //   System.out.print(list);
     return list;
    }
    public static void generate(int n, int open,int closed, String ans ,List<String>list){

        if(open ==n && closed ==n){
            list.add(ans);
//System.out.println(ans);
            return;
        }
        if(open >n || closed>open) return;

        generate(n,open+1,closed,ans+"(",list);
        generate(n,open,closed+1,ans+")",list);
    }
}