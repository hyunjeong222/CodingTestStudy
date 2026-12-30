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
            for (int j = 0; j < n-1; j++) {
                if (A[j] > A[j+1]) {
                    int tmp = A[j+1];
                    A[j+1] = A[j];
                    A[j] = tmp;
                    // System.out.println(Arrays.toString(A));

                    if (++cnt == k) {
                        sb.append(Math.min(tmp, A[j+1])).append(" ").append(Math.max(tmp, A[j+1])).append("\n");
                        System.out.println(sb.toString());
                        return;
                    }
                }
            }
        }

        System.out.println(-1);

        br.close();
    }
}
