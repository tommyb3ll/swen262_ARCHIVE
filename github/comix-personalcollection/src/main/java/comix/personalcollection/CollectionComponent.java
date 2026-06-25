package comix.personalcollection;

public interface CollectionComponent {

    double getValue();

    int getIssueCount();

    String getName();

    void add(CollectionComponent component);

    void remove(CollectionComponent component);
}