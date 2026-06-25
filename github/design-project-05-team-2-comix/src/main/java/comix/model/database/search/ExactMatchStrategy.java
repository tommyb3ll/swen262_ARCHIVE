package comix.model.database.search;

import java.util.List;
import java.util.stream.Collectors;

import comix.model.database.Comic;

/**
 * Concrete search strategy for exact matching.
 * 
 * Returns comics where at least one complete field exactly matches the search query.
 * For example, searching for "The Incredible Hulk" will only return comics with that exact series title, not Hulk or She-Hulk.
 * 
 * Searches are case-insensitive per requirements 2.4.
 * 
 * 
 */
public class ExactMatchStrategy implements SearchStrategy {
    
    @Override
    public List<Comic> search(List<Comic> comics, String query) {
        if (query == null || query.trim().isEmpty()) {
            return comics;  // Empty query returns all comics
        } 
        String normalizedQuery = query.toLowerCase().trim();
        
        return comics.stream()
                .filter(comic -> matchesExactly(comic, normalizedQuery))
                .collect(Collectors.toList());
    }

    
    /**
     * Check if any complete field in the comic exactly matches the query.
     * Checks: series title, issue number, description, variant description, 
     * and individual creator names.
     */
    private boolean matchesExactly(Comic comic, String query) {
        // check series title 
        if (comic.getSeriesTitle().toLowerCase().equals(query)) {
            return true;
        }
        
        // Check the issue number
        if (comic.getIssueNumber().toLowerCase().equals(query)) {
            return true;
        }
        
        // Check description
        if (comic.getDescription() != null && 
            comic.getDescription().toLowerCase().equals(query)) {
            return true;
        }
        
        // Check variant description
        if (comic.getVariantDescription() != null && 
            comic.getVariantDescription().toLowerCase().equals(query)) {
            return true;
        }
        
        
        // Check individual creator names
        for (String creator : comic.getCreators()) {
            if (creator.toLowerCase().equals(query)) {
                return true;
            }
        }

        return false;
    }

}