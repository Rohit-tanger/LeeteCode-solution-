class Solution {
    public int balancedStringSplit(String s) {
        String sub = "";
        int count=0;
        int n = s.length();
        for(int i =0;i<n;i++){
              sub +=s.charAt(i);
              if( isbalanced(sub)) count++;
        }
        
        return count;
    }
    public static  boolean isbalanced( String s){
        int nl =0,nr =0;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch ==    'L') nl++;
            else nr++;
        }
        return nl==nr;
    }
}