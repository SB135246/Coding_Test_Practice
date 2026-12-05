class Solution {
    public int solution(int hp) {
        int answer = 0;
        //장군:5 병정:3 개미:1
      
        while(hp>0){

            if(hp/5 != 0){
                hp-=5;
                answer++;
                continue;
            }
            if(hp/3 !=0){
                hp-=3;
                answer++;
                continue;
            }
            if(hp/1 != 0){
                hp-=1;
                answer++;
                continue;
            }
        }
        
        
        
        
        
        return answer;
    }
}