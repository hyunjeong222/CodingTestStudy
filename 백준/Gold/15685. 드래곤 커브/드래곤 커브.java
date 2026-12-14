import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
    static  final int RIGHT = 0;
    static  final int UP = 1;
    static  final int LEFT = 2;
    static  final int DOWN = 3;
    static boolean[][] map = new boolean[101][101];
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int n = Integer.parseInt(br.readLine());

        StringTokenizer st;
        int x, y, d, g;
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            // 드래곤 커브의 시작 점
            x = Integer.parseInt(st.nextToken());
            y = Integer.parseInt(st.nextToken());
            // 시작 방향
            d = Integer.parseInt(st.nextToken());
            // 세대
            g = Integer.parseInt(st.nextToken());

            draw(x, y, getDirections(d, g));
        }

        System.out.println(getSquares());

        br.close();
    }

    private static int getSquares() {
        int cnt = 0;

        for (int i = 0; i < 100; i++) {
            for (int j = 0; j < 100; j++) {
                if (map[i][j] && map[i+1][j]&&map[i][j+1]&&map[i+1][j+1]) cnt++;
            }
        }

        return cnt;
    }

    private static List<Integer> getDirections(int d, int g) {
        List<Integer> directions = new ArrayList<>();
        directions.add(d);

        while (g --> 0) { // 세대가 0이 될 때까지
            for (int i = directions.size()-1; i >= 0; i--) {
                int direction = (directions.get(i)+1) % 4;
                directions.add(direction);
            }
        }

        return directions;
    }

    private static void draw(int x, int y, List<Integer> directions) {
        map[x][y] = true;

        for (int direction : directions) {
            switch (direction) {
                case RIGHT :
                    map[++x][y] = true;
                    break;
                case UP :
                    map[x][--y] = true;
                    break;
                case LEFT :
                    map[--x][y] = true;
                    break;
                case DOWN :
                    map[x][++y] = true;
                    break;
            }
        }
    }
}
