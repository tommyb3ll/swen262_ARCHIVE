package comix.model.database;

import java.io.IOException;
import java.util.List;

import comix.model.database.search.ExactMatchStrategy;
import comix.model.database.search.PartialMatchStrategy;

/**
 * demo/test class to show how features work
 *
 */
public class DbTest {
    
    public static void main(String[] args) {
        try {
            MasterDatabase.initialize("Data/comics.csv");
            
            System.out.println("=== COMIX db Test/Demo ===\n");
            
            // Create DatabaseSearch instance
            DatabaseSearch search = new DatabaseSearch();
            System.out.println("Total comics in database: " + search.getTotalComicsInDatabase());
            System.out.println();
            
            // partial match search
            System.out.println("--- PARTIAL MATCH SEARCH for 'Hulk' ---");
            List<Comic> partialResults = search.searchDatabase("Hulk");
            System.out.println("Found " + partialResults.size() + " comics");
            displayResults(partialResults, 5);
            
            // Switch to exact match strategy
            System.out.println("\n--- EXACT MATCH SEARCH for 'Hulk' ---");
            search.setStrategy(new ExactMatchStrategy());
            List<Comic> exactResults = search.searchDatabase("Hulk");
            System.out.println("Found " + exactResults.size() + " comics");
            displayResults(exactResults, 5);
            
            // Try searching with partial match for a creator
            System.out.println("\n--- PARTIAL MATCH SEARCH for 'Stan Lee' ---");
            search.setStrategy(new PartialMatchStrategy());
            List<Comic> creatorResults = search.searchDatabase("Stan Lee");
            System.out.println("Found " + creatorResults.size() + " comics");
            displayResults(creatorResults, 5);
            
            // shows the full detailed comic details for a particular comic
            System.out.println("\n--- DETAILED COMIC INFORMATION ---");
            if (!partialResults.isEmpty()) {
                Comic comic = partialResults.get(0);
                displayComicDetails(comic);

            }
            
        } catch (IOException e) {
            System.err.println("Error loading database: " + e.getMessage());
            e.printStackTrace();
        }
        
    }
    
    /**
     * Display a limited number of search results.
     */
    private static void displayResults(List<Comic> results, int maxToShow) {
        int count = Math.min(results.size(), maxToShow);
        for (int i = 0; i < count; i++) {
            Comic comic = results.get(i);
            StringBuilder output = new StringBuilder();
            output.append((i + 1)).append(". ").append(comic.getDisplayTitle());
            output.append(" (").append(comic.getPublisher()).append(", ");
            output.append(comic.getPublicationDate()).append(")");
            
            // include description if available
            if (comic.getDescription() != null && !comic.getDescription().isEmpty()) {
                output.append("\n   Description: ").append(comic.getDescription());
            }
            
            // add variant if available
            if (comic.getVariantDescription() != null && !comic.getVariantDescription().isEmpty()) {
                output.append("\n   Variant: ").append(comic.getVariantDescription());
            }
            
            // Add creators if available
            if (!comic.getCreators().isEmpty()) {
                output.append("\n   Creators: ").append(String.join(", ", comic.getCreators()));
            }
            
            System.out.println(output.toString());
        }
        
        // useful as an indicator to gauge how many matches weren't visibly included
        if (results.size() > maxToShow) {
            System.out.println("... and " + (results.size() - maxToShow) + " more");
        }

    }
    
    /**
     * displays detailed information about a single comic.
     */
    private static void displayComicDetails(Comic comic) {
        System.out.println("Title: " + comic.getDisplayTitle());
        System.out.println("Publisher: " + comic.getPublisher());
        System.out.println("Series: " + comic.getSeriesTitle());
        System.out.println("Volume: " + comic.getVolumeNumber());
        System.out.println("Issue: " + comic.getIssueNumber());
        System.out.println("Release Date: " + comic.getPublicationDate());
        System.out.println("Format: " + comic.getFormat());
        
        if (comic.getDescription() != null && !comic.getDescription().isEmpty()) {
            System.out.println("Description: " + comic.getDescription());
        }
        
        if (comic.getVariantDescription() != null && !comic.getVariantDescription().isEmpty()){
            System.out.println("Variant: " + comic.getVariantDescription());
        }
        
        if (!comic.getCreators().isEmpty()) {
            System.out.println("Creators: " + String.join(", ", comic.getCreators()));
        }

    }
}