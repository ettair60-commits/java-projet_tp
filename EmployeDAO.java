import java.sql.*;
import java.util.HashMap;
import java.util.Map;

public class EmployeDAO {
    private Connection connection;

    public EmployeDAO(Connection connection) {
        this.connection = connection;
    }

    public void save(Employe e) throws SQLException {
        String sql = "INSERT INTO employes VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, e.id);
        ps.setString(2, e.nom);
        ps.setString(3, e.email);
        ps.setString(4, e.departement);
        ps.setDate(5, Date.valueOf(e.dateEmbauche));

        if (e instanceof EmployeFixe f) {
            ps.setString(6, "FIXE");
            ps.setDouble(7, f.getSalaireBase());
            ps.setDouble(8, f.getPrimePerformance());
            ps.setNull(9, Types.DOUBLE);
            ps.setNull(10, Types.DOUBLE);
        } else if (e instanceof EmployeHoraire h) {
            ps.setString(6, "HORAIRE");
            ps.setNull(7, Types.DOUBLE);
            ps.setNull(8, Types.DOUBLE);
            ps.setDouble(9, h.getTauxHoraire());
            ps.setDouble(10, h.getHeuresTravaillees());
        }
        ps.executeUpdate();
        ps.close();
    }

    public Map<String, Double> getMasseSalarialeParDept() throws SQLException {
        Map<String, Double> map = new HashMap<>();
        String sql = "SELECT departement, SUM(salaire_brut) FROM employes GROUP BY departement";
        Statement st = connection.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()) {
            map.put(rs.getString(1), rs.getDouble(2));
        }
        return map;
    }

    public void augmenterSalaireBase(double pourcentage) throws SQLException {
        String sql = "UPDATE employes SET salaire_base = salaire_base * (1 + ?) WHERE type = 'FIXE'";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setDouble(1, pourcentage / 100);
        ps.executeUpdate();
        ps.close();
    }
}