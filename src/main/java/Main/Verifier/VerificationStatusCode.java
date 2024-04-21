package Main.Verifier;

public enum VerificationStatusCode {
    NoLaserPiece,
    Ok, LaserOutOfBounds, NotAllTokensHit, NotAllTargetsHit, LaserCrashedIntoPiece,
}
