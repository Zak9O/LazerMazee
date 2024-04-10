package Main;

public class OrientationFactory {


    public static Orientation stringToOrientation(String str_orientation) {

        Orientation orientation;

        switch (str_orientation) {

            case "up":
                orientation = Orientation.UP;
                break;

            case "down":
                orientation = Orientation.DOWN;
                break;


            case "right":
                orientation = Orientation.RIGHT;
                break;

            case "left":
                orientation = Orientation.LEFT;
                break;

            default:
                orientation = null;
                break;
        }

        return orientation;
    }
}
