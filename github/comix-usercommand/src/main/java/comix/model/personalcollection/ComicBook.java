package comix.model.personalcollection;

import comix.model.database.Comic;

import java.lang.Math;

public class ComicBook implements CollectionComponent {

    private Comic masterComic; // reference to immutable master db object

    private int grade = 0;          // 0 = ungraded
    private boolean slabbed = false;

    // saw in design doc that these might be needed in case of editing but can be removed
    private String customName = null;
    private String customPublisher = null;
    private Double customBaseValue = null;

    public ComicBook(Comic masterComic) {
        this.masterComic = masterComic;
    }

    public ComicBook(String customName, double customBaseValue){
        this.masterComic = null;
        this.customName = customName;
        this.customBaseValue = customBaseValue;
    }



    public Double getBaseValue(){
        if (customBaseValue != null) return this.customBaseValue;
        if (masterComic != null) return masterComic.getValue();
        return 0.0;
    }

    
    /**
     * Getters and Setters for value, issue count, name, grade, and slabbed status. 
     * The getValue() method calculates the value based on the grading and slabbed status according to the specified rules.
     */

    @Override
    public double getValue() {
        double value = this.getBaseValue();

        if (grade == 1) {
            value = value * 0.10;
        } else if (grade >= 2 && grade <= 10) {
            value = Math.log10(grade) * value;
        }

        if (slabbed && grade > 0) {
            value = value * 2;
        }

        return value;
    }

    @Override
    public int getIssueCount() {
        // get just the numbers from string and outpuut that idk if this function is needed to be like this
        String issue = masterComic.getIssueNumber().replaceAll("\\D+", "");
        return Integer.parseInt(issue);
    }

    @Override
    public String getName() {
        if (customName != null) return this.customName;
        if (masterComic != null) return masterComic.getDisplayTitle();
        return null;
    }


    public void setGrade(int grade) {
        if (grade < 1 || grade > 10) {
            throw new IllegalArgumentException("Grade must be between 1 and 10.");
        }
        this.grade = grade;
    }

    public int getGrade(){
        return this.grade;
    }

    public void setSlabbed(boolean slabbed) {
        if (slabbed && grade == 0) {
            throw new IllegalStateException("Cannot slab an ungraded comic.");
        }
        this.slabbed = slabbed;
    }

    public void setBaseValue(Double baseValue){
        this.customBaseValue = baseValue;
    }

    /**
     * The add and remove methods throw UnsupportedOperationException 
     * because ComicBook is a leaf in the composite structure and cannot have children.
     */
    @Override
    public void add(CollectionComponent component) {
        throw new UnsupportedOperationException("Cannot add to a ComicBook leaf.");
    }

    @Override
    public void remove(CollectionComponent component) {
        throw new UnsupportedOperationException("Cannot remove from a ComicBook leaf.");
    }
}