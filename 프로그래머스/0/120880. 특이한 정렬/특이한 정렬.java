class Solution {
    public int[] solution(int[] numlist, int n) {
        int[] answer = new int[numlist.length];
        boolean[] visited = new boolean[numlist.length];

        for (int i = 0; i < numlist.length; i++) {
            int min = Integer.MAX_VALUE;
            int index = 0;

            for (int j = 0; j < numlist.length; j++) {
                if (visited[j]) {
                    continue;
                }

                int distance = Math.abs(numlist[j] - n);

                if (distance < min) {
                    min = distance;
                    index = j;
                } 
                else if (distance == min && numlist[j] > numlist[index]) {
                    index = j;
                }
            }

            answer[i] = numlist[index];
            visited[index] = true;
        }

        return answer;
    }
}