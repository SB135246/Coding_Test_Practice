class Solution {
    public int solution(int[] sides) {
        int answer = 0;
        int max = Math.max(sides[0], sides[1]);
        int min = Math.min(sides[0], sides[1]);

        // case1: max가 가장 긴 변
        int c1 = max - min + 1;
        while(c1 <= max){
            answer++;
            c1++;
        }

        // case2: 나머지 한 변이 가장 긴 경우
        int c2 = max + min - 1;
        while(c2 > max){
            answer++;
            c2--;
        }

        return answer;
    }
}