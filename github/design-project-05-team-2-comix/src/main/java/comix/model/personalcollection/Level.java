package comix.model.personalcollection;

import java.util.ArrayList;
import java.util.List;

public class Level implements CollectionComponent {

    private String name;
    private List<CollectionComponent> children;

    // default constructer needed for jackson
    public Level(){
        this.children = new ArrayList<CollectionComponent>();
    }

    public Level(String name) {
        this.name = name;
        this.children = new ArrayList<CollectionComponent>();
    }

    /**
     * The getValue() and getIssueCount() methods recursively calculate 
     * the total value and issue count of all children in this Level.
     */
    @Override
    public double getValue() {
        double total = 0.0;
        for (CollectionComponent c : children) {
            total += c.getValue();
        }
        return total;
    }

    @Override
    public int getIssueCount() {
        int total = 0;
        for (CollectionComponent c : children) {
            total += c.getIssueCount();
        }
        return total;
    }

    @Override
    public String getName() {
        return name;
    }

    /**
     * The add and remove methods allow us to manage the children of this Level.
     */
    @Override
    public void add(CollectionComponent component) {
        children.add(component);
    }

    @Override
    public void remove(CollectionComponent component) {
        children.remove(component);
    }

    public List<CollectionComponent> getChildren() {
        return children;
    }

    // setters for jackson

    public void setName(String name){
        this.name = name;
    }

    public void setChildren(List<CollectionComponent> children){
        this.children = children;
    }
}