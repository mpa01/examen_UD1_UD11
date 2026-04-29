
import Classes.EVA;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import Utils.GestorBBDD_documentado;
import Utils.GestorDeDades;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Mark
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        GestorDeDades gestor = new GestorDeDades();
        try{
            System.out.println("EVAS");
            gestor.cargaEVA("C:\\temp\\Extra-vehicular_Activity_EVA_-_US_and_Russia_rows.csv");
            
            System.out.println("Astronautas");
            gestor.cargaAstronautas("C:\\temp\\Extra-vehicular_Activity_EVA_-_US_and_Russia_rows.csv");
        } catch(Exception e){
            System.err.println("Error general en: " + e.getLocalizedMessage());
        }
    }
    
}
