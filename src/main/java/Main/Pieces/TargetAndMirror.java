package Main.Pieces;
import Main.Laser;
import Main.Orientation;
import static Main.Orientation.OrientationAdd;
import static Main.Orientation.OrientationSub;

public class TargetAndMirror extends Piece implements Reflective,Crashable {

    public boolean AmIATarget;
    public boolean WasMyTargetHitByLaser;

    public TargetAndMirror() {
        super();
    }

    public TargetAndMirror(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
        setAmIATarget(false);

    }



    public TargetAndMirror(boolean isMovable, boolean isRotatable, boolean AmIATarget) {
        super(isMovable, isRotatable);
        setAmIATarget(AmIATarget);

    }

    @Override
    public Laser isHitResult(Orientation orientationOfTheHitPiece, Laser laser) {

        if (orientationOfTheHitPiece.isSameAs(laser.getOrientation())) {
            laser.setDidICrash(false);
            this.setWasMyTargetHitByLaser(true);


        } else if (orientationOfTheHitPiece.Plus90degrees(laser.getOrientation())) {
            crash(laser);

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

    @Override
    public void crash(Laser laser) {
        laser.setDidICrash(true);
    }


    public void setAmIATarget(boolean amIATarget) {
        AmIATarget = amIATarget;
    }


    public void setWasMyTargetHitByLaser(boolean wasMyTargetHitByLaser) {
        WasMyTargetHitByLaser = wasMyTargetHitByLaser;
    }


    public boolean isAmIATarget() {
        return AmIATarget;
    }

    public boolean isWasMyTargetHitByLaser() {
        return WasMyTargetHitByLaser;
    }
}

