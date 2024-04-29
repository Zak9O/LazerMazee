package Main.Orientations;


import static Main.Orientations.OrientationENUM.*;

public class OrientationFactory {

    public static Orientation enumStringToOrientation(String enumOrientation) {

        return switch (enumOrientation) {
            default -> null;
            case "UP" -> new Orientation(UP.degrees);
            case "DOWN" -> new Orientation(DOWN.degrees);
            case "LEFT" -> new Orientation(LEFT.degrees);
            case "RIGHT" -> new Orientation(RIGHT.degrees);
        };
    }

}
