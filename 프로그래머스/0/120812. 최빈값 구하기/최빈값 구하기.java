class Solution {
    public int solution(int[] array) {
        int answer = 0;
        
        int[] arr = new int[1000];
        for(int i=0; i<array.length; i++){
            arr[array[i]]++;
        }
        int max = 0;
        for(int i=0; i<1000; i++){
            if(max < arr[i]){
                answer = i;
                max = arr[i];
                arr[i] = 0;
            }
        }
        for(int i=0; i<1000; i++){
            if(max == arr[i]){
                return -1;
            }
        }
        
        
        return answer;
    }
}