package unap.models;

import java.sql.*;

public class DAO 
{
    private String db, user, pass, driver;

    
    public DAO( String db )
    {
        this.db = db;
        
        this.user   = "rplm";
        this.pass   = "finesi++";
        
        // local db
        this.driver = "jdbc:postgresql://localhost:5432/";
        
        // remote db
        this.driver = "jdbc:postgresql://unap.net.pe:5432/";
    }

    
    public Connection getConnection() 
    {
        try {
            
            Class.forName("org.postgresql.Driver");

            Connection c = DriverManager.getConnection(this.driver + this.db, this.user, this.pass);
            return c;

        } catch (ClassNotFoundException e) {
            System.err.println("ERROR: No se encontró el Driver de PostgreSQL (falta el .jar)");
            return null;
        } catch (SQLException e) {
            System.err.println("ERROR DE SQL: " + e.getMessage());
            return null;
        } catch (Exception e) {
            System.err.println("ERROR GENERAL: " + e.getMessage());
            return null;
        }
    }
    
    public QueryBuilder Select(String table) 
    {
        return new QueryBuilder(this, table);
    }

    public String getTable(String table) 
    {
        StringBuilder sb = new StringBuilder();
        
        try{
            
            Connection con = getConnection();
            //PreparedStatement ps = con.prepareStatement("SELECT * FROM " + table);
            
            String query = "SELECT * FROM " + sanitizeName(table); 
            PreparedStatement ps = con.prepareStatement(query);
            //ps.setString( 1, table );
            ResultSet rs = ps.executeQuery();

            ResultSetMetaData md = rs.getMetaData();
            int cols = md.getColumnCount();

            while (rs.next()) {
                for (int i = 1; i <= cols; i++) {
                    sb.append(md.getColumnName(i)).append(": ").append(rs.getObject(i)).append(" | ");
                }
                sb.append("\n");
            }
            
        } catch (Exception e) {
            return "Error Table: " + e.getMessage();
        }
        
        return sb.toString();
    }
    
    
    
    public String sanitizeName(String table) 
    {
        if (table == null || table.trim().isEmpty()) return null;

        // Limpieza inicial de comillas existentes para evitar duplicados
        String cleanInput = table.trim().replace("\"", "");

        String schema;
        String tableName;

        // Lógica de separación de esquema y tabla
        //
        if (cleanInput.contains(".")) {
            int lastDot = cleanInput.lastIndexOf(".");
            schema = cleanInput.substring(0, lastDot);
            tableName = cleanInput.substring(lastDot + 1);
        } else {
            
            // Si no hay punto, el esquema por defecto es "public"
            //
            schema = "public";
            tableName = cleanInput;
        }


        if (schema.matches("^[a-zA-Z0-9_]+$") && tableName.matches("^[a-zA-Z0-9_]+$")) {
            //
            // Retornamos esquema."Tabla" (el esquema y la tabla case-sensitivity)
            //
            return schema + ".\"" + tableName + "\"";
        }

        return null;
    }
}