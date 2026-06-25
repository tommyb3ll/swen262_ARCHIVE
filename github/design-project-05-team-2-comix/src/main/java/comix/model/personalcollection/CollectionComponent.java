package comix.model.personalcollection;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * Interface representing a component in the personal collection. 
 * Both individual comic books and collections of comics will implement this interface.
 */
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = Level.class, name = "level"),
        @JsonSubTypes.Type(value = ComicBook.class, name = "comic")
})
public interface CollectionComponent {

    double getValue();

    int getIssueCount();

    String getName();

    void add(CollectionComponent component);

    void remove(CollectionComponent component);
}