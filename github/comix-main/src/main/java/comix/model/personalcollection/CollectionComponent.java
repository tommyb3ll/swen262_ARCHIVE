package comix.model.personalcollection;

/**
 * Interface representing a component in the personal collection. 
 * Both individual comic books and collections of comics will implement this interface.
 */
public interface CollectionComponent {

    double getValue();

    int getIssueCount();

    String getName();

    void add(CollectionComponent component);

    void remove(CollectionComponent component);
}