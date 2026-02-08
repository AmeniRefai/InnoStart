package Services;

import Models.Evenement;
import Utils.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EvenementService {

    Connection cnx = DatabaseConnection.getInstance();

    // Ajouter
    public void ajouter(Evenement e) {
        String sql = "INSERT INTO evenement (titre, theme, date_event, heure, lieu, description) VALUES (?,?,?,?,?,?)";
        try {
            PreparedStatement ps = cnx.prepareStatement(sql);
            ps.setString(1, e.getTitre());
            ps.setString(2, e.getTheme());
            ps.setDate(3, Date.valueOf(e.getDate()));
            ps.setTime(4, Time.valueOf(e.getHeure()));
            ps.setString(5, e.getLieu());
            ps.setString(6, e.getDescription());
            ps.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    // Modifier
    public void modifier(Evenement e) {
        String sql = "UPDATE evenement SET titre=?, theme=?, date_event=?, heure=?, lieu=?, description=? WHERE id=?";
        try {
            PreparedStatement ps = cnx.prepareStatement(sql);
            ps.setString(1, e.getTitre());
            ps.setString(2, e.getTheme());
            ps.setDate(3, Date.valueOf(e.getDate()));
            ps.setTime(4, Time.valueOf(e.getHeure()));
            ps.setString(5, e.getLieu());
            ps.setString(6, e.getDescription());
            ps.setInt(7, e.getId());
            ps.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    //  Supprimer

    public void supprimer(int id) {
        String sql = "DELETE FROM evenement WHERE id=?";
        try {
            PreparedStatement ps = cnx.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    // Afficher

    public List<Evenement> afficher() {
        List<Evenement> list = new ArrayList<>();
        String sql = "SELECT * FROM evenement";

        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                Evenement e = new Evenement(
                        rs.getInt("id"),
                        rs.getString("titre"),
                        rs.getString("theme"),
                        rs.getDate("date_event").toLocalDate(),
                        rs.getTime("heure").toLocalTime(),
                        rs.getString("lieu"),
                        rs.getString("description")
                );
                list.add(e);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return list;
    }
}
