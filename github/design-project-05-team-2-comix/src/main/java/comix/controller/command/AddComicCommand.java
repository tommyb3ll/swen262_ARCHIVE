package comix.controller.command;

import comix.model.personalcollection.ComicBook;
import comix.model.personalcollection.PersonalCollection;
import comix.util.Input;

public class AddComicCommand implements Command {

    private PersonalCollection collection;

    public AddComicCommand(PersonalCollection collection) {
        this.collection = collection;
    }

    @Override
    public void execute() {
        System.out.print("Enter comic name: ");
        String name = Input.SCANNER.nextLine();

        System.out.print("Enter base value: ");
        double value = Double.parseDouble(Input.SCANNER.nextLine());

        ComicBook comic = new ComicBook(name, value);
        collection.getRoot().add(comic);

        System.out.println("Comic added to collection.");
    }
}