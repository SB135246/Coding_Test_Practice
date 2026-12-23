class Solution {
    public int solution(int a, int b) {
        int answer = 2;
        for(int i=2; i<=a; i++){
            if(a%i==0 && b%i==0){
                a /=i;
                b /=i;
                i=2;
            }
        }
        //약분 끝
        while(b%2==0 || b%5==0){
            if(b%2==0){
                b /=2;
            }
            if(b%5==0){
                b /=5;
            }
        }
        
        if(b==1){
            return 1;
        }
        
        
        
        
        
        
        
        
        
        return answer;
    }
}