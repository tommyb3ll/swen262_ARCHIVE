package comix.controller.command;

import comix.model.personalcollection.CollectionComponent;
import comix.model.personalcollection.Level;
import comix.model.personalcollection.PersonalCollection;
import comix.util.Input;

public class RemoveComicCommand implements Command {

    private PersonalCollection collection;

    public RemoveComicCommand(PersonalCollection collection) {
        this.collection = collection;
    }

    /**
     * Executes the command to remove a comic book from the collection. Prompts the user for the comic name, 
     * searches for it in the collection, and if found, removes it. If the comic is not found, it informs the user.
     */
    @Override
    public void execute() {
        System.out.print("Enter comic name to remove: ");
        String name = Input.SCANNER.nextLine();

        Level root = collection.getRoot();
        CollectionComponent target = null;

        for (CollectionComponent c : root.getChildren()) {
            if (c.getName().equalsIgnoreCase(name)) {
                target = c;
                break;
            }
        }

        if (target != null) {
            root.remove(target);
            System.out.println("Comic removed.");
        } else {
            System.out.println("Comic not found.");
        }
    }
}