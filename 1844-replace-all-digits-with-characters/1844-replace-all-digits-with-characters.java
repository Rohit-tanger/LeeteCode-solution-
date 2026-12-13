class Solution {
    public String replaceDigits(String s) {
        int n =s.length();
        char arr[] = s.toCharArray();
        for(int i=1;i<n;i++){
           char ch =arr[i];
            if(ch>='0'&& ch <='9'){
                arr[i] =(char)(arr[i-1]+(ch-'0')); 
            }
        }
        return  new String(arr);
    }
}