package comix.model.personalcollection;

public class PersonalCollection {

    private Level root;

    public PersonalCollection() {
        this.root = new Level("My Collection");
    }

    public Level getRoot() {
        return root;
    }

    // Optional helper for future integration with Commands
    public void addToRoot(CollectionComponent component) {
        root.add(component);
    }
}
