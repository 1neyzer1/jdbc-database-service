package com.goit.jdbc;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.Statement;

public class DatabasePopulateService {
    public static void main(String[] args) {
        Connection conn = Database.getInstance().getConnection();
        try {
            String sqlArr[] = new String(Files.readAllBytes(Paths.get("sql/populate_db.sql"))).split(";");
            for (String sql : sqlArr) {
                if (!sql.trim().isEmpty()) {
                    try (java.sql.PreparedStatement st = conn.prepareStatement(sql.trim())) {
                        st.execute();
                    }
                }
            }
            System.out.println("Database populated successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
