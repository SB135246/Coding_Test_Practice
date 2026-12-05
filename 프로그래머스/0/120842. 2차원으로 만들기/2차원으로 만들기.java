class Solution {
    public int[][] solution(int[] num_list, int n) {
        int k = num_list.length/n;
        int[][] answer = new int[k][n];
        
        int l = 0;
        for(int i=0; i<k; i++){
            for(int j=0; j<n; j++){
                answer[i][j] = num_list[l];
                l++;
            }
        }
        
        
        
        
            
        return answer;
    }
}