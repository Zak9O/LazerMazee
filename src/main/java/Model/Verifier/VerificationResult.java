package Model.Verifier;

public class VerificationResult {

  public final VerificationStatusCode statusCode;
  public final Laser laser;

  public VerificationResult(VerificationStatusCode statusCode, Laser laser) {
    this.statusCode = statusCode;
    this.laser = laser;
  }
}
