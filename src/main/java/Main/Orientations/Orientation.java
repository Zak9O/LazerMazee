package Main.Orientations;


public class Orientation {

    public double degrees;

    public Orientation(double orientation) {
        this.degrees=(orientation+360) % 360;
    }

    public Orientation addOrientations(Orientation orientation) {
        return  new Orientation(degrees + orientation.degrees);
    }


    public static Orientation Rotate90DegreesAntiClockWise(Orientation orientation) {
        double rotatedDegrees = (orientation.degrees + 90 + 360) % 360;
        return OrientationENUM.degreeToOrientationWithSpecificEnum(rotatedDegrees);
    }

    public static Orientation Rotate90DegreesClockWise(Orientation orientation) {
        //TODO: check if this somehow return -90 - should not be possible now.
        double sum = (orientation.degrees - 90 + 360) % 360;
        return OrientationENUM.degreeToOrientationWithSpecificEnum(sum);
    }
    

    public boolean isOppositeTo(Orientation orientation) {
        return degrees == (orientation.degrees + 180) % 360;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        return ((Orientation) obj).degrees == this.degrees;
    }

    
    
    
}
