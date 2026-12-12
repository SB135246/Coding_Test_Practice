class Solution {
    public String solution(String[] id_pw, String[][] db) {
        String answer = "fail";
        boolean pw = false;
        boolean id = false;
        boolean pw1 = false;
        boolean id1 = false;

        for(int i=0; i<db.length; i++){
            for(int j=0; j<db[i].length; j++){
                if(id_pw[0].equals(db[i][0])){
                    id = true;
                    id1 = true;
                }
                if(id_pw[1].equals(db[i][1])){
                    pw = true;
                    pw1 = true;
                }
            }

            if(id1 == true && pw1 == true){
                answer = "login";
                return answer;
            }

            id1 = false;
            pw1 = false;
        }

        if(id == true){
            answer = "wrong pw";
        }

        return answer;
    }
}