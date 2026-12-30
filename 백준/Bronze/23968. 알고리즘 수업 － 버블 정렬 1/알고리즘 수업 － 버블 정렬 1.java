import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken()); // 배열 크기
        int k = Integer.parseInt(st.nextToken()); // 교환 횟수

        int[] A = new int[n];

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            A[i] = Integer.parseInt(st.nextToken());
        }

        int cnt = 0;
        for (int i = n-1; i > 0; i--) {
            boolean flag = false;
            for (int j = 0; j < i; j++) {
                if (A[j] > A[j+1]) {
                    int max = A[j]; int min = A[j+1];
                    A[j] = min; A[j+1] = max;
                    flag = true;
                    // System.out.println(Arrays.toString(A));

                    if (++cnt == k) {
                        sb.append(min).append(" ").append(max).append("\n");
                        System.out.println(sb.toString());
                        return;
                    }
                }
            }

            if (!flag) break;
        }

        System.out.println(-1);

        br.close();
    }
}
