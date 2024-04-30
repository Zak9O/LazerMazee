package Main.Orientations;

public enum OrientationENUM {
  UP(90),
  DOWN(270),
  LEFT(180),
  RIGHT(0);

  public final double degrees;

  OrientationENUM(double degrees) {
    this.degrees = degrees;
  }

  static Orientation degreeToOrientationWithSpecificEnum(double degrees) {

      return switch ((int) Math.round(degrees)) {
          case 90 -> new Orientation(UP.degrees);
          case 270 -> new Orientation(DOWN.degrees);
          case 180 -> new Orientation(LEFT.degrees);
          case 0 -> new Orientation(RIGHT.degrees);
          default -> throw new IllegalArgumentException("Invalid orientation degrees: " + degrees);
      };
  }

  public static OrientationENUM orientationToOrientationENUM(Orientation orientation) {

    return switch ((int) Math.round(orientation.degrees)) {
      case 90 -> UP;
      case 270 -> DOWN;
      case 180 -> LEFT;
      case 0 -> RIGHT;
      default -> null;
    };
  }
}
