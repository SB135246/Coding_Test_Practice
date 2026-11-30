class Solution {
    public int solution(int n) {
        int answer = 2;
        int sqrt = (int)Math.sqrt(n);
        
        for(int i=0; i<=sqrt; i++){
            if(i*i==n)
                answer=1;
        }
        
        
        
        return answer;
    }
}