class Solution {
    public String[] solution(String my_str, int n) {
        if(my_str.length()%n==0){
            String[] answer = new String[my_str.length()/n];
            int j = 0;
            for(int i=0; i<my_str.length()/n; i++){
                answer[i] = my_str.substring(j,j+n);
                j = j+n;
            }
            
            return answer;
            
            
        }else{
            String[] answer = new String[my_str.length()/n+1];
            int j=0;
            for(int i=0; i<my_str.length()/n+1; i++){
                int a = my_str.length()/n;
                if(i==a){
                    answer[i] = my_str.substring(j,my_str.length());
                    break;
                }
                
                answer[i] = my_str.substring(j,j+n);
                j = j+n;
            }
            return answer;
        }
        
        
    }
}