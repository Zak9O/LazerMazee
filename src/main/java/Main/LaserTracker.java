package Main;

public class LaserTracker {
    private boolean isWallHit;
    
    private boolean hasCrashed;
    
    private boolean hasNotSpawned;
    
    private boolean wereAllTargetsHit;
    
    private boolean wereAllTokensHit;

    LaserTracker() {
        hasCrashed = false;
        isWallHit = false;
        hasNotSpawned = false;
    }

    public static LaserTracker addLaserTrackers (LaserTracker lt1, LaserTracker lt2) {

        LaserTracker lasertracker = new LaserTracker();

        lasertracker.isWallHit = lt1.isWallHit & lt2.isWallHit;
        lasertracker.hasCrashed = lt1.hasCrashed & lt2.hasCrashed;
        lasertracker.hasNotSpawned = lt1.hasNotSpawned & lt2.hasNotSpawned;

        return lasertracker;
    }

    public void setHasCrashed(boolean hasCrashed) {
        this.hasCrashed = hasCrashed;
    }

    public void setWallHit(boolean wallHit) {
        isWallHit = wallHit;
    }

    public void setHasNotSpawned(boolean hasNotSpawned) {
        this.hasNotSpawned = hasNotSpawned;
    }

    public void setWereAllTargetsHit(boolean wereAllTargetsHit) {
        this.wereAllTargetsHit = wereAllTargetsHit;
    }

    public void setWereAllTokensHit(boolean wereAllTokensHit) {
        this.wereAllTokensHit = wereAllTokensHit;
    }

    public boolean DidICrash() {
        return hasCrashed;
    }

    public boolean DidIHitwall() {
        return isWallHit;
    }

    public boolean DidINotSpawn() {
        return hasNotSpawned;
    }

    public boolean WereAllTargetsHit() {
        return wereAllTargetsHit;
    }

    public boolean WereAllTokensHit() {
        return wereAllTokensHit;
    }
}
