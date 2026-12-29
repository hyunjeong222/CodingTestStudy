import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken()); // 배열 크기

        int[] A = new int[n];
        HashMap<Integer, Integer> map = new HashMap<>(); // value. idx

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            A[i] = Integer.parseInt(st.nextToken());
            map.put(A[i], i);
        }

        int[] sorted = A.clone();
        Arrays.sort(sorted);

        int[] B = new int[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            B[i] = Integer.parseInt(st.nextToken());
        }
        
        // 처음부터 같은 경우
        if (Arrays.equals(A, B)) {
            System.out.println(1);
            return;
        }

        for (int i = n-1; i > 0; i--) {
            int max = sorted[i];
            int idx = map.get(max);

            if (idx == i) continue;

            int tmp = A[i];
            A[i] = max;
            A[idx] = tmp;

            map.put(tmp, idx);
            map.put(max, i);

            if (Arrays.equals(A, B)) {
                System.out.println(1);
                return;
            }
        }

        System.out.println(0);

        br.close();
    }
}
