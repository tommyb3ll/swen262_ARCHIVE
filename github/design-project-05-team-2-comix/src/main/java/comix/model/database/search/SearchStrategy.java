package comix.model.database.search;

import java.util.List;

import comix.model.database.Comic;

/**
 * Strategy interface for searching comics in the db.
 * 
 * Defines the contract for the different search algorithms (partial match, exact match)
 * Implementing classes define how comics are filtered based on search query. 
 *  
 *
 */
public interface SearchStrategy {
    /**
     * Search through a list of comics and return those that match the query.
     * 
     * All the searches are case-insensitive
     * 
     * @param comics the list of comics to search through
     * @param query the search term searched by the user
     * @return filtered list of comics matching the search criteria
     */ 
    List<Comic> search(List<Comic> comics, String query);
}