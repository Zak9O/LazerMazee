package Main.Verifier;

import java.lang.reflect.Array;

public class Laser {
    
    public Laser(LaserFragment[] fragments) {
        this.fragments = fragments;
    }

    public final LaserFragment[] fragments;

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        for (LaserFragment fragment : fragments) {
            builder.append(fragment.toString());
            builder.append("\n");
        }
        return builder.toString();
    }
}
