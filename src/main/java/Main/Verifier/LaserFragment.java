package Main.Verifier;

import Main.Orientation;

import java.util.ArrayList;
import java.util.List;

public class LaserFragment {
    
    public LaserFragment(int drawnAtTimeStep) {
        this.drawnAtTimeStep = drawnAtTimeStep;
        this.trace = new ArrayList<>();
    }

    private final int drawnAtTimeStep;
    
    private final List<Double> trace;
    
    void addLaser(LaserShot shot) {
        trace.add((double) shot.getX());
        trace.add((double) shot.getY());
    }

    public List<Double> getTrace() {
        return trace;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        //builder.append("LaserFragment drawn at time step ");
        builder.append(drawnAtTimeStep);
        //builder.append(" with trace: ");
        for (int i = 0; i < trace.size(); i += 2) {
            builder.append("\n");
            //builder.append("(");
            builder.append(trace.get(i));
            builder.append(", ");
            builder.append(trace.get(i + 1));
            //builder.append(") ");
        }
        return builder.toString();
    }

    public int getDrawnAtTimeStep() {
        return drawnAtTimeStep;
    }
}
