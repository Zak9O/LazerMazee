package Main.Pieces;

import Main.LaserShot;
import Main.Orientation;

public interface Reflective {

    public abstract LaserShot Reflect(Orientation orientationOfTheHitPiece, LaserShot laser);

    }


