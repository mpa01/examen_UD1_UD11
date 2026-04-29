/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Utils;

import Classes.Astronaut;
import Classes.EVA;
import com.mysql.cj.xdevapi.Client;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.NoSuchElementException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class GestorDeDades {
    final String MYSQL_CON = "c:\\temp\\mysql.con";
    GestorBBDD_documentado gestorBBDD = new GestorBBDD_documentado(MYSQL_CON);
    
    Map<Integer, EVA> evas = new HashMap<>();
    Set<Astronaut> astronauts = new HashSet<>();
    
    public void cargaEVA(String path) throws SQLException, IOException{
        cargaEvaBBDD(this.evas);
        cargaEvaCSV(this.evas, path);
        System.out.println(this.evas);
    }
    
    public void cargaEvaCSV(Map<Integer, EVA> evas, String path) throws IOException{
        try (BufferedReader br = Files.newBufferedReader(Paths.get(path))) {
            String linia;
            while ((linia = br.readLine()) != null) {
                if (!(linia.isEmpty() || linia.startsWith("EVA"))) {
                    String[] parts = linia.split(","); 
                    String[] fecha = parts[4].split("/");
                    if (parts.length == 7){
                        EVA eva = evas.get(Integer.parseInt(parts[0].trim()));
                        if (eva == null) {
                            eva = new EVA(Integer.parseInt(parts[0].trim()),
                                        parts[1].trim(),
                                        parts[3].trim(),
                                        LocalDate.parse(parts[4].trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                                        LocalTime.parse(parts[5].trim(), DateTimeFormatter.ofPattern("H:mm")),
                                        parts[6].trim());
                        }
                        añadeEVA(this.evas, eva);
                    }
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error cargando evas CSV: " + e.getMessage());
        }
    }
    
    public void añadeEVA(Map<Integer, EVA> evas, EVA eva){
        evas.put(eva.getId(), eva);
    }
    
    public void cargaEvaBBDD(Map<Integer, EVA> evas)throws SQLException, IOException{
        try ( Connection conn = gestorBBDD.getConnectionFromFile();
              ResultSet resultSet = (ResultSet) gestorBBDD.executaSQL(conn, "SELECT eva_id, country_id, vehicle_id, date, duration, purpose FROM evas") ) { 
            
            EVA eva = null;
            while (resultSet.next()) {
                eva = evas.get(resultSet.getInt("eva_id"));
                if (eva == null) {
                    eva = new EVA (resultSet.getInt("eva_id"),
                                    resultSet.getString("country_id"),
                                    resultSet.getString("vehicle_id"),
                                    resultSet.getDate("date").toLocalDate(),
                                    resultSet.getTime("duration").toLocalTime(),
                                    resultSet.getString("purpose"));
                }
                añadeEVA(evas, eva);
            }
                                                          
        } catch (SQLException e) {
            System.err.println("Error cargando datos de evas BBDD: " + e.getMessage());
        }
    }
    
    public void cargaAstronautas(String path) throws SQLException, IOException{
        cargaAstronautBBDD(this.astronauts);
        cargaAstronautCSV(this.astronauts, path);
        System.out.println(this.astronauts);
    }
    
    public void cargaAstronautCSV(Set<Astronaut> astronauts, String path){
        try (BufferedReader br = Files.newBufferedReader(Paths.get(path))) {
            String linia;
            while ((linia = br.readLine()) != null) {
                // Salta líneas vacías o comentarios (#)
                if (!(linia.isEmpty() || linia.startsWith("EVA"))) {
                    String[] parts = linia.split(" "); 
                    if (parts.length == 1){
                        añadeAstronaut(astronauts, new Astronaut(parts[0].trim()));
                    }

                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error cargando CSV: " + e.getMessage());
        }
    }
    
    public void cargaAstronautBBDD(Set<Astronaut> astronauts)throws SQLException, IOException{
        try ( Connection conn = gestorBBDD.getConnectionFromFile();
              ResultSet resultSet = (ResultSet) gestorBBDD.executaSQL(conn, "SELECT astronaut_id FROM astronauts") ) { 
            
           
            while (resultSet.next()) {
                añadeAstronaut(astronauts, new Astronaut(resultSet.getString("astronaut_id")));
            }
                                                          
        } catch (SQLException e) {
            System.err.println("Error cargando datos de astronautas BBDD: " + e.getMessage());
        }
    }
    public void añadeAstronaut(Set<Astronaut> astronauts, Astronaut astronaut){
        astronauts.add(astronaut);
    }
    
    private Astronaut buscaAstronauta(Astronaut a) throws NoSuchElementException{
        for(Astronaut astronaut : this.astronauts){
            if (a.equals(astronaut)) {
                return astronaut;
            }
        }
        throw new NoSuchElementException("Astronauta no encontrado en la lista.");
    }
    
    
    public String mostraEVAS(Map<Integer, EVA> evas){
        String text="EVAs: \n";
        for (EVA e : evas.values())
            text += "\t" + e.toString() + "\n";
        return text;
    }
    
    public String mostraAstronauts(Set<Astronaut> astronauts){
        String text="Astronauta: \n";
        for(Astronaut a : astronauts){
            text += "\t" + a.toString() + "\n";
        }
        return text;
    }
}
