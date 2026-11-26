
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int M = sc.nextInt();

        String[] str = new String[N];

        for (int i = 0; i < N; i++) {
            str[i] = sc.next();
        }

        int answer = 64;

        // 8 x 8 체스판의 시작 위치
        for (int i = 0; i <= N - 8; i++) {
            for (int j = 0; j <= M - 8; j++) {

                int countW = 0;

                // 현재 위치에서 8 x 8 검사
                for (int k = 0; k < 8; k++) {
                    for (int l = 0; l < 8; l++) {

                        char current = str[i + k].charAt(j + l);

                        // W로 시작하는 체스판과 비교
                        if ((k + l) % 2 == 0) {
                            if (current != 'W') {
                                countW++;
                            }
                        } else {
                            if (current != 'B') {
                                countW++;
                            }
                        }
                    }
                }

                // B로 시작하는 체스판은 64 - countW
                int countB = 64 - countW;

                answer = Math.min(answer, Math.min(countW, countB));
            }
        }

        System.out.println(answer);
        sc.close();
    }
}
