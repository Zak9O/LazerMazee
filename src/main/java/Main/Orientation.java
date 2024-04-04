package Main;

public enum Orientation {
    UP(90),
    DOWN(270),
    LEFT(180),
    RIGHT(0);

    private final int degrees;

    Orientation(int degrees) {
        this.degrees = degrees;
    }



    //static because you should always be able to do this one.
    public static Orientation OrientationAdd(Orientation arg0, Orientation arg1) {

        int sum = (arg0.getDegrees() + arg1.getDegrees() ) % 360;

        for (Orientation orientation : Orientation.values()) {
            if (orientation.degrees == sum) {
                return orientation;
            }
        }

        // This should never happen if the degrees always match predefined orientations
        throw new IllegalArgumentException("Invalid orientation sum: " + sum);
    }

    public static Orientation OrientationSub(Orientation arg0, Orientation arg1) {

        int sum = (arg0.getDegrees() - arg1.getDegrees() ) % 360;

        for (Orientation orientation : Orientation.values()) {
            if (orientation.degrees == sum) {
                return orientation;
            }
        }

        // This should never happen if the degrees always match predefined orientations
        throw new IllegalArgumentException("Invalid orientation sum: " + sum);
    }



    public int getDegrees() {
        return degrees;
    }

    public boolean isSameAs(Orientation orientation) {
        return this.getDegrees() == orientation.getDegrees();
    }

    public boolean isOppositeTo(Orientation orientation) {
        return this.getDegrees() == orientation.getDegrees() + LEFT.getDegrees();
    }

    public boolean Minus90degrees(Orientation orientation) {
        return this.getDegrees() == orientation.getDegrees() - UP.getDegrees();
    }
    public boolean Plus90degrees(Orientation orientation) {
        return this.getDegrees() == orientation.getDegrees() + UP.getDegrees();
    }
}
