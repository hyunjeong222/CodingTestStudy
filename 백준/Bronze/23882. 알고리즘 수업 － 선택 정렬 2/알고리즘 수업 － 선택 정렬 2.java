import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        StringTokenizer st = new StringTokenizer(br.readLine());
        int s = Integer.parseInt(st.nextToken()); // 배열의 크기
        int k = Integer.parseInt(st.nextToken()); // 교환 횟수

        int[] arr = new int[s];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < s; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int maxIdx = 0, cnt = 0;
        for (int i = s-1; i > 0; i--) {
            maxIdx = i;
            for (int j = i-1; j >= 0; j--) {
                if (arr[j] > arr[maxIdx]) {
                    maxIdx = j;
                }
            }

            if (maxIdx != i) {
                int tmp = arr[maxIdx];
                arr[maxIdx] = arr[i];
                arr[i] = tmp;
                cnt++;

                if (cnt == k) {
                    for (int a : arr) {
                        sb.append(a).append(" ");
                    }
                    System.out.println(sb.toString());
                    return;
                }
            }
        }

        System.out.println(-1);

        br.close();
    }
}
