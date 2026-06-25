package comix.controller.command;

import comix.model.personalcollection.ComicBook;
import comix.model.personalcollection.PersonalCollection;
import comix.util.Input;

public class AddComicCommand implements Command {

    private PersonalCollection collection;

    public AddComicCommand(PersonalCollection collection) {
        this.collection = collection;
    }
//    public AddComicCommand(PersonalCollection collection) {
//        this.collection = collection;
//        this.database = database;
//    }

    @Override
    public void execute() {
        System.out.println("1. Add a comic manually");
        System.out.println("2. Add a comic from database");
        System.out.print("> ");

        String choice = Input.SCANNER.nextLine();

        if (choice.equals("1")){
            addManually();
        }
        else if (choice.equals("2")){
            addFromDatabase();
        }
        else{
            System.out.println("Invalid option");
        }
    }

    private void addManually(){
        System.out.print("Enter a custom comic name (Series & Issue): ");
        String name = Input.SCANNER.nextLine();

        System.out.print("Enter base value: ");
        double value = 0.0;
        try {
            value = Double.parseDouble(Input.SCANNER.nextLine());
        } catch (NumberFormatException e){
            System.out.println("Invalid number format. Defaulting to 0.0");
        }

        ComicBook comic = new ComicBook(name, value);
        collection.getRoot().add(comic);

        System.out.println("Comic manually added to collection.");
    }

    private void addFromDatabase() {
        System.out.print("Enter search term: ");
        String term = Input.SCANNER.nextLine();

        /* * INTEGRATION TO-DO:
         * Need to uncomment and adapt this logic once able to pass
         * database or search strategy into this command
         */

        // List<Comic> results = database.search(term);
        // if (results.isEmpty()) {
        //     System.out.println("No comics found matching that term.");
        //     return;
        // }
        //
        // for (int i = 0; i < results.size(); i++) {
        //     System.out.println((i + 1) + ". " + results.get(i).getDisplayTitle());
        // }
        //
        // System.out.print("Enter the number of the comic to add: ");
        // int index = Integer.parseInt(Input.SCANNER.nextLine()) - 1;
        //
        // if (index >= 0 && index < results.size()) {
        //     Comic selectedDbComic = results.get(index);
        //
        //     // using new Composition constructor
        //     ComicBook newComic = new ComicBook(selectedDbComic);
        //     collection.getRoot().add(newComic);
        //
        //     System.out.println("Database comic added to your collection.");
        // } else {
        //     System.out.println("Invalid selection.");
        // }

        System.out.println("[Notice: Database search logic needs to be connected here]");
    }
}