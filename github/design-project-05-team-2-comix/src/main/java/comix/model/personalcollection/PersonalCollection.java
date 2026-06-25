package comix.model.personalcollection;

public class PersonalCollection {

    private Level root;

    public PersonalCollection() {
        this.root = new Level("My Collection");
    }

    public Level getRoot() {
        return root;
    }

    public void setRoot(Level root){
        this.root = root;
    }

    // Optional helper for future integration with Commands
    public void addToRoot(CollectionComponent component) {
        root.add(component);
    }
}
