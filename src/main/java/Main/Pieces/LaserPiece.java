package Main.Pieces;

import Main.Orientations.Orientation;

public class LaserPiece extends NotATokenPiece {

    public LaserPiece(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    public LaserPiece() {
        super();
    }

    @Override
    public Orientation[] hitByLaser(Orientation pieceOrientation, Orientation laserOrientation) {
        return null;
    }
    @Override
    public int hashCode() {
        int result = 7;
        int c1,c2;
        c1 = this.isMovable ? 0 : 1;
        c2 = this.isRotatable ? 0 : 1;
        result = 37*result* (c1+c2);
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        LaserPiece other = (LaserPiece) obj;
        return this.getIsMovable() == other.getIsMovable() &&
                this.getIsRotatable() == other.getIsRotatable();
    }
}
