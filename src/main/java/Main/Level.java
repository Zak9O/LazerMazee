package Main;

import java.util.ArrayList;

public class Level {
    
    private Board board;
    
    public Level(ArrayList<PieceWithCoordinates> pieces) {
        board = new Board(pieces);
    }

}
