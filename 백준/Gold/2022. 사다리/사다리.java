import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        double x = Double.parseDouble(st.nextToken());
        double y = Double.parseDouble(st.nextToken());
        double c = Double.parseDouble(st.nextToken()); // 교차지점

        double left = 0.0; double right = Math.min(x, y);
        for (int i = 0; i < 100; i++) { // 오차조건
            double mid = (left + right) / 2;

            double h1 = Math.sqrt(x * x - mid * mid);
            double h2 = Math.sqrt(y * y - mid * mid);
            double cc = (h1 * h2) / (h1 + h2);

            if (c < cc) left = mid;
            else right = mid;
        }

        System.out.printf("%.3f%n", left);

        br.close();
    }
}
