package Main.Verifier;

import static Main.Verifier.VerificationStatusCode.*;

public class VerificationStatusCodeFactory {

    public static VerificationStatusCode stringToLaserStatusCode(String str_laserStatusCode) {

        VerificationStatusCode laserStatusCode;

        switch (str_laserStatusCode) {
            
            case "NoLaserPiece":
                laserStatusCode = NoLaserPiece;

            case "Ok":
                laserStatusCode = Ok;
                break;

            case "LaserOutOfBounds":
                laserStatusCode = LaserOutOfBounds;
                break;

            case "LaserCrashedIntoPiece":
                laserStatusCode = LaserCrashedIntoPiece;
                break;

            case "NotAllTokensHit":
                laserStatusCode = NotAllTokensHit;
                break;

            case "NotAllTargetsHit":
                laserStatusCode = NotAllTargetsHit;
                break;

            default:
                laserStatusCode = null;
                break;
        }

        return laserStatusCode;
    }
}
