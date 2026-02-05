import java.util.ArrayList;
import java.util.Collections;
import java.awt.Point;
import java.util.Arrays;
public class DS8_AStar {
    public static DS8_Path_Solution aStar_Simple(char[][] maze) {
        int rows = maze.length;
        int cols = 0;
        for (char[] r : maze) cols = Math.max(cols, r.length);
        int[][] gValues = new int[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < maze[r].length; c++) {
                gValues[r][c] = Integer.MAX_VALUE;
            }
        }
        ArrayList<DS8_AStar_Node> open = new ArrayList<>();
        Point start = null, end = null;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < maze[r].length; c++) {
                if (maze[r][c] == 'S') start = new Point(c, r);
                else if (maze[r][c] == 'E') end = new Point(c, r);
            }
        }
        if (start == null || end == null)
            return null;
        DS8_AStar_Node starting = new DS8_AStar_Node(start, null, 0, getH(start, end));
        open.add(starting);
        gValues[start.y][start.x] = 0;
        int[][] directions = { {0,1}, {0,-1}, {1,0}, {-1,0} }; // right, left, down, up
        while (!open.isEmpty()) {
            Collections.sort(open);
            DS8_AStar_Node current = open.remove(0);
            if (current.getLocation().equals(end)) {
                return Solution(current);
            }
            for (int[] d : directions) {
                Point p = (Point)current.getLocation();
                int nx = (int)p.getX() + d[0];
                int ny = (int)p.getY() + d[1];
                if (ny < 0 || ny >= rows || nx < 0 || nx >= maze[ny].length) continue;
                if (maze[ny][nx] == 'W') continue;
                int tentativeG = current.getG() + 1;
                if (tentativeG < gValues[ny][nx]) {
                    gValues[ny][nx] = tentativeG;
                    DS8_AStar_Node neighbor = new DS8_AStar_Node(
                            new Point(nx, ny),
                            current,
                            tentativeG,
                            getH(new Point(nx, ny), end)
                    );
                    open.add(neighbor);
                }
            }
        }

        return null; //no solulu
    }
    private static int getH(Point a, Point b) {
        return Math.abs(a.x - b.x) + Math.abs(a.y - b.y);
    }
    private static DS8_Path_Solution Solution(DS8_AStar_Node goal) { //gets the solution based off your goal position
        ArrayList<Point> path = new ArrayList<>();
        DS8_AStar_Node current = goal;
        while (current != null) {
            path.add((Point)current.getLocation());
            current = current.getParent();
        }
        Collections.reverse(path);
        return new DS8_Path_Solution(path, path.size() - 1);
    }
    public static DS8_Path_Solution aStar_JetPack(char[][] maze) {
        int rows = maze.length;
        int cols = 0;
        for (char[] r : maze) cols = Math.max(cols, r.length);
        int[][] fuel = new int[rows][cols];
        for (int r = 0; r < rows; r++)
            Arrays.fill(fuel[r], Integer.MAX_VALUE);
        Point start = null, end = null;
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < maze[r].length; c++) {
                if (maze[r][c] == 'S') start = new Point(c, r);
                if (maze[r][c] == 'E') end = new Point(c, r);
            }
        if (start == null || end == null) return null;
        ArrayList<DS8_AStar_Node<Point>> open = new ArrayList<>();
        DS8_AStar_Node<Point> starting = new DS8_AStar_Node<>(start, null, 0, getHeir(start, end));
        open.add(starting);
        fuel[start.y][start.x] = 0;
        int[][] directions = {
                {0,1}, {0,-1}, {1,0}, {-1,0}, {1,1}, {1,-1}, {-1,1}, {-1,-1}
        };
        while (!open.isEmpty()) {
            open.sort((a,b) -> {
                if (a.getG() != b.getG()) return a.getG() - b.getG();
                return a.getF() - b.getF();
            });
            DS8_AStar_Node<Point> current = open.remove(0);
            if (current.getLocation().equals(end))
                return buildSolution(current);
            Point cp = current.getLocation();
            for (int[] d : directions) {
                int nx = cp.x + d[0];
                int ny = cp.y + d[1];
                if (ny < 0 || ny >= rows || nx < 0 || nx >= maze[ny].length) continue;
                int stepCost = (maze[ny][nx] == 'O') ? 1 : 0;
                int maybe = current.getG() + stepCost;
                if (maybe < fuel[ny][nx]) {
                    fuel[ny][nx] = maybe;
                    DS8_AStar_Node<Point> neighbor = new DS8_AStar_Node<>(new Point(nx, ny), current, maybe, getHeir(new Point(nx, ny), end));
                    if (stepCost == 0) open.add(0, neighbor);
                    else open.add(neighbor);
                }
            }
        }
        return null;
    }
    private static int getHeir(Point a, Point b) { //getH but also for diagonals
        return Math.abs(a.x - b.x) + Math.abs(a.y - b.y);
    }
    private static DS8_Path_Solution buildSolution(DS8_AStar_Node<Point> goal) { //makes the solutions
        ArrayList<Point> path = new ArrayList<>();
        DS8_AStar_Node<Point> current = goal;
        while (current != null) {
            path.add(current.getLocation());
            current = current.getParent();
        }
        Collections.reverse(path);
        return new DS8_Path_Solution(path, goal.getG());
    }
}