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
