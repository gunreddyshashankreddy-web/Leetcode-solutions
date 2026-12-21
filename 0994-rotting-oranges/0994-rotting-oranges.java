class Solution {
    public int orangesRotting(int[][] grid) {
        /*
        1. find nr,nc
        2. Trav -> grid[(0,0) -> (nr-1)(nc-1)]
            -> find g[i,j] = 2 -> Queue
            -> find g[i,j] = 1 -> cnt++
        */
        int nr = grid.length;
        int nc = grid[0].length;

        int fo = 0;
        Queue<int[]> q = new LinkedList<>();

        for(int i = 0; i <=nr-1; i++){
            for (int j = 0; j <= nc-1; j++){
                if(grid[i][j] == 2){
                    q.offer(new int[]{i,j});
                }
                else if(grid[i][j] == 1){
                    fo++;
                }
            }
        }
        if(fo == 0){
            return 0;
        }
        int min = 0;
        int[][] dir = {{0,1},{0,-1},{1,0},{-1,0}};

        while(!q. isEmpty() && fo > 0){
            int size = q.size();
            min++;
            for( int i =0; i < size; i++){
                int[] ele = q.poll();
                int x = ele[0];
                int y = ele[1];
                for(int[] cor : dir){
                    int row = x + cor[0];
                    int col = y + cor[1];
                    if(row >= 0 && row < nr && col >= 0 && col < nc && grid[row][col] == 1){
                        // valid grid, it contacs Fresh Orange
                        fo--;
                        q.offer(new int[]{row, col});
                        grid[row][col] = 2;
                    }
                }
            }
        }
        if(fo == 0){
            return min;
        }
        else{
            return -1;
        }
    }
}