package comix.model.database;

import java.util.List;

import comix.model.database.search.PartialMatchStrategy;
import comix.model.database.search.SearchStrategy;

/**
 * Context class for database search operations (uses the Strategy pattern)
 * 
 * This class coordinates searches on the master database by:
 * - Maintaining a reference to the current SearchStrategy
 * - Retrieving comics from MasterDatabase
 * - Delegating the filtering logic to the strategy
 * 
 * The search strategy can be changed at runtime, so users can switch between partial matching and exact matching.
 * 
 *
 */
public class DatabaseSearch {
    private SearchStrategy strategy;
    private final MasterDatabase database;
    
    /**
     * Constructor with default partial match strategy.
     */
    public DatabaseSearch() {
        this.database = MasterDatabase.getInstance();
        this.strategy = new PartialMatchStrategy();  // Default strategy
    }
    
    /**
     * Constructor with specified strategy.
     * @param strategy the initial search strategy to use
     */
    public DatabaseSearch(SearchStrategy strategy) {
        this.database = MasterDatabase.getInstance();
        this.strategy = strategy;
    }
    
    /**
     * Set the search strategy.
     * Allows changing between partial and exact matching at runtime.
     * 
     * @param strategy the new search strategy
     */
    public void setStrategy(SearchStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("Strategy cannot be null");
        }
        this.strategy = strategy;
    }
    
    /**
     * Get the current search strategy.
     */
    public SearchStrategy getStrategy() {
        return strategy;
    }
    
    /**
     * Search the master database using the current strategy.
     * 
     * @param query the search term entered by the user
     * @return list of comics matching the search criteria
     */
    public List<Comic> searchDatabase(String query) {
        // Get all comics from master database
        List<Comic> allComics = database.getAllComics();
        
        // Pass filtering to the current strategy
        return strategy.search(allComics, query);
    }
    
    /**
     * Get the total number of comics in the master database.
     * Useful for displaying database stats.
     */
    public int getTotalComicsInDatabase() {
        return database.getComicCount();
    }
}