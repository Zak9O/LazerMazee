package Main.Verifier;

public class VerificationStatusCodeFactory {

    public static VerificationStatusCode stringToLaserStatusCode(String str_laserStatusCode) {

        VerificationStatusCode laserStatusCode;

        switch (str_laserStatusCode) {

            case "LevelSolved":
                laserStatusCode = VerificationStatusCode.Ok;
                break;

            case "LaserHitsWall":
                laserStatusCode = VerificationStatusCode.LaserOutOfBounds;
                break;

            case "LaserHitsCrashableSideOfPiece":
                laserStatusCode = VerificationStatusCode.LaserCrashedIntoPiece;
                break;

            case "NotAllTokensWasHit":
                laserStatusCode = VerificationStatusCode.NotAllTokensHit;
                break;

            case "NotAllTargetsWasHit":
                laserStatusCode = VerificationStatusCode.NotAllTargetsHit;
                break;

            default:
                laserStatusCode = null;
                break;
        }

        return laserStatusCode;
    }
}
