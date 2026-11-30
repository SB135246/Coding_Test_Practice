class Solution {
    public int[] solution(int money) {
        int[] answer = new int[2];
        
        int a = 0;
        int change = 0;
        
        while(money>=5500){
            money = money-5500;
            a++;
        }
        change = money;
        
        answer[0] = a;
        answer[1] = change;
        
        
        
        
        
        
        
        return answer;
    }
}