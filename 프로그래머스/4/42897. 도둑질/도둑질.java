import java.util.*;

class Solution {
    public int solution(int[] money) {
        int len = money.length;
        
        int ans = 0;

        int[] dp1 = new int[len]; // 첫 집 텀
        int[] dp2 = new int[len]; // 첫 집 안 텀

        dp1[0] = money[0];
        // 집이 두 개만 있을 땐 큰 집을 턴다
        dp1[1] = Math.max(dp1[0], money[1]);

        dp2[0] = 0;
        dp2[1] = money[1];

        for (int i = 2; i < len; i++) {
            // 현재 집을 털지 않는 경우 vs 현재 집을 터는 경우
            dp1[i] = Math.max(dp1[i-1], dp1[i-2]+money[i]);
            dp2[i] = Math.max(dp2[i-1], dp2[i-2]+money[i]);
        }

        // 첫 집을 터는 경우, 마지막 집은 못터니까 dpO[len-2]까지만 가능
        ans = Math.max(dp1[len-2], dp2[len-1]);
        
        return ans;
    }
}