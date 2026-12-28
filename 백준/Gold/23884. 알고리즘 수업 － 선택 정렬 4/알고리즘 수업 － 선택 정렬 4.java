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
        HashMap<Integer, Integer> map = new HashMap<>(); // value, idx

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            A[i] = Integer.parseInt(st.nextToken());
            map.put(A[i], i);
        }

        int[] sorted = A.clone();
        Arrays.sort(sorted);

        int cnt = 0;
        for (int i = n-1; i > 0; i--) {
            int max = sorted[i];
            int idx = map.get(max);

            if (i == idx) continue;

            int tmp = A[i];
            A[i] = max;
            A[idx] = tmp;

            map.put(tmp, idx);
            map.put(max, i);

            if (++cnt == k) {
                for (int a : A) {
                    sb.append(a).append(" ");
                }
                System.out.println(sb.toString());
                return;
            }
        }

        System.out.println(-1);

        br.close();
    }
}
