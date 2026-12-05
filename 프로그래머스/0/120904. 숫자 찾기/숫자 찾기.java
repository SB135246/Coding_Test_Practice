class Solution {
    public int solution(int num, int k) {
        
        String str = String.valueOf(num);
        //str = "1,2,3,4,5"
        char ch = (char)(k+'0');
        String a = String.valueOf(k);
        for(int i=0; i<str.length(); i++){
            if(str.charAt(i)==ch){
                return i+1;
            }
        }
        
        
        
        return -1;
    }
}