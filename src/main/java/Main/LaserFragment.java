package Main;

import java.awt.*;
import java.util.List;

public class LaserFragment {

    private final Point position;

    private final LaserFragment parent;

    private final List<LaserFragment> children;

    public LaserFragment(Point position, List<LaserFragment> children) {
        this(position, null, children);
    }

    public LaserFragment(Point position, LaserFragment parent, List<LaserFragment> children) {
        this.position = position;
        this.parent = parent;
        this.children = children;
    }

    public Point getPosition() {
        return position;
    }

    public LaserFragment getParent() {
        return parent;
    }
    
    public void AddChild(LaserFragment child) {
        children.add(child);
    }
    

    public List<LaserFragment> getChildren() {
        return children;
    }
}
