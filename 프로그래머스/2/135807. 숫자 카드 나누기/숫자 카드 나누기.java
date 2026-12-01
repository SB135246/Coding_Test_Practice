class Solution {
    public int solution(int[] arrayA, int[] arrayB) {
        int answer1 = 0;
        int r1 = 0;
        
        int answer2 = 0;
        int r2 = 0;
        
        int answer = 0;
        
        
        for(int i=arrayA[0]; i>0; i--){
            if(arrayA[0]%i==0){
                answer1 = i;
                for(int j=0; j<arrayA.length; j++){
                    if(arrayA[j]%i!=0){
                       answer1 = 0;
                        break;
                    }
                }
                if(answer1 !=0)
                    break;
            }
        }
        if(answer1 != 0) {
            for(int i=0; i<arrayB.length; i++){
               if(arrayB[i]%answer1==0){
                    answer1 = 0;
                    break;
                  }
              }
        }
        
        for(int i=arrayB[0]; i>0; i--){
            if(arrayB[0]%i==0){
                answer2 = i;
                for(int j=0; j<arrayB.length; j++){
                    if(arrayB[j]%i!=0){
                       answer2 = 0;
                        break;
                    }
                }
                if(answer2 !=0)
                    break;
            }
        }
        if(answer2 != 0) {
           for(int i=0; i<arrayA.length; i++){
                if(arrayA[i]%answer2==0){
                   answer2 = 0;
                   break;
               }
           }
        }
         
        
        
        answer = Math.max(answer1,answer2);
        
        return answer;
    }
}