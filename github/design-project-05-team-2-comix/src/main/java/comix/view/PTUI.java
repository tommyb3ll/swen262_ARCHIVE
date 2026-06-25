package comix.view;

import comix.model.personalcollection.PersonalCollection;
import comix.util.JsonStorage;

import java.util.Scanner;

/**
 * The object that the user interfaces with directly. The PTUI delegates functionality to lower tiers of the application.
 */
public class PTUI {

    // ASCII art of "COMIX"
    static String introText = " ______     ______     __    __     __     __  __    \n" + //
                        "/\\  ___\\   /\\  __ \\   /\\ \"-./  \\   /\\ \\   /\\_\\_\\_\\   \n" + //
                        "\\ \\ \\____  \\ \\ \\/\\ \\  \\ \\ \\-./\\ \\  \\ \\ \\  \\/_/\\_\\/_  \n" + //
                        " \\ \\_____\\  \\ \\_____\\  \\ \\_\\ \\ \\_\\  \\ \\_\\   /\\_\\/\\_\\ \n" + //
                        "  \\/_____/   \\/_____/   \\/_/  \\/_/   \\/_/   \\/_/\\/_/ \n" + //
                        "\nPress H for help";
    static String promptText = "> ";
    static String helpText = """
            ===== INSTRUCTIONS =====
            In COMIX, there are four separate modes the application can be in. These are explained below, and the available commands in each mode are listed.
            GLOBAL CONTROLS:
                [Keypress]: [Action]
                Q: quit the app
                X: exit the current mode (does nothing when in collection browse mode)
            
            Collection Browse Mode: This mode is the default when you load up the application. It allows you to browse your personal collection of comic books.
                [Keypress]: [Action]
                (Number key): navigates to the item in the collection that corresponds to the number typed.
                B: navigate to the parent item (the one containing the item you're currently looking at)
                S: search the collection (enters Collection Search Mode)
                D: search the database of comics (enters Database Search Mode)
                
            Collection Search Mode: This mode allows you to search your personal collection for comic books.
                [Keypress]: [Action]
                (Number key): navigates to the item in the search results that corresponds to the number typed.
                O: re-sort the search
                S: start an entirely new search
                
            Database Search Mode: This mode allows you to search the master database for comic books.
                [Keypress]: [Action]
                (Number key): navigates to the item in the search results that corresponds to the number typed.
                S: start an entirely new search
            
            Comic Inspect Mode: This mode allows you to view the details of a comic book.
                [Keypress]: [Action]
                A: (only available when viewing comic from database) adds the comic book to your collection
                E: (only available when viewing comic from collection) edits the comic's values
            """;

    private boolean modeUpdated;

    private Mode currentMode;

    /**
     * Sets the current mode of the user interface, altering what actions can be performed.
     * @param newMode
     */
    public void setCurrentMode(Mode newMode) { 
        currentMode = newMode;
        modeUpdated = true; 
    }


    private String parseCommand(String command) {
        String response = "Not a valid command\n";
        
        response = currentMode.handleInput(command);

        return response;
    }

    public static void main(String[] args) {
        
        System.out.println(introText);

        //load personal collection from storage on startup
        PersonalCollection collection = JsonStorage.loadCollection();
        
        PTUI ui = new PTUI();
        ui.setCurrentMode(new CollectionBrowseMode(ui));
        
        Scanner scanner = new Scanner(System.in);
        
        try {
            while(true) {
                if(ui.modeUpdated) {
                    System.out.println(ui.currentMode.helpText());
                    ui.modeUpdated = false;
                }
                
                System.out.print(promptText);
                String command = scanner.nextLine();
                String lowercaseCommand = command.toLowerCase();

                if(lowercaseCommand.equals("q")) {
                    System.out.println("Saving collection...");
                    JsonStorage.saveCollection(collection);
                    break;
                }
                else if (lowercaseCommand.equals("h")) {
                    System.out.println(helpText);
                }
                else {
                    String response = ui.parseCommand(lowercaseCommand);
                    System.out.println(response);
                }
            }
        }
        catch(Exception e) {
            System.out.println(e.toString());
        }

        scanner.close();
        
    }
}
