package Main.Verifier;

public class VerificationResult {
    
    public VerificationResult(VerificationStatusCode statusCode, Laser laser) {
        this.statusCode = statusCode;
        this.laser = laser;
    }

    public final VerificationStatusCode statusCode;
    
    public final Laser laser;
}
