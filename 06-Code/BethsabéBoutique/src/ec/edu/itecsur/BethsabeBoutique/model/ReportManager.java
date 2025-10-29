package ec.edu.itecsur.BethsabeBoutique.model;

import ec.edu.itecsur.BethsabeBoutique.controller.utils.BetterScanner;
import java.util.ArrayList;
/**
 *
 * @author Raymy
 */
public class ReportManager {
    BetterScanner scanner = new BetterScanner();
    FileManager fileManager = new FileManager();
    
    public void createReport(ArrayList<Dress> dressList){
        String reportName;
        System.out.println("Ingrese el nombre del reporte: ");
        reportName = scanner.getNoSpacedString();
        fileManager.createCsv(dressList, reportName);
    }
}
