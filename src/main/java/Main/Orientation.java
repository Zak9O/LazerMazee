package Main;

public enum Orientation {
    UP(90),
    DOWN(270),
    LEFT(180),
    RIGHT(0);

    public final int degrees;

    Orientation(int degrees) {
        this.degrees = degrees;
    }

    private static Orientation getValueOf(int degrees) {
        switch (degrees) {
            case 90:
            case -90:
                return UP;
            case 270:
                return DOWN;
            case 180:
                return LEFT;
            case 0:
                return RIGHT;
            default:
                throw new IllegalArgumentException("Invalid orientation degrees: " + degrees);
        }
    }

    public static Orientation Rotate90DegreesAntiClockWise(Orientation orientation) {
        int rotatedDegrees = (orientation.degrees + 90) % 360;
        return getValueOf(rotatedDegrees);
    }

    public static Orientation Rotate90DegreesClockWise(Orientation orientation) {
        //TODO: figure out why the below can result in -90 (happens when orientation is RIGHT)
        int sum = (orientation.degrees - 90) % 360;
        return getValueOf(sum);
    }

    public boolean isOppositeTo(Orientation orientation) {
        return degrees == (orientation.degrees + 180) % 360;
    }

}
