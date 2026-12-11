import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static final int DAY_MINUTES = 24*60;
    static final int NIGHT_START = 22*60;
    static final int NIGHT_END = 8*60;
    static final int NIGHT_CUT = 3*60; // 3시 지나면 야간 정액 사용 시간이 5시간 미만
    static final int NIGHT_MIN_DURATION = 5*60; // 야간 정액은 5시간 이상 사용해야 이득
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        StringTokenizer st;
        int t = Integer.parseInt(br.readLine());
        while (t --> 0) {
            st = new StringTokenizer(br.readLine());
            String[] hm = st.nextToken().split(":");
            int startTime = (Integer.parseInt(hm[0])*60)+Integer.parseInt(hm[1]); // 시작 시간 (분단위 통일)
            int d = Integer.parseInt(st.nextToken()); // 이용시간

            sb.append(calcMinFee(startTime, d)).append("\n");
        }

        System.out.println(sb.toString());

        br.close();
    }

    private static int calcMinFee(int now, int d) {
        int fee = 0;

        while (d > 0) {
            now %= DAY_MINUTES;

            if (isNight(now, d)) { // 야간 요금 적용
                fee += 5000;

                int untilNight = (now < NIGHT_END) ? (NIGHT_END-now) : (DAY_MINUTES-now+NIGHT_END); // 지금부터 야간 정액이 끝나기까지 남은 분
                d -= Math.min(d, untilNight);
                now = NIGHT_END;
            } else {
                int step = Math.min(d, 60);
                fee += 1000;
                d -= step;
                now += step;
            }
        }

        return fee;
    }

    private static boolean isNight(int now, int d) {
        if (d < NIGHT_MIN_DURATION) {
            return false;
        }

        return NIGHT_START <= now || now < NIGHT_CUT;
    }
}
