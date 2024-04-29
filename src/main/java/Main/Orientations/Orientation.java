package Main.Orientations;


import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import static Main.Settings.getSettings;

public class Orientation {
    @JsonProperty
    public double degrees;
    @JsonCreator
    public Orientation(@JsonProperty("degrees") double orientation) {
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


    @Override
    public int hashCode() {
        int result = 7;
        int c1;
        c1 = (int) ((int) (Double.doubleToLongBits(degrees))^((Double.doubleToLongBits(degrees)) >>> 32));
        result = 37*result*c1;
        return result;
    }

    public boolean isOppositeTo(Orientation orientation) {
        return (Math.abs(degrees-((orientation.degrees + 180) % 360))) < getSettings().TOLERENCE;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        return (Math.abs(((Orientation) obj).degrees - this.degrees)) < getSettings().TOLERENCE;
    }

    
    
    
}
