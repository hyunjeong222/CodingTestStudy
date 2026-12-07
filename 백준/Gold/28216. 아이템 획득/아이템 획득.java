import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
   static public class Item implements Comparable<Item> {
        int pos; long sum;
        public Item (int pos, long sum) {
            this.pos = pos; this.sum = sum;
        }
        @Override
        public int compareTo(Item o) {
            return Integer.compare(this.pos, o.pos);
        }
    }

    static final int MAX = 200_000;
    static List<Item>[] listX = new List[MAX+1];
    static List<Item>[] listY = new List[MAX+1];

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken()); // 상자의 개수
        int Q = Integer.parseInt(st.nextToken()); // 이동 횟수

        for (int i = 1; i <= MAX; i++) {
            listX[i] = new ArrayList<>();
            listY[i] = new ArrayList<>();
            listX[i].add(new Item(0, 0)); // 더미
            listY[i].add(new Item(0, 0)); // 더미
        }

        int x, y;
        long w;
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            // 상자의 위치
            x = Integer.parseInt(st.nextToken());
            y = Integer.parseInt(st.nextToken());
            // 얻을 수 있는 아이템 개수
            w = Long.parseLong(st.nextToken());

            listX[x].add(new Item(y, w));
            listY[y].add(new Item(x, w));
        }

        // 누적합
        for (int i = 1; i <= MAX; i++) {
            if (!listX[i].isEmpty()) {
                Collections.sort(listX[i]);
                for (int j = 1; j < listX[i].size(); j++) {
                    listX[i].get(j).sum += listX[i].get(j-1).sum;
                }
            }
            if (!listY[i].isEmpty()) {
                Collections.sort(listY[i]);
                for (int j = 1; j < listY[i].size(); j++) {
                    listY[i].get(j).sum += listY[i].get(j-1).sum;
                }
            }
        }

        int nowX = 1;
        int nowY = 1;
        long totalItems = 0;
        int d, v;
        for (int i = 0; i < Q; i++) {
            st = new StringTokenizer(br.readLine());
            // 이동 방향
            d = Integer.parseInt(st.nextToken());
            // 거리
            v = Integer.parseInt(st.nextToken());

            if (d == 0) { // x좌표가 증가하는 방향
                int nextX = nowX+v;
                totalItems += getSum(listY[nowY], nowX+1, nextX);
                nowX = nextX;
            } else if (d == 1) { // y좌표가 증가하는 방향
                int nextY = nowY+v;
                totalItems += getSum(listX[nowX], nowY+1, nextY);
                nowY = nextY;
            } else if (d == 2) { // x좌표가 감소하는 방향
                int nextX = nowX-v;
                totalItems += getSum(listY[nowY], nextX, nowX-1);
                nowX = nextX;
            } else { // d == 3, y좌표가 감소하는 방향
                int nextY = nowY-v;
                totalItems += getSum(listX[nowX], nextY, nowY-1);
                nowY = nextY;
            }
        }

        System.out.println(totalItems);

        br.close();
    }

    private static long getSum(List<Item> list, int left, int right) {
        if (list.isEmpty() || left > right) return 0;

        int startIdx = lowerCase(list, left);
        int endIdx = upperCase(list, right)-1;

        if (startIdx > endIdx) return 0;
        return list.get(endIdx).sum - list.get(startIdx-1).sum;
    }

    private static int upperCase(List<Item> list, int target) {
        int left = 1;
        int right = list.size();

        while (left < right) {
            int mid = (left+right) / 2;

            if (list.get(mid).pos > target) {
                right = mid;
            } else {
                left = mid+1;
            }
        }

        return left;
    }

    private static int lowerCase(List<Item> list, int target) {
        int left = 1;
        int right = list.size();

        while (left < right) {
            int mid = (left+right) / 2;

            if (list.get(mid).pos >= target) {
                right = mid;
            } else {
                left = mid+1;
            }
        }

        return left;
    }
}