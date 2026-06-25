package comix.view;

public class DatabaseSearchMode implements Mode {

    private PTUI ui;

    private String searchTerm = null;
    private SearchField searchField = SearchField.TITLE;
    private SearchType searchType = SearchType.PARTIAL;


    public DatabaseSearchMode(PTUI ui) {
        this.ui = ui;
    }

    /**
     * Returns the intro help text to be displayed when entering this mode.
     */
    @Override
    public String helpText() {
        return "##### DATABASE SEARCH MODE #####\n\nEnter a search in the following format, with the fields in " +
        "parentheses being optional:\n\n\t\"search term\" (search field) (search type)\n\n" +
        "Search Fields: 'title' (default), 'principalchars', 'creator' or 'description'\n" + 
        "Search Types: 'partial (default)' or 'exact'\n";
    }

    /**
     * Handles user input and returns a response to be displayed by the ui.
     */
    @Override
    public String handleInput(String command) {
        String response = "ERROR";

        if(searchTerm == null) {
            parseSearch(command);
            
            doSearch();
            
            response = "DISPLAY SEARCH RESULTS HERE";
            
        }
        
        // Number
        if(command.matches("\\d+")) {
            response = "Navigating to item " + command;
            // TODO: if comic, inspect; if level, go to
            if(true) {
                enterInspectMode();
            }
        }
        // New search
        else if(command.equals("s")) {
            response = "Starting new search...";
            generateNewSearch();
        }
        // Exit
        else if(command.equals("x")) {
            response = "Exiting SEARCH mode";
            exitSearchMode();
        }


        return response;
    }

    private void exitSearchMode() {
        ui.setCurrentMode(new CollectionBrowseMode(ui));
    }
    private void generateNewSearch() {
        ui.setCurrentMode(new DatabaseSearchMode(ui));
    }
    private void enterInspectMode() {
        ui.setCurrentMode(new ComicInspectMode(ui, this, true));
    }


    /**
     * Takes a raw search string and assigns this instance's search variables to align with the user's search.
     * @param rawSearch
     */
    private void parseSearch(String rawSearch) {
        if(rawSearch.equals("")) {
            System.out.println("Cannot initiate a search with no search term");
            generateNewSearch();
        }

        String[] searchElements = rawSearch.toLowerCase().split(" ");

        if(searchElements.length > 3) {
            System.out.println("Cannot construct a database search with more than three parameters");
            generateNewSearch();
        }

        for(int i = 0; i < searchElements.length; i++) {
            if(i == 0)
                searchTerm = searchElements[i];
            else if(i == 1) {
                String s = searchElements[i];
                SearchField f = null;

                switch (s) {
                    case "title":
                        f = SearchField.TITLE;
                        break;
                    case "principalchars":
                        f = SearchField.PRINCIPAL_CHARACTERS;
                        break;
                    case "creator":
                        f = SearchField.CREATOR;
                        break;
                        
                    case "description":
                        f = SearchField.DESCRIPTION;
                        break;
                
                    default:
                        System.out.println("Malformed search field: " + s);
                        generateNewSearch();
                        break;
                }
                
                searchField = f;
            }
            else if(i == 2) {
                String s = searchElements[i];
                SearchType t = null;

                switch (s) {
                    case "exact":
                        t = SearchType.EXACT;
                        break;
                    case "partial":
                        t = SearchType.PARTIAL;
                        break;
                    default:
                        System.out.println("Malformed search type: " + s);
                        generateNewSearch();
                        break;
                }

                searchType = t;
            }

        }
    }

    private void doSearch() {
        // TODO: connect to search subsystem
        System.out.println("\n\n~|~|~| SEARCH EXECUTED |~|~|~\nterm: " + searchTerm + "\nfield: "
        + searchField + "\ntype: " + searchType + "\n");
    }
    
}
