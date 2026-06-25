package comix.model.database;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

/**
 * class that manages the immutable master database of comics.
 * 
 * Class responsibilities:
 *  Loading the comics.csv file on initialization
 *  giving read-only access to all comics
 *  Ensuring the database remains immutable
 * 
 */
public class MasterDatabase {
    private static MasterDatabase instance;
    private final List<Comic> comics;
    
    /**
     * load the comics from CSV.
     * @param csvFilePath path to the comics.csv file
     * @throws IOException if the file cannot be read
     */
    private MasterDatabase(String csvFilePath) throws IOException {
        this.comics = loadComicsFromCSV(csvFilePath);
        System.out.println("Master database loaded: " + comics.size() + " comics");
    }


    
    /**
     * initialize with the CSV file path.
     * Note: hgas be called before getInstance().
     * 
     * @param csvFilePath path to comics.csv
     * @throws IOException if file cannot be read
     * @throws IllegalStateException if already initialized
     */
    public static synchronized void initialize(String csvFilePath) throws IOException {
        if (instance != null) {
            throw new IllegalStateException("MasterDatabase already initialized"); 
        }

        instance = new MasterDatabase(csvFilePath);
    }
    
    /**
     * Get the single instance.
     * @return the MasterDatabase instance
     * @throws IllegalStateException if not initialized
     */
    public static MasterDatabase getInstance() {
        if (instance == null) {
            throw new IllegalStateException("MasterDatabase not initialized. Call initialize() first. ");
        }

        return instance;
    }
    

    /**
     * Get all comics in the master database.
     * Return an unmodifiable list for immutability.
     * 
     * @return unmodifiable list of all comics
     */
    public List<Comic> getAllComics() {
        return Collections.unmodifiableList(comics);
    }
    
    /**
     * Getter for total number of comics in the database
     */
    public int getComicCount() {
        return comics.size();
    }
    
    /**
     * Get a comic by index 
     */
    public Comic getComic(int index) {
        if (index < 0 || index >= comics.size()) {
            throw new IndexOutOfBoundsException("Invalid comic index: " + index); 
        }

        return comics.get(index);
    }
    
    /**
     * Load the comics from the CSV file
     * Functionality: parsing, validation, and skipping invalid rows.
     */
    private List<Comic> loadComicsFromCSV(String csvFilePath) throws IOException { 
        List<Comic> loadedComics = new ArrayList<>();
        //deprecated method. however, still works for the purposes of this project 
        try (Reader reader = new FileReader(csvFilePath);
             CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT
                     .withFirstRecordAsHeader()
                     .withIgnoreHeaderCase()
                     .withTrim())) {
            
            int rowNumber = 0;
            int skippedRows = 0;
            
            for (CSVRecord record : csvParser) {
                rowNumber++;
                try {
                    // skip rows where theres empty necessary information
                    String series = record.get("Series");
                    String issue = record.get("Issue");
                    String publisher = record.get("Publisher");
                    
                    if (isEmptyOrNull(series) || isEmptyOrNull(issue) || isEmptyOrNull(publisher)) { 
                        skippedRows++; //I keep track of the amount of skipped rows, and simply continue, skipping the row. 
                        continue;
                    }
                    
                    Comic comic = parseComicFromRecord(record);
                    loadedComics.add(comic);
                    
                }catch (Exception e) {
                    System.err.println("Warning: Failed to parse row " + rowNumber + ": " + e.getMessage());
                    skippedRows++;
                }

            }
            
            System.out.println("Loaded " + loadedComics.size() + " comics, skipped " + skippedRows + " invalid rows");
        }
        
        return loadedComics;
    }
    
    /**
     * Parse just a single Comic from a CSV record.
     */ 
    private Comic parseComicFromRecord(CSVRecord record) {
        // Parse creators 
        String creatorsStr = record.get("Creators");
        List<String> creators = parseCreators(creatorsStr);
        
        // Use "Full Title" as description if itsavailable
        String fullTitle = record.get("Full Title"); 
        String description = isEmptyOrNull(fullTitle) ? null : fullTitle;
        
        return new Comic.Builder()
                .setPublisher(record.get("Publisher"))
                .setSeriesTitle(record.get("Series"))  // Builder will parse volume
                .setIssueNumber(record.get("Issue"))
                .setPublicationDate(record.get("Release Date"))
                .setCreators(creators)
                .setDescription(description)
                .setVariantDescription(record.get("Variant Description"))
                .setFormat(record.get("Format"))
                .build();

    } 
    
    /**
     * Parse the creators from pipe-separated string.
     * For Example: "JK Rowling | Rick Riordan | Mary Shelley"
     */
    private List<String> parseCreators(String creatorsStr) { 
        if (isEmptyOrNull(creatorsStr)) {
            return Collections.emptyList();
        }
        
        // A.I usage documented: I asked for the most efficient way to parse the creators and was giving something along the lines of this:
        return Arrays.stream(creatorsStr.split("\\|"))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());
    } 
    
    /**
     * Check if a string is null or empty
     */
    private boolean isEmptyOrNull(String str) { 
        return str == null || str.trim().isEmpty();
    }
    
    /**
     * Reset the instance 
     * note: could be useful for testing purposes
     */
    public static synchronized void reset() {
        instance = null;
    } 
} 