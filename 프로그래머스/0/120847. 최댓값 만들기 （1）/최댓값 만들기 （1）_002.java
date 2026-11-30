import java.util.Arrays;
class Solution {
    public int solution(int[] numbers) {
        int answer = 0;
        
        int max1 = 0;
        int max2 = 0;
        int k = 0;
        
        for(int i=0; i<numbers.length; i++){
            if(max1<numbers[i]){
                max1 = numbers[i];
                k = i;
            }
        }
        numbers[k] = 0;
        for(int i=0; i<numbers.length; i++){
            if(max2<numbers[i]){
                max2 = numbers[i];
            }
        }
        
        answer = max1 * max2;
        
        return answer;
    }
}