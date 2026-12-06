class Solution {
    public int numIslands(char[][] grid) {

        

        // int m = grid.length;
        // int n = grid[0].length;
        // char[][] visited = new char[m][n];
        // int count = 0;

        // for(int i = 0 ; i < m; i++){
        //     for(int j =0 ; j < n ; j++){

        //         if(grid[i][j] == '1' && visited[i][j] != '1'){
        //             bfs(grid, i, j, visited, m , n );
        //             count++;
        //         }
        //     }
        // }

        // return count;

        int n = grid.length;
        int m = grid[0].length;
        int count = 0;

        char[][] visited = new char[n][m];

        for(int i = 0; i< n; i++){
            for(int j = 0 ; j < m; j++){
                if(grid[i][j] == '1' && visited[i][j] != '1'){
                    bfs(grid, n, m, visited, i, j);
                    count++;
                }
            }
        }

        return count;
    }

    public void bfs(char[][] grid, int n , int m, char[][] visited, int row , int col){

        Queue<int []> q = new LinkedList<>();

        q.offer(new int[]{row, col});
        visited[row][col] = '1';
        int[] dr = {-1,0,1,0};
        int[] dc = {0,1,0,-1};

        while(!q.isEmpty()){

            int size = q.size();
            
        
            for(int i = 0 ; i < size; i++){
                
                int[] cell = q.poll();
                int r = cell[0];
                int c = cell[1];

                for(int k = 0 ; k < 4; k++){

                    int nr = r + dr[k];
                    int nc = c + dc[k];

                    if(nr >= 0 && nr < n &&
                        nc >= 0 && nc < m &&
                        grid[nr][nc] == '1' &&
                        visited[nr][nc] != '1'
                        ){
                            visited[nr][nc]  = '1';
                            q.offer(new int[]{nr, nc});
                        }
                }


            }
        }
    }

    // public void bfs(char[][] grid, int i, int j, char[][] visited, int row, int col){

    //     Queue<int []> q = new LinkedList<>();
    //     visited[i][j] = '1';
    //     q.offer(new int[]{i,j});

    //     int[] dr = {-1,0,1,0};
    //     int[] dc = {0,1,0,-1};

    //     while(!q.isEmpty()){

    //         int size = q.size();

    //         for(int it = 0 ; it < size ; it++){

    //             int[] cell = q.poll();
    //             int r = cell[0];
    //             int c = cell[1];

    //             for(int k = 0 ; k < 4; k++){

    //                 int nr = r + dr[k];
    //                 int nc = c + dc[k];

    //                 if(nr >= 0 && nr < row && nc >= 0 && nc < col && grid[nr][nc] == '1' && visited[nr][nc] != '1'){
    //                     visited[nr][nc] = '1';
    //                     q.offer(new int[]{nr,nc});
    //                 }
    //             }
    //         }
    //     }

    // }



    
}