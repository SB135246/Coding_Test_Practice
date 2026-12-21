class Solution {
    public int solution(String A, String B) {
        if (A.equals(B)) return 0;

        String str1 = A;
        int maxcount = A.length();
        int count = 0;

        // 오른쪽으로 밀기
        while (count < maxcount) {
            String str = "";
            char ch = str1.charAt(str1.length() - 1);

            for (int i = 0; i < str1.length() - 1; i++) {
                str += str1.charAt(i);
            }

            str = ch + str;
            count++;

            if (str.equals(B)) return count;

            str1 = str;
        }

        return -1;
    }
}
