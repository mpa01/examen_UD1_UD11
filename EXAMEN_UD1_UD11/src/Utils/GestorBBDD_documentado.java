/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 *
 * @author Mark
 */
public class GestorBBDD_documentado {
    // Variable final que almacenará la ruta del archivo de configuración de MySQL
    private final String MYSQL_CON;

    // Constructor que inicializa la ruta del archivo de configuración
    public GestorBBDD_documentado(String MYSQL_CON) {
        this.MYSQL_CON = MYSQL_CON;
    }
    
    /**
     * Lee un archivo de texto para obtener las credenciales y devuelve una conexión activa.
     */
    public Connection getConnectionFromFile() throws SQLException, IOException {
        // Mapa para almacenar temporalmente los pares clave-valor (ej: USER=root)
        Map<String, String> valorsConnexio = new HashMap<>();

        // Bloque try-with-resources para asegurar que el BufferedReader se cierre automáticamente
        try (BufferedReader reader = new BufferedReader(new FileReader(this.MYSQL_CON))) {
            String linia;
            // Lee el archivo línea por línea hasta el final
            while ((linia = reader.readLine()) != null) {
                try {
                    // Ignora las líneas que comienzan con '#' (comentarios)
                    if (!linia.substring(0, 1).equals("#")) {
                        // Divide la línea en dos partes usando el signo '=' como separador
                        String[] parts = linia.split("=");
                        String clau = parts[0].trim(); // La clave (SERVER, USER, etc.)
                        // El valor: si no hay nada después del '=', pone un String vacío (útil para PASSWD vacío)
                        String valor = (parts[1] == null ? "" : parts[1].trim());
                    
                        // Filtra y guarda solo las claves que nos interesan para la conexión
                        switch (clau) {
                            case "SERVER", "DBASE", "USER", "PASSWD" -> valorsConnexio.put(clau, valor);
                            default -> System.err.println("Clau no vàlida en arxiu de connexió: " + clau);
                        }
                    }
                } catch (IndexOutOfBoundsException e) {
                    // Si la línea está vacía o tiene un formato incorrecto, se ignora silenciosamente
                }
            }
            // Verifica que el mapa contenga todos los parámetros obligatorios antes de continuar
            if (!valorsConnexio.keySet().containsAll(Set.of("SERVER", "DBASE", "USER", "PASSWD")))
                throw new SQLException("L'arxiu no contempla totes les dades de connexió");
        } catch (IOException e) {
            // Error al abrir o leer el archivo físico
            System.err.println("Error llegint l'arxiu: " + e.getMessage());
            throw e;  // Lanza el error hacia arriba para que el llamante lo gestione
        }

        // Intenta establecer la conexión usando la URL (SERVER + DBASE), el usuario y la contraseña extraídos
        return DriverManager.getConnection( valorsConnexio.get("SERVER") + valorsConnexio.get("DBASE"), 
                                            valorsConnexio.get("USER"), 
                                            valorsConnexio.get("PASSWD"));
    }
  
    /**
     * Método genérico para ejecutar sentencias SQL (SELECT, INSERT, UPDATE, DELETE).
     */
    public Object executaSQL(Connection conn, String sql, Object... arguments) throws SQLException {
        try {
            // Prepara la sentencia para evitar ataques de Inyección SQL
            PreparedStatement statement = conn.prepareStatement(sql);
            // Llama al método privado para inyectar los parámetros (?) en la sentencia
            assignaArguments(statement, arguments);
            
            // Si el comando empieza por SELECT, devuelve un ResultSet (datos)
            if (sql.contains("SELECT"))
                return statement.executeQuery();
            else // Para INSERT, DELETE, UPDATE devuelve un Integer (filas afectadas)
                return statement.executeUpdate();
        } catch (SQLException e) {
            throw e;  // Propaga cualquier error de sintaxis o de conexión SQL
        }
    }
    
    /**
     * Mapea dinámicamente cada objeto de Java al tipo correspondiente en SQL.
     */
    private void assignaArguments(PreparedStatement stmt, Object... arguments) throws SQLException {
        for (int i = 0; i < arguments.length; i++) {
            Object a = arguments[i];
            // El índice en PreparedStatement empieza en 1 (i + 1)

            if (a == null) {
                stmt.setObject(i + 1, null); // Manejo de nulos
            } else if (a instanceof Integer) {
                stmt.setInt(i + 1, (Integer) a);
            } else if (a instanceof Long) {
                stmt.setLong(i + 1, (Long) a);
            } else if (a instanceof Double) {
                stmt.setDouble(i + 1, (Double) a);
            } else if (a instanceof Float) {
                stmt.setFloat(i + 1, (Float) a);
            } else if (a instanceof Boolean) {
                stmt.setBoolean(i + 1, (Boolean) a);
            } else if (a instanceof LocalDate) {
                // Convierte LocalDate de Java 8 a Date de SQL
                stmt.setDate(i + 1, Date.valueOf((LocalDate) a));
            } else if (a instanceof java.sql.Date) {
                stmt.setDate(i + 1, (java.sql.Date) a);
            } else if (a instanceof Timestamp) {
                stmt.setTimestamp(i + 1, (Timestamp) a);
            } else {
                // Para cualquier otro tipo (como String), usa el mapeo genérico
                stmt.setObject(i + 1, a);
            }
        }
    }
}