package comix.view;

public class ComicInspectMode implements Mode{
    private PTUI ui;
    private Mode previousMode;
    private boolean inspectingDatabase = false;


    
    public ComicInspectMode(PTUI ui, Mode previousMode) {
        this.ui = ui;
        this.previousMode = previousMode;
    }
    
    public ComicInspectMode(PTUI ui, Mode previousMode, boolean inspectingDatabase) {
        this.ui = ui;
        this.previousMode = previousMode;
        this.inspectingDatabase = inspectingDatabase;
    }

    /**
     * Returns the intro help text to be displayed when entering this mode.
     */
    @Override
    public String helpText() {
        return "##### INSPECT COMIC MODE #####";
    }
    
    /**
     * Handles user input and returns a response to be displayed by the ui.
     */
    @Override
    public String handleInput(String command) {
        String response = "ERROR";
        
        // Exit
        if(command.equals("x")) {
            response = "Exiting INSPECT mode";
            exitInspectMode();
        }
        else if(inspectingDatabase) {
            if(command.equals("a")){
                // TODO add comic to personal collection
                response = "Add comic to collection";
            }
        }
        else {
            if(command.equals("e")){
                // TODO edit comic's info
                response = "Edit comic info";
            }
        }
        
        return response;
    }

    private void exitInspectMode() {
        ui.setCurrentMode(previousMode);
    }
    
}
