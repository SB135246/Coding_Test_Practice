class Solution {
    public int[] solution(String[] keyinput, int[] board) {
        int[] answer = new int[2];
        int col = board[0] / 2;
        int row = board[1] / 2;

        for(int i=0; i<keyinput.length; i++){
            switch(keyinput[i]){
                case "left":
                    if(answer[0] - 1 >= -col){
                        answer[0]--;
                    }
                    break;

                case "right":
                    if(answer[0] + 1 <= col){
                        answer[0]++;
                    }
                    break;

                case "down":
                    if(answer[1] - 1 >= -row){
                        answer[1]--;
                    }
                    break;

                case "up":
                    if(answer[1] + 1 <= row){
                        answer[1]++;
                    }
                    break;
            }
        }

        return answer;
    }
}