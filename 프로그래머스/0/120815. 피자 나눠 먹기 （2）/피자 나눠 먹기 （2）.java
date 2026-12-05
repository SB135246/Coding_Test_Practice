class Solution {
    public int solution(int n) {
        int answer = 1;
        int k = 6;
        while(k%n!=0){
            k = k+6;
            answer++;
        }
        
        
        
        
        
        return answer;
    }
}