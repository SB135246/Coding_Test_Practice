class Solution {
    public String solution(String polynomial) {
        String answer = "";
        String[] str = polynomial.split(" ");
        int[] arr = new int[2];

        for (int i = 0; i < str.length; i++) {
            if (str[i].contains("x")) {
                String a = str[i].replace("x", "");

                if (a.equals("")) {
                    arr[0] += 1;
                } else {
                    arr[0] += Integer.parseInt(a);
                }
            } else if (!str[i].equals("+")) {
                arr[1] += Integer.parseInt(str[i]);
            }
        }

        if (arr[0] != 0) {
            if (arr[0] == 1) {
                answer += "x";
            } else {
                answer += arr[0] + "x";
            }
        }

        if (arr[1] != 0) {
            if (!answer.equals("")) {
                answer += " + ";
            }
            answer += arr[1];
        }

        return answer;
    }
}