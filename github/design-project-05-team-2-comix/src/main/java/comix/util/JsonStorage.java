package comix.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import comix.model.personalcollection.PersonalCollection;

import java.io.File;
import java.io.IOException;

public class JsonStorage {
    private static final String FILE_PATH = "Data/collection.json";
    private static final ObjectMapper mapper = new ObjectMapper();

    /**
     * placeholder text
     * @param collection
     */
    public static void saveCollection(PersonalCollection collection){
        try {
            File file = new File(FILE_PATH);
            file.getParentFile().mkdirs();
            mapper.writerWithDefaultPrettyPrinter().writeValue(file, collection);
        } catch (IOException e){
            System.err.println("Error saving collection to json: "+ e.getMessage());
        }
    }

    /**
     * Takes a JSON file and converts it into a PersonalCollection object
     * Returns new and empty collection if file doesnt exist
     */
    public static PersonalCollection loadCollection(){
        File file = new File(FILE_PATH);
        if (file.exists()){
            try {
                return mapper.readValue(file, PersonalCollection.class);
            } catch (IOException e){
                System.err.println("Error loading collection from json: "+ e.getMessage());
            }
        }
        return new PersonalCollection();
    }
}
