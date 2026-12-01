package testjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestJDBC {

    static final String URL = "jdbc:postgresql://localhost:5432/isimm_lab2";
    static final String USER = "postgres";
    static final String PASSWORD = "poste";

    public static void main(String[] args) {
        Connection con = null;
        Statement st = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            // Q1
            Class.forName("org.postgresql.Driver");
            con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connexion JDBC reussie !");

            // Q2
            System.out.println("\n--- Tous les etudiants ---");
            st = con.createStatement();
            rs = st.executeQuery("SELECT * FROM students");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | "
                        + rs.getString("name") + " | "
                        + rs.getString("section") + " | "
                        + rs.getDouble("grade"));
            }
            rs.close();

            // Q3
            System.out.println("\n--- Etudiants de la section GL ---");
            ps = con.prepareStatement("SELECT * FROM students WHERE section = ?");
            ps.setString(1, "GL");
            rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | "
                        + rs.getString("name") + " | "
                        + rs.getString("section") + " | "
                        + rs.getDouble("grade"));
            }
            rs.close();
            ps.close();

            // Q4a
            System.out.println("\n--- INSERT ---");
            ps = con.prepareStatement(
                    "INSERT INTO students (name, section, grade) VALUES (?, ?, ?)");
            ps.setString(1, "Nour");
            ps.setString(2, "GL");
            ps.setDouble(3, 13.5);
            int n = ps.executeUpdate();
            System.out.println("Lignes inserees : " + n);
            ps.close();

            // Q4b
            System.out.println("\n--- UPDATE ---");
            ps = con.prepareStatement("UPDATE students SET grade = ? WHERE name = ?");
            ps.setDouble(1, 16.0);
            ps.setString(2, "Sarra");
            n = ps.executeUpdate();
            System.out.println("Lignes modifiees : " + n);
            ps.close();

            // Q4c
            System.out.println("\n--- DELETE ---");
            ps = con.prepareStatement("DELETE FROM students WHERE name = ?");
            ps.setString(1, "Nour");
            n = ps.executeUpdate();
            System.out.println("Lignes supprimees : " + n);
            ps.close();

            // Verification
            System.out.println("\n--- Contenu final de la table ---");
            rs = st.executeQuery("SELECT * FROM students ORDER BY id");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | "
                        + rs.getString("name") + " | "
                        + rs.getString("section") + " | "
                        + rs.getDouble("grade"));
            }

        } catch (ClassNotFoundException e) {
            System.out.println("Driver introuvable : " + e.getMessage());
        } catch (SQLException e) {
            // Q5 : gestion des exceptions
            System.out.println("Erreur SQL : " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Q5 :
            try { if (rs != null) rs.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (st != null) st.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (ps != null) ps.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (con != null) con.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
    }
}