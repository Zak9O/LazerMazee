package Main;

public class LaserStatusCodeFactory {


    public static LaserStatusCode stringToLaserStatusCode(String str_laserStatusCode) {

        LaserStatusCode laserStatusCode;

        switch (str_laserStatusCode) {

            case "LevelSolved":
                laserStatusCode = LaserStatusCode.LevelSolved;
                break;

            case "LaserHitsWall":
                laserStatusCode = LaserStatusCode.LaserHitsWall;
                break;


            case "LaserHitsCrashableSideOfPiece":
                laserStatusCode = LaserStatusCode.LaserHitsCrashableSideOfPiece;
                break;

            case "NotAllTokensWasHit":
                laserStatusCode = LaserStatusCode.NotAllTokensWasHit;
                break;

            case "NotAllTargetsWasHit":
                laserStatusCode = LaserStatusCode.NotAllTargetsWasHit;
                break;

            default:
                laserStatusCode = null;
                break;
        }

        return laserStatusCode;
    }
}
