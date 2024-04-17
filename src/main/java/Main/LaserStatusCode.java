package Main;

public enum LaserStatusCode {
    LevelIsSolved,
    OK,
    LaserIsStillGoing,
    OutOfBounds,
    NotSpawned,
    LaserCrashed,
    NotAllTokensWasHit,
    NotAllTargetsWasHit,
    TargetHit,
    AllTokensAndTargetWereHit;
    
    public static LaserStatusCode ReturnNonOkay(LaserStatusCode statusCode, LaserStatusCode statusCode1) {
        if (statusCode != LaserStatusCode.OK) return statusCode;
        if (statusCode1 != LaserStatusCode.AllTokensAndTargetWereHit) return statusCode1;
        return LaserStatusCode.LevelIsSolved;
    }
    
}
