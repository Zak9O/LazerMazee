package Main.Pieces;
import Main.Laser;
import Main.Orientation;
import static Main.Orientation.OrientationAdd;
import static Main.Orientation.OrientationSub;

public class TargetPiece extends ReflectivePiece {

    public boolean AmIATarget;
    public boolean WasMyTargetHitByLaser;

    public TargetPiece(boolean isMovable, boolean isRotatable, boolean mustBeHitOnTarget) {
        super(isMovable, isRotatable);
        AmIATarget = mustBeHitOnTarget;
    }

    public TargetPiece() {
        super();
    }

    @Override
    public Laser isHit(Orientation orientationOfTheHitPiece, Laser laser) {

        setnotHitByLaserYet(true);

        if (orientationOfTheHitPiece.isSameAs(laser.getOrientation())) {
            laser.setDidICrash(false);
            this.WasMyTargetHitByLaser = true;

        } else if (orientationOfTheHitPiece.Plus90degrees(laser.getOrientation())) {
            laser.setDidICrash(true);

        } else {
            laser = Reflect(orientationOfTheHitPiece,laser);
            }

        return laser;
    }

    @Override
    public Laser Reflect(Orientation orientationOfTheHitPiece, Laser laser) {

        if (orientationOfTheHitPiece.isOppositeTo(laser.getOrientation()))
            laser.setOrientation(OrientationAdd(laser.getOrientation(), Orientation.UP));

        else {
            laser.setOrientation(OrientationSub(laser.getOrientation(), Orientation.UP));
        }
        return laser;
    }
}

