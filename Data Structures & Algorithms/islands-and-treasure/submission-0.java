class Solution {

    final int INF = 2147483647;


    public void islandsAndTreasure(int[][] grid) {

        int r = grid.length;
        int c = grid[0].length;

        int[][] dirs = new int[][]{{-1, 0}, {1, 0}, {0, 1}, {0, -1}};

        for(int i = 0; i < r; i++) {
            for(int j = 0; j < c; j++) {

                //Start BFS
                if(grid[i][j] == 0) {

                    Queue<int[]> q = new LinkedList<>();
                    q.offer(new int[]{i, j});

                    while(!q.isEmpty()) {

                        int[] top = q.poll();
                        int qi = top[0];
                        int qj = top[1];
                        int level = grid[qi][qj];

                        for(int[] dir: dirs) {
                            int ni = top[0] + dir[0];
                            int nj = top[1] + dir[1];

                            if(ni >= 0 && ni < r && nj >= 0 && nj < c && grid[ni][nj] > (level + 1)) {
                            grid[ni][nj] = level + 1;
                            q.offer(new int[]{ni, nj, level + 1});
                            }
                        }
                    }
                }
            }
        }       
        
    }
}
