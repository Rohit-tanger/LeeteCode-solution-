class Solution {
    public List<String> letterCasePermutation(String s) {
        
 
        List<String> list = new ArrayList<>();
        StringBuilder ans = new StringBuilder();

        lcp(s, list, 0,ans);

        return list;

    }
    public static void lcp(String s , List<String> list , int idx , StringBuilder ans){

            if(idx == s.length()){
                list.add(ans.toString());
                return;
            }
            
            char ch = s.charAt(idx);
        if(Character.isDigit(ch)){ // exclude wala bas
            ans.append(ch);
            lcp(s,list,idx+1,ans);
            ans.deleteCharAt(ans.length()-1);
        }

        else{  //dono cases
  ///lowercase ke leoye
              ans.append(Character.toLowerCase(ch));
                  lcp(s,list,idx+1,ans);
                      ans.deleteCharAt(ans.length()-1);
// upper ke liye 
  ans.append(Character.toUpperCase(ch));
            lcp(s,list,idx+1,ans);

            ans.deleteCharAt(ans.length()-1);
           
        }

    }
}