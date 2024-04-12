package Main;

public enum LaserStatusCode {
    LevelSolved,
    OutOfBounds,

    NotSpawned,
    LaserHitsCrashableSideOfPiece,
    NotAllTokensWasHit,
    NotAllTargetsWasHit;
    
    public static LaserStatusCode ReturnNonOkay(LaserStatusCode statusCode, LaserStatusCode statusCode1) {
        if (statusCode != LaserStatusCode.LevelSolved) return statusCode;
        if (statusCode1 != LaserStatusCode.LevelSolved) return statusCode1;
        return LaserStatusCode.LevelSolved;
    }
    
}
