package comix.model.database;


import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Immutable domain model representing a comic book from the master database.
 * 
 * represents comics from the immutable master database and should not be modified after creation. 
 * Note: For personal collection, could create a separate PersonalComic class that extends or wraps this.
 * 
 *
 */
public class Comic {

    private final String publisher;
    private final String seriesTitle;
    private final int volumeNumber;
    private final String issueNumber;
    private final String publicationDate;
    private final List<String> creators;
    private final String description;
    private final Double value;

    private final String variantDescription;
    private final String format;
    
    /**
     * Builder to create instances
     */
    private Comic(Builder builder) {
        this.publisher = builder.publisher;
        this.seriesTitle = builder.seriesTitle;
        this.volumeNumber = builder.volumeNumber;
        this.issueNumber = builder.issueNumber;
        this.publicationDate = builder.publicationDate;
        //immutable
        this.creators = builder.creators != null ? 
            Collections.unmodifiableList(builder.creators) : Collections.emptyList();
        this.description = builder.description;
        this.value = builder.value;
        this.variantDescription = builder.variantDescription;
        this.format = builder.format;
    }
    
    // Getters
    public String getPublisher() { return publisher; }
    public String getSeriesTitle() { return seriesTitle; }
    public int getVolumeNumber() { return volumeNumber; }
    public String getIssueNumber() { return issueNumber; }
    public String getPublicationDate() { return publicationDate; }
    public List<String> getCreators() { return creators; }
    public String getDescription() { return description; }
    public Double getValue() { return value; }
    public String getVariantDescription() { return variantDescription; }
    public String getFormat() { return format; }
    
    /**
     * Returns a formatted display string  for the comic.
     */
    public String getDisplayTitle() {
        StringBuilder sb = new StringBuilder();
        sb.append(seriesTitle);
        if (volumeNumber > 1) {
            sb.append(" Vol. ").append(volumeNumber);
        }

        sb.append(" #").append(issueNumber);
        return sb.toString();
    }
    
    /**
     * Get all searchable text fields
     * search across series, creators, and description.
     */
    public String getAllSearchableText() {
        StringBuilder sb = new StringBuilder();
        sb.append(seriesTitle.toLowerCase()).append(" ");
        sb.append(issueNumber.toLowerCase()).append(" ");

        if (description != null && !description.isEmpty()) {
            sb.append(description.toLowerCase()).append(" ");
        }
        if (variantDescription != null && !variantDescription.isEmpty()) {
            sb.append(variantDescription.toLowerCase()).append(" ");
        }
        for (String creator : creators) {
            sb.append(creator.toLowerCase()).append(" ");
        }

        return sb.toString();

    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Comic comic = (Comic) o;
        return volumeNumber == comic.volumeNumber &&
               Objects.equals(publisher, comic.publisher) &&
               Objects.equals(seriesTitle, comic.seriesTitle) &&
               Objects.equals(issueNumber, comic.issueNumber) &&
               Objects.equals(publicationDate, comic.publicationDate);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(publisher, seriesTitle, volumeNumber, issueNumber, publicationDate);
    }
    
    @Override
    public String toString() {

        return String.format("Comic{%s, %s, Issue %s (%s)}",
            publisher, seriesTitle, issueNumber, publicationDate);
    }
    
    /**
     * Builder pattern for creating Comic instances.
     * Handle parsing of volume numbers from series titles.
     */
    public static class Builder {

        private String publisher;
        private String seriesTitle;
        private int volumeNumber = 1;  // Defaulted to volume 1
        private String issueNumber;
        private String publicationDate;
        private List<String> creators;
        private String description;
        private Double value;
        private String variantDescription;
        private String format;
        
        public Builder setPublisher(String publisher) {
            this.publisher = publisher;
            return this;
        }
        
        /**
         * Sets the series title and try parsing volume number.
         * For example: "A-Force, Vol. 2" would become: title="A-Force", volume=2
         */
        public Builder setSeriesTitle(String seriesTitle) {
            if (seriesTitle == null || seriesTitle.isEmpty()) {
                this.seriesTitle = "Unknown";
                return this;
            }
            
            //check if volume is embedded in series title
            // A.I. usage documentation: Asked for the best way to go about something like this, and this is very efficient. 
            String volumePattern = ",\\s*Vol\\.\\s*(\\d+)";
            java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(volumePattern, 
                java.util.regex.Pattern.CASE_INSENSITIVE);
            java.util.regex.Matcher matcher = pattern.matcher(seriesTitle);
            
            if (matcher.find()) {
                // Extract volume number
                this.volumeNumber = Integer.parseInt(matcher.group(1));
                // Remove volume from title
                this.seriesTitle = seriesTitle.replaceAll(volumePattern, "").trim();
            } else{
                this.seriesTitle = seriesTitle.trim();

            }
            
            return this;
        }
        
        public Builder setVolumeNumber(int volumeNumber) {
            this.volumeNumber = volumeNumber;
            return this;
        }
        
        public Builder setIssueNumber(String issueNumber) {
            this.issueNumber = issueNumber != null ? issueNumber : "0";
            return this;
        }
        
        public Builder setPublicationDate(String publicationDate) {
            this.publicationDate = publicationDate;
            return this;
        }
        
        public Builder setCreators(List<String> creators) {
            this.creators = creators;
            return this;
        }
        
        
        public Builder setDescription(String description) {
            this.description = description;
            return this;
        }
        
        public Builder setValue(Double value) {
            this.value = value;
            return this;
        }
        
        public Builder setVariantDescription(String variantDescription) {
            this.variantDescription = variantDescription;
            return this;
        }
        
        public Builder setFormat(String format) {
            this.format = format;
            return this;
        }
        
        /**
         * Validates required fields and builds the conmic
         * @throws IllegalStateException if required fields are missing
         */
        public Comic build() {
            if (publisher == null || publisher.isEmpty()) {
                throw new IllegalStateException("Publisher is required");
            }
            if (seriesTitle == null || seriesTitle.isEmpty()) {
                throw new IllegalStateException("Series title is required");
            }
            if (issueNumber == null || issueNumber.isEmpty()) {
                throw new IllegalStateException("Issue number is required");
            }
            return new Comic(this);

        }

    }
}