class Solution {
    public int solution(String[] spell, String[] dic) {
        int answer = 2;
        int flag = 0;
        boolean[] bl = new boolean[spell.length];

        for(int i=0; i<dic.length; i++){

            if(dic[i].length() != spell.length){
                continue;
            }

            for(int j=0; j<spell.length; j++){
                if(dic[i].contains(spell[j])){
                    bl[j] = true;
                }
            }

            for(int j=0; j<bl.length; j++){
                if(bl[j] == false){
                    flag = 1;
                    break;
                }
            }

            if(flag == 0) return 1;

            flag = 0;

            for(int j=0; j<bl.length; j++){
                bl[j] = false;
            }
        }

        return answer;
    }
}