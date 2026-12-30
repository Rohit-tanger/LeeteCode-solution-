class Solution {
    public String kthDistinct(String[] arr, int k) {
        
        int freq[] = new int[arr.length];

        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                if(arr[i].equals(arr[j])){
                    freq[i]++;
                }
            }
        }
        int ans =0;
        for(int i=0; i<freq.length;i++){
                if( freq[i]==1){
                    k--;
                    if(k==0) return arr[i];
                }
        }
        return "";
    }
}