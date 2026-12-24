import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken()); // 배열의 크기
        int k = Integer.parseInt(st.nextToken()); // 교환 횟수

        int[] A = new int[n];
        HashMap<Integer, Integer> map = new HashMap<>();
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            A[i] = Integer.parseInt(st.nextToken());
            map.put(A[i], i);          // 값 → 인덱스
        }

        int[] sorted = A.clone();
        Arrays.sort(sorted);

        int cnt = 0;
        for (int i = n-1; i > 0; i--) {
            int max = sorted[i];
            int idx = map.get(max);

            if (idx == i) continue;

            int tmp = A[i];
            A[idx] = tmp;
            map.put(tmp, idx);
            map.put(max, i);

            if (++cnt == k) {
                sb.append(Math.min(max, tmp)).append(" ").append(Math.max(max, tmp));
                System.out.println(sb.toString());
                return;
            }
        }

        System.out.println(-1);

        br.close();
    }
}
