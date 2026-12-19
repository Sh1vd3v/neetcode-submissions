class Solution {

    public int maxAreaOfIsland(int[][] grid) {

        int ans = 0 ;
        for(int i = 0 ; i < grid.length; i++){
            for(int j = 0 ; j < grid[0].length; j++){
                if(grid[i][j] != 0 ){
                    ans = Math.max(ans, calculate (i,j,0, grid ));
                }       
            }
        }

        return ans;
        
    }

    private int calculate(int i , int j , int sum, int [][] grid){

        //System.out.println(i + " " + j +  " " + grid.length);
        if( i >= grid.length || j >= grid[0].length 
            || i < 0 || j < 0 || grid[i][j] == 0) return 0;

        grid[i][j] = 0;

        return 1 + calculate(i+1, j , 0 , grid)
                + calculate(i, j+1 , 0 , grid)
                + calculate(i-1, j , 0 , grid)
                + calculate(i, j-1 , 0 , grid);
    }


}
