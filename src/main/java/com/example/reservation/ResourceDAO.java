package com.example.reservation;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ResourceDAO {

    public static List<Resource> getAllResources() throws SQLException {
        List<Resource> resources = new ArrayList<>();
        String query = "SELECT id, nom, e_mail FROM resource ORDER BY nom";
        
        try (Connection conn = DB.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                Resource res = new Resource(
                    rs.getString("id"),
                    rs.getString("nom"),
                    rs.getString("e_mail")
                );
                resources.add(res);
            }
        }
        return resources;
    }
}
