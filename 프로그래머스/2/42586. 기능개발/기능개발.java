
import java.util.*;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {

        ArrayList<Integer> list = new ArrayList<>();
        int t = 0;

        while(t < speeds.length) {
            int answer = 1;

            int pb1 = 100 - progresses[t];
            int sb1 = pb1 / speeds[t];

            if(pb1 % speeds[t] != 0) sb1++;

            while(t + 1 < speeds.length) {
                int epb1 = 100 - progresses[t+1];
                int esb1 = epb1 / speeds[t+1];

                if(epb1 % speeds[t+1] != 0) esb1++;

                if(esb1 > sb1) break;

                t++;
                answer++;
            }

            list.add(answer);
            t++;
        }

        int[] answer = new int[list.size()];

        int k = 0;
        while(k < list.size()) {
            answer[k] = list.get(k);
            k++;
        }

        return answer;
    }
}
