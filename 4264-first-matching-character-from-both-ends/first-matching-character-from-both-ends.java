class Solution {
    public int firstMatchingIndex(String s){
    
        int n = s.length(); 
        char [] a = s.toCharArray();

       
    
        for(int i=0; i<n ; i++){
            if(a[i] == a[n-i-1]){
                return i;
            }

        }
        return -1;
    }
}