package design.database.sort;

import design.model.Comic;
import java.util.List;

/**
 * Strategy interface for sorting the personal comic collection
 * 
 * Defines the contract for how concrete strategies should sort the comic collection
 */
public interface SortStrategy {
    /**
     * Sort the user's personal comic collection
     * 
     * @param comics the list of comics to sort
     * @return the sorted list of comics
     */
    List<Comic> sort(List<Comic> comics);
}
