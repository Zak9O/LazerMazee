package Main.Pieces;
import Main.Laser;
import Main.Orientation;
import com.sun.org.apache.xpath.internal.operations.Or;

public class TargetPiece extends ReflectivePiece {

    private boolean MustBeHitOnTarget;

    public TargetPiece() {
    }

    public TargetPiece(boolean isMovable, boolean isRotatable, boolean mustBeHitOnTarget) {
        super(isMovable, isRotatable);
        MustBeHitOnTarget = mustBeHitOnTarget;
    }

    @Override
    public Laser isHit(Orientation orientationOfTheHitPiece, Laser laser) {

        if (orientationOfTheHitPiece.isSameAs(laser.getOrientation())) {
            laser.setDidIHitTarget();
        }

        if (orientationOfTheHitPiece.isOppositeTo(laser.getOrientation())) {
            laser.setOrientation(laser.getOrientation() + Orientation.UP  );
        }
        if (orientationOfTheHitPiece.Minus90degrees(laser.getOrientation())) {
            laser.setDidICrash();
        }

        }

    @Override
    public Laser Reflective() {
        return null;
    }

    // return laser;
    }
}

