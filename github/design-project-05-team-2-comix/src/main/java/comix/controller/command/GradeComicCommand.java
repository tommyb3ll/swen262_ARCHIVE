package comix.controller.command;

import comix.model.personalcollection.CollectionComponent;
import comix.model.personalcollection.ComicBook;
import comix.model.personalcollection.PersonalCollection;
import comix.util.Input;

public class GradeComicCommand implements Command {

    private PersonalCollection collection;

    public GradeComicCommand(PersonalCollection collection) {
        this.collection = collection;
    }

    /**
     * Executes the command to grade a comic book. Prompts the user for the comic name and grade, 
     * checks if the comic exists in the collection, and if so, sets its grade. 
     * If the comic is not found, it informs the user.
     */
    @Override
    public void execute() {
        System.out.print("Enter comic name to grade: ");
        String name = Input.SCANNER.nextLine();

        System.out.print("Enter grade (1–10): ");
        int grade = Integer.parseInt(Input.SCANNER.nextLine());

        for (CollectionComponent c : collection.getRoot().getChildren()) {
            if (c instanceof ComicBook && c.getName().equalsIgnoreCase(name)) {
                ((ComicBook) c).setGrade(grade);
                System.out.println("Comic graded.");
                return;
            }
        }

        System.out.println("Comic not found.");
    }
}