class Solution {
    public int[] solution(int[] emergency) {
        int[] answer = new int[emergency.length];
        
        
        for(int j=0; j<emergency.length; j++){
            int max = 0;
            int k = 0;
            for(int i=0; i<emergency.length; i++){
                if(max<emergency[i]){
                    k = i;
                    max = emergency[i];
                }
            }
            answer[k] = j+1;
            emergency[k] = 0;
        }
        
        return answer;
    }
}