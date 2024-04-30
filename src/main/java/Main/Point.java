package Main;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import static Main.Settings.getSettings;


public class Point {

    @JsonProperty
    public double x;
    @JsonProperty
    public double y;

    @JsonCreator
    public Point(@JsonProperty("x") double x, @JsonProperty("y") double y) {
        this.x = x;
        this.y = y;
    }





        public double distance (Point center){
            if (center == null) {
                throw new IllegalArgumentException("Center point cannot be null");
            }

            double deltaX = x - center.x;
            double deltaY = y - center.y;
            return (double) Math.sqrt(deltaX * deltaX + deltaY * deltaY);
        }


        @Override
        public boolean equals (Object obj){
            if (this == obj) {
                return true;
            }

            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }

            Point other = (Point) obj;

            double deltaX = Math.abs(x - other.x);
            double deltaY = Math.abs(y - other.y);

            return deltaX <= getSettings().TOLERENCE && deltaY <= getSettings().TOLERENCE;
        }


        public int hashCode () {
            int result = 7;
            int c1, c2;
            c1 = (int) ((int) (Double.doubleToLongBits(this.x)) ^ ((Double.doubleToLongBits(this.x)) >>> 32));
            c2 = (int) ((int) (Double.doubleToLongBits(this.y)) ^ ((Double.doubleToLongBits(this.y)) >>> 32));
            result = 37 * result * (c1 + c2);
            return result;
        }
    }



