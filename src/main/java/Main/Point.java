package Main;


import static Main.Settings.getSettings;

public class Point {

    public int x;
    public int y;


    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int distance(Point center) {
        if (center == null) {
            throw new IllegalArgumentException("Center point cannot be null");
        }

        int deltaX = x - center.x;
        int deltaY = y - center.y;
        return (int) Math.sqrt(deltaX * deltaX + deltaY * deltaY);
    }


    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Point other = (Point) obj;

        int deltaX = Math.abs(x - other.x);
        int deltaY = Math.abs(y - other.y);

        return deltaX <= getSettings().TOLERENCE && deltaY <=  getSettings().TOLERENCE ;
    }
}


