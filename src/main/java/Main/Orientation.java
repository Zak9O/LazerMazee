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
    
    private static Orientation getValueOf(int degrees){
        switch (degrees) {
            case 90:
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

    public static Orientation OrientationAdd(Orientation orientation1, Orientation orientation2) {
        int sum = (orientation1.degrees + orientation2.degrees ) % 360;
        return getValueOf(sum);
    }

    public static Orientation OrientationSub(Orientation arg0, Orientation arg1) {
        int sum = (arg0.degrees - arg1.degrees ) % 360;
        return getValueOf(sum);
    }

    public boolean isOppositeTo(Orientation orientation) {
        return degrees == orientation.degrees + 180;
    }

    public boolean isMaybe(Orientation orientation) {
        return this.degrees == orientation.degrees + 90;
    }
}
