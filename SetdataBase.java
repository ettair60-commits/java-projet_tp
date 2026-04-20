import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DatabaseSetup {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/";
        String user = "root";
        String password = "";

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement st = conn.createStatement();

            st.executeUpdate("CREATE DATABASE IF NOT EXISTS db_java");
            st.executeUpdate("USE db_java");

            String sql = "CREATE TABLE IF NOT EXISTS employes (" +
                    "id INT PRIMARY KEY, " +
                    "nom VARCHAR(100), " +
                    "email VARCHAR(100), " +
                    "departement VARCHAR(50), " +
                    "date_embauche DATE, " +
                    "type VARCHAR(20), " +
                    "salaire_base DOUBLE, " +
                    "prime_performance DOUBLE, " +
                    "taux_horaire DOUBLE, " +
                    "heures_travaillees DOUBLE)";

            st.executeUpdate(sql);

            st.close();
            conn.close();

            System.out.println("Ok!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}