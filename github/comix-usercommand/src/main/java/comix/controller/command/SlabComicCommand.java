package comix.controller.command;

import comix.model.personalcollection.CollectionComponent;
import comix.model.personalcollection.ComicBook;
import comix.model.personalcollection.PersonalCollection;
import comix.util.Input;

public class SlabComicCommand implements Command {

    private PersonalCollection collection;

    public SlabComicCommand(PersonalCollection collection) {
        this.collection = collection;
    }

    /**
     * Executes the command to slab a comic book. Prompts the user for the comic name, 
     * checks if it exists and is graded, and if so, marks it as slabbed. 
     * If the comic is not found or not graded, it informs the user accordingly.
     */
    @Override
    public void execute() {
        System.out.print("Enter comic name to slab: ");
        String name = Input.SCANNER.nextLine();

        for (CollectionComponent c : collection.getRoot().getChildren()) {
            if (c instanceof ComicBook comic && c.getName().equalsIgnoreCase(name)) {
                if (comic.getGrade() > 0){
                    comic.setSlabbed(true);
                    System.out.println("Comic slabbed successfully");
                }
                else {
                    System.out.println("Error: Comic must be graded before being slabbed");
                }
                return;
            }
        }

        System.out.println("Comic not found or not graded.");
    }
}