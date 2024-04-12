package Main;

public enum LaserStatusCode {
    LevelSolved,
    OutOfBounds,
    NotSpawned,
    LaserHitsCrashableSideOfPiece,
    NotAllTokensWasHit,
    NotAllTargetsWasHit,
    TargetHit,
    AllTokensAndTargetWereHit;
    
    public static LaserStatusCode ReturnNonOkay(LaserStatusCode statusCode, LaserStatusCode statusCode1) {
        if (statusCode != LaserStatusCode.TargetHit) return statusCode;
        if (statusCode1 != LaserStatusCode.AllTokensAndTargetWereHit) return statusCode1;
        return LaserStatusCode.LevelSolved;
    }
    
}
