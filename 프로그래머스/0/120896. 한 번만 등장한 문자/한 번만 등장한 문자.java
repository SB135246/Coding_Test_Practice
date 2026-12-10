import java.util.Arrays;
class Solution {
    public String solution(String s) {
        String answer = "";
       
        
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            int flag = 0;
            for(int j=0; j<s.length(); j++){
                if(i==j) continue;
                if(ch==s.charAt(j))
                    flag=1;
            }
            if(flag==0){
                answer += ch;
            }
        }
        
        char[] c = answer.toCharArray();
        Arrays.sort(c);
        answer = String.valueOf(c);
        
        
        return answer;
    }
}