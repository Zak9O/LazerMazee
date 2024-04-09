package Main.Pieces;

import Main.Laser;
import Main.Orientation;

public interface Reflective {

    public abstract Laser Reflect(Orientation orientationOfTheHitPiece, Laser laser);

    }


