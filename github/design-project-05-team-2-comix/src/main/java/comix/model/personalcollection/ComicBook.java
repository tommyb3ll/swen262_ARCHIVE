package comix.model.personalcollection;

import java.lang.Math;

public class ComicBook implements CollectionComponent {

    private String name;
    private double baseValue;
    private int grade;          // 0 = ungraded
    private boolean slabbed;

    // default constructor for jackson
    public ComicBook(){
    }

    public ComicBook(String name, double baseValue) {
        this.name = name;
        this.baseValue = baseValue;
        this.grade = 0;
        this.slabbed = false;
    }

    
    /**
     * Getters and Setters for value, issue count, name, grade, and slabbed status. 
     * The getValue() method calculates the value based on the grading and slabbed status according to the specified rules.
     */

    @Override
    public double getValue() {
        double value = baseValue;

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
        return 1;
    }

    @Override
    public String getName() {
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public double getBaseValue() {
        return baseValue;
    }

    public void setBaseValue(double baseValue){
        this.baseValue = baseValue;
    }

    public int getGrade(){
        return grade;
    }

    public void setGrade(int grade) {
        if (grade < 1 || grade > 10) {
            throw new IllegalArgumentException("Grade must be between 1 and 10.");
        }
        this.grade = grade;
    }

    public void setSlabbed(boolean slabbed) {
        if (slabbed && grade == 0) {
            throw new IllegalStateException("Cannot slab an ungraded comic.");
        }
        this.slabbed = slabbed;
    }

    public boolean isSlabbed() {
        return slabbed;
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