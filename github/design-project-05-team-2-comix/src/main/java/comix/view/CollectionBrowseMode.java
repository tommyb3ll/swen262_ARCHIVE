package comix.view;

public class CollectionBrowseMode implements Mode {
    private PTUI ui;

    public CollectionBrowseMode(PTUI ui) {
        this.ui = ui;
    }

    /**
     * Returns the intro help text to be displayed when entering this mode.
     */
    @Override
    public String helpText() {
        return "##### COLLECTION BROWSE MODE #####";
    }

    /**
     * Handles user input and returns a response to be displayed by the ui.
     */
    @Override
    public String handleInput(String command) {
        String response = "ERROR";
        
        // Number
        if(command.matches("\\d+")) {
           response = "Navigating to item " + command;
           // TODO: if comic, inspect; if level, go to
           if(true) {
                enterInspectMode();
            }
        }
        // Back
        else if(command.equals("b")) {
            // TODO: move up one level
            response = "Navigating to parent item";
        }
        // Search
        else if(command.equals("s")) {
            response = "Entering COLLECTION SEARCH mode";
            enterSearchMode();
        }
        // Database
        else if(command.equals("d")) {
            response = "Entering DATABASE SEARCH mode";
            enterDatabaseSearchMode();
        }


        return response;
    }

    private void enterSearchMode() {
        ui.setCurrentMode(new CollectionSearchMode(ui));
    }

    private void enterDatabaseSearchMode() {
        ui.setCurrentMode(new DatabaseSearchMode(ui));
    }

    private void enterInspectMode() {
        ui.setCurrentMode(new ComicInspectMode(ui, this));
    }

}
