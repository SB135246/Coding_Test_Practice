class Solution {
    public int solution(int[] array, int n) {
        int answer = 0;
        int max = 0;
        int a = Integer.MAX_VALUE;
        for(int i=0; i<array.length; i++){
            max = n-array[i];
            max = Math.abs(max);
            
            if(max<a){
                a = max;
                answer = array[i];
            }
            else if(max==a){
                answer = Math.min(answer,array[i]);
            }
            
            
        }
        
        
        
        
        return answer;
    }
}