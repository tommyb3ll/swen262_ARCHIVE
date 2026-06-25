package comix.controller.command;

import comix.model.personalcollection.PersonalCollection;
import comix.util.Input;

public class SearchCollectionCommand implements Command {

    private PersonalCollection collection;

    public SearchCollectionCommand(PersonalCollection collection) {
        this.collection = collection;
    }

    @Override
    public void execute() {
        System.out.print("Enter search term: ");
        String term = Input.SCANNER.nextLine();

        System.out.println("Search functionality will integrate with Strategy subsystem.");
    }
}