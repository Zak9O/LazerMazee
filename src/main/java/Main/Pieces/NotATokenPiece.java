package Main.Pieces;


import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME)
@JsonSubTypes({
        @JsonSubTypes.Type(value = CellBlocker.class, name = "CellBlocker"),
        @JsonSubTypes.Type(value = LaserPiece.class, name = "LaserPiece")}
)
public abstract class NotATokenPiece extends Piece {
    public NotATokenPiece(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    public NotATokenPiece() {
        super();
    }


}
