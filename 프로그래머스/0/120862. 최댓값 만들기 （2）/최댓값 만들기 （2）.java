import java.util.Arrays;
class Solution {
    public int solution(int[] numbers) {
        int answer = 0;
        int answer1 = 0;
        int answer2 = 0;
        Arrays.sort(numbers);
        answer1 = numbers[numbers.length-1] * numbers[numbers.length-2];
        answer2 = numbers[0] * numbers[1];
        
        answer = Math.max(answer1,answer2);
        
        
        
        
        return answer;
    }
}