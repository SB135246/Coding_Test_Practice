class Solution {
    public int solution(String before, String after) {
        int answer = 1;
        
        boolean[] bo = new boolean[before.length()];
        //처음에 다 false로 되어있을것
        
        for(int i=0; i<before.length(); i++){
            char ch = before.charAt(i);
            for(int j=0; j<after.length(); j++){
                if(bo[j] == true) continue;
                
                if(ch == after.charAt(j)){
                    bo[j] = true;
                    break;
                }
            }
        }
        
        for(int i=0; i<bo.length; i++){
            if(bo[i]==false) answer=0;
        }
        
        
        
        return answer;
    }
}