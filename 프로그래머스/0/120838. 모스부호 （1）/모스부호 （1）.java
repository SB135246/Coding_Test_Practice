class Solution {
    public String solution(String letter) {
        String[] morse = {
            ".-", "-...", "-.-.", "-..", ".", "..-.",
            "--.", "....", "..", ".---", "-.-", ".-..",
            "--", "-.", "---", ".--.", "--.-", ".-.",
            "...", "-", "..-", "...-", ".--", "-..-",
            "-.--", "--.."
        };

        String alphabet = "abcdefghijklmnopqrstuvwxyz";
        String[] arr = letter.split(" ");

        String answer = "";

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < morse.length; j++) {
                if (arr[i].equals(morse[j])) {
                    answer += alphabet.charAt(j);
                    break;
                }
            }
        }

        return answer;
    }
}