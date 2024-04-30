package Model.Verifier;

public class Laser {

  private final LaserFragment[] fragments;

  public Laser(LaserFragment[] fragments) {
    this.fragments = fragments;
  }

  public LaserFragment[] getFragments() {
    return fragments;
  }

  @Override
  public String toString() {
    StringBuilder builder = new StringBuilder();
    for (LaserFragment fragment : fragments) {
      builder.append(fragment.toString());
      builder.append("\n");
    }
    return builder.toString();
  }
}
