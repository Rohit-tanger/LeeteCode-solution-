class Solution {
    public int compareVersion(String version1, String version2) {
        
        String [] s1 = version1.split("\\.");
         String [] s2 = version2.split("\\.");

         int len = Math.max(s1.length , s2.length);

            for(int i=0;i<len;i++){
            Integer v1 =0 ,v2=0;
            if(i<s1.length){
           v1=  Integer.parseInt(s1[i]);
            }
           
             if(i<s2.length)
               v2=Integer.parseInt(s2[i]);
           

            int compare = v1.compareTo(v2);
            if(compare!=0) return compare;
            }
            return 0;
    }
}