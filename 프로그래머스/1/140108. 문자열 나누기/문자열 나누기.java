class Solution {
    public int solution(String s) {
        int answer = 0;
        
        int same = 1;
        int dif = 0;
        
        int ex=0;
        while(ex<s.length()){
            if(ex==s.length()-1){
                answer++;
                break;
            }
            char ch = s.charAt(ex);
            for(int i=ex+1; i<s.length(); i++){
                if(ch != s.charAt(i)){
                    dif++;
                }
                else if(ch == s.charAt(i)){
                    same++;
                }
                
                if(dif==same){
                    answer++;
                    ex = i+1;
                    same=1;
                    dif=0;
                    break;
                }
                if(i==s.length()-1){
                    answer++;
                    ex=s.length();
                    break;
                }
                
            }
            
            
        }

        
        
        
        
        
        
        
        
        
        
        
        
        return answer;
    }
}