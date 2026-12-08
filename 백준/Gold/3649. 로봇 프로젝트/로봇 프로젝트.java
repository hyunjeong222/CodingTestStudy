import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) {
            int x = Integer.parseInt(line) * 10_000_000; // 구멍의 너비
            int n = Integer.parseInt(br.readLine()); // 레고 조각의 수

            long[] l = new long[n];
            for (int i = 0; i < n; i++) {
                l[i] = Long.parseLong(br.readLine());
            }
            Arrays.sort(l);

            int left = 0;
            int right = n-1;
            boolean flag = false;
            while (left < right) {
                long sum = l[left]+l[right];

                if (sum == x) {
                    sb.append("yes ").append(l[left]).append(" ").append(l[right]).append("\n");
                    flag = true;
                    break;
                } else if (sum < x) left++;
                else right--;
            }

            if (!flag) sb.append("danger").append("\n");
        }

        System.out.println(sb.toString());

        br.close();
    }
}
