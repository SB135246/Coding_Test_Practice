class Solution {
    public int solution(int n) {
        int answer = 0;
        
        
        for(int i=1; i<=10; i++){
            int ex = 1;
            for(int j=1; j<=i; j++){
                ex *= j;
            }
            if(ex > n) break;
            answer = i;
        }
        
        
        
        return answer;
    }
}