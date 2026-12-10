class Solution {
    public String solution(String my_string) {
        String answer = my_string.charAt(0) + "";
        
        for(int i=1; i<my_string.length(); i++){
            int flag = 0;
            char ch = my_string.charAt(i);
            for(int j=0; j<answer.length(); j++){
                if(ch == answer.charAt(j)){
                    flag = 1;
                }
            }
            if(flag != 1){
                answer += ch + "";
            }
        }
        
        
        
        return answer;
    }
}