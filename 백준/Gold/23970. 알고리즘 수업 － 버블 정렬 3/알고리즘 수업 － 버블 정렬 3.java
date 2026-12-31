import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken()); // 배열 크기

        int[] A = new int[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            A[i] = Integer.parseInt(st.nextToken());
        }

        int[] B = new int[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            B[i] = Integer.parseInt(st.nextToken());
        }

        int diff = 0; // 다른 갯수
        for (int i = 0; i < n; i++) {
            if (A[i] != B[i]) diff++;
        }

        if (diff == 0) { // 이미 일치
            System.out.println(1);
            return;
        }


        for (int i = n-1; i > 0; i--) {
            for (int j = 0; j < i; j++) {
                if (A[j] > A[j+1]) {
                    if (A[j] != B[j]) diff--;
                    if (A[j+1] != B[j+1]) diff--;

                    int max = A[j]; int min = A[j+1];
                    A[j] = min; A[j+1] = max;

                    if (A[j] != B[j]) diff++;
                    if (A[j+1] != B[j+1]) diff++;

                    if (diff == 0) {
                        System.out.println(1);
                        return;
                    }
                }
            }
        }

        System.out.println(0);

        br.close();
    }
}
