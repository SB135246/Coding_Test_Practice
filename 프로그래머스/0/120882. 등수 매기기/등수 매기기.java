class Solution {
    public int[] solution(int[][] score) {
        int[] answer = new int[score.length];
        int[] answer1 = new int[score.length];
        for(int i=0; i<score.length; i++){
            for(int j=0; j<score[i].length; j++){
                answer[i] += score[i][j];
            }
        }
        //answer 배열에 1차원으로 더한거 채워짐.
        int max = -1;
        int count = 0;
        int ex = 1;
        for(int i=0; i<answer.length; i++){
            for(int j=0; j<answer.length; j++){
                if(max<answer[j]){
                    max = answer[j];
                }
            }
            //max : 가장큰값 idx:인덱스 ex:들어갈 순위
            for(int j=0; j<answer.length; j++){
                if(max==answer[j]){
                    answer1[j] = ex;
                    answer[j] = -1;
                    count++;
                }
            }
            
            ex = ex+count;
            count=0;
            max=0;
            
            
        }
        
        
        
        return answer1;
    }
}