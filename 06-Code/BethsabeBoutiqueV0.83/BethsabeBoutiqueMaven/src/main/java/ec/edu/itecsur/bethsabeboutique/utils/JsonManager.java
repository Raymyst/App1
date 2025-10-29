package ec.edu.itecsur.bethsabeboutique.utils;

import com.google.gson.Gson;
import ec.edu.itecsur.bethsabeboutique.model.Dress;

/**
 *
 * @author Raymy
 */
public class JsonManager {
    public String convertToJson(Dress dress) {
        Gson gson = new Gson();
        
        String FormatedData = gson.toJson(dress);
        return FormatedData;  
    }
    
}
