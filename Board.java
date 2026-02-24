public class Board {
    private int[][] grid;
    public Board(){
        grid=new int[7][7];
        initialize();
    }
    public static final int INVALID = -1;
    public static final int EMPTY = 0;
    public static final int PEG = 1;
    private void initialize(){
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if((i<2 || i>4) && (j<2 || j>4)){
                    grid[i][j]=INVALID;
                }
                else if(i==3 && j==3){
                    grid[i][j]=EMPTY;
                }
                else{
                    grid[i][j]=PEG;
                }
            }
        }
        // for(int i=0;i<grid.length;i++){
        //     for(int j=0;j<grid[0].length;j++){
        //         System.out.printf("%3d",grid[i][j]);
        //     }
        //     System.out.println();
        // }
    }
    public int getCell(int row,int col){
        return grid[row][col];
    }

    public void setCell(int row,int col,int value){
        grid[row][col]=value;
    }

    public boolean isInside(int row,int col){
        if(row>=0 && row<grid.length && col>=0 && col<grid[0].length){
            return true;
        }
        return false;
    }

    public int countPegs(){
        int count=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==PEG){
                    count++;
                }
            }
        }
        return count;
    }

    // public static void main(String[] args){
    //     board obj=new board();
    // }
}
