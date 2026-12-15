class Solution {
    public int solution(int chicken) {
        int answer = 0;
        int service = 0;
        //10장당 1개, 서비스치킨에도 쿠폰 발급.
        service = chicken%10;
        service += chicken/10;
        //109
        answer = chicken/10;
        while(service>9){
            answer++;
            service-=10;
            service++;
        }
        
        
        
        
        
        
        
        
        return answer;
    }
}