package Main.Pieces;
import Main.Board;
import Main.Lazer;
public class LazerPiece extends Piece {


    public LazerPiece() {
        super();
    }

    public LazerPiece(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }


    public boolean PressButton(Board configuration) {

        Lazer lazer1 = new Lazer();
        return lazer1.isSolutionCorrect(configuration, this);
    }
}



