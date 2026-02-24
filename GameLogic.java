public class GameLogic {
    private Board board;
    public GameLogic(Board board){
        this.board=board;
    }
    public boolean isValidMove(int sr,int sc,int dr,int dc){
        int midr=(sr+dr)/2;
        int midc=(sc+dc)/2;

        if(board.isInside(sr,sc) && board.isInside(dr,dc) && board.getCell(sr,sc)==Board.PEG && board.getCell(dr,dc)==Board.EMPTY && ((sr==dr && Math.abs(sc-dc)==2) || (sc==dc && Math.abs(sr-dr)==2)) && board.getCell(midr,midc)==Board.PEG){
            return true;
        }
        
        return false;
    }
    public boolean makeMove(int sr,int sc,int dr,int dc){
        if(isValidMove(sr,sc,dr,dc)){
            board.setCell(sr,sc,Board.EMPTY);
            board.setCell(dr,dc,Board.PEG);
            board.setCell((sr+dr)/2,(sc+dc)/2,Board.EMPTY);
            return true;
        }
        else{
            return false;
        }
    }
}
