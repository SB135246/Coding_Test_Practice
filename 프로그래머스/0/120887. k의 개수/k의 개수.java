class Solution {
    public int solution(int i, int j, int k) {
        int answer = 0;
        
        for(int num=i; num<=j; num++){
            String str = String.valueOf(num);
            for(int q=0; q<str.length(); q++){
                if(str.charAt(q) == k+'0')
                    answer++;
            }
        }
        
        
        
        
        
        
        return answer;
    }
}