class Solution {
    public int[] solution(int n) {
        
        if(n%2==0){
            int[] answer = new int[n/2];
            
            int t=0;
            for(int i=1; i<n; i+=2){
                answer[t] = i;
                t++;
            }
            return answer;
            
            
        }else{
            int[] answer = new int[n/2+1];
            
            int t=0;
            for(int i=1; i<=n; i+=2){
                answer[t] = i;
                t++;
            }
            return answer;
            
        }
        
    }
}