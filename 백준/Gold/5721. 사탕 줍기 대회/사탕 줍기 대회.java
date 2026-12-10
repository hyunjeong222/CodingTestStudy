import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        StringTokenizer st;
        int[] map, tmp;
        while (true) {
            st = new StringTokenizer(br.readLine());
            int m = Integer.parseInt(st.nextToken());
            int n = Integer.parseInt(st.nextToken());

            if (m == 0 && n == 0) break;

            map = new int[m+1];
            tmp = new int[n+1];

            int[] rowDp = new int[n+1]; // i번째 행에서 인접한 열을 고르지 않고 만들 수 있는 최대 합

            for (int i = 1; i <= m; i++) {
                st = new StringTokenizer(br.readLine());
                for (int j = 1; j <= n; j++) {
                    tmp[j] = Integer.parseInt(st.nextToken());
                }

                rowDp[1] = tmp[1];
                for (int j = 2; j <= n; j++) {
                    rowDp[j] = Math.max(rowDp[j-1], rowDp[j-2]+tmp[j]);
                }

                map[i] = rowDp[n];
            }

            int[] colDp = new int[m+1]; // 인접한 행을 고르지 않고 만들 수 있는 최대 합을 구하기
            colDp[1] = map[1];
            for (int i = 2; i <= m; i++) {
                colDp[i] = Math.max(colDp[i-1], colDp[i-2]+map[i]);
            }

            sb.append(colDp[m]).append("\n");
        }

        System.out.println(sb.toString());

        br.close();
    }
}
