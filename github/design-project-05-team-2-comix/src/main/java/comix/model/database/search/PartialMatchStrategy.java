package comix.model.database.search;

import java.util.List;
import java.util.stream.Collectors;

import comix.model.database.Comic;

/**
 * Concrete search strategy for partial matching.
 * 
 * Returns comics if the search query appears anywhere in any field.
 * For example, searching for "Hulk" will return Hulk, She-Hulk, The Incredible Hulk, etc.
 *
 * Searches are case-insensitive per requirements 2.4.
 * 
 *
 */
public class PartialMatchStrategy implements SearchStrategy {
    
    @Override
    public List<Comic> search(List<Comic> comics, String query) {
        if (query == null || query.trim().isEmpty()) {
            return comics; // Empy query returns all comics
        }
        
        String normalizedQuery = query.toLowerCase().trim();
        
        return comics.stream()
                .filter(comic -> matchesPartially(comic, normalizedQuery))
                .collect(Collectors.toList());
    }
    
    /**
     * Check if a comic matches the query partially.
     * Searches across all searchable fields: series, creators, description, etc.
     */
    private boolean matchesPartially(Comic comic, String query) {
        // Use the Comic's getAllSearchableText() method which concatenates all searchable fields in lowercase
        String searchableText = comic.getAllSearchableText();
        return searchableText.contains(query);
    }
}