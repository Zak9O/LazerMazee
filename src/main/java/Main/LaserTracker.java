package Main;

public class LaserTracker {

    private boolean DidIHitwall;
    private boolean DidICrash;
    private boolean DidINotSpawn;

    private boolean WereAllTargetsHit;

    private boolean WereAllTokensHit;

    LaserTracker() {
        DidICrash=false;
        DidIHitwall=false;
        DidINotSpawn=false;
    }


    public static LaserTracker addLaserTrackers (LaserTracker lt1, LaserTracker lt2) {

        LaserTracker lasertracker = new LaserTracker();

        lasertracker.DidIHitwall = lt1.DidIHitwall & lt2.DidIHitwall;
        lasertracker.DidICrash = lt1.DidICrash & lt2.DidICrash;
        lasertracker.DidINotSpawn = lt1.DidINotSpawn & lt2.DidINotSpawn;

        return lasertracker;
    }

    public void setDidICrash(boolean didICrash) {
        DidICrash = didICrash;
    }

    public void setDidIHitwall(boolean didIHitwall) {
        DidIHitwall = didIHitwall;
    }

    public void setDidINotSpawn(boolean didINotSpawn) {
        DidINotSpawn = didINotSpawn;
    }

    public void setWereAllTargetsHit(boolean wereAllTargetsHit) {
        WereAllTargetsHit = wereAllTargetsHit;
    }

    public void setWereAllTokensHit(boolean wereAllTokensHit) {
        WereAllTokensHit = wereAllTokensHit;
    }

    public boolean DidICrash() {
        return DidICrash;
    }

    public boolean DidIHitwall() {
        return DidIHitwall;
    }

    public boolean DidINotSpawn() {
        return DidINotSpawn;
    }

    public boolean WereAllTargetsHit() {
        return WereAllTargetsHit;
    }

    public boolean WereAllTokensHit() {
        return WereAllTokensHit;
    }
}
