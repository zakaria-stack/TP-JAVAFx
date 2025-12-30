package implimentation;

import connection.DBConnection;
import model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GestionEmployeDB {

    public static List<Employe> getAll() {

        List<Employe> list = new ArrayList<>();
        String sql = "SELECT * FROM employe";

        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String nom = rs.getString("nom");
                int age = rs.getInt("age");
                String date = rs.getString("date_entree");
                String type = rs.getString("type_employe");
                double valeur = rs.getDouble("valeur");
                boolean risque = rs.getBoolean("a_risque");

                Employe e;

                switch (type) {
                    case "Vendeur":
                        e = new Vendeur(nom, age, date, valeur);
                        break;

                    case "Producteur":
                        e = new Producteur(nom, age, date, valeur);
                        break;

                    case "Manutentionnaire":
                        e = risque
                                ? new ManutARisque(nom, age, date, valeur)
                                : new Manutentionnaire(nom, age, date, valeur);
                        break;

                    default:
                        continue;
                }
                e.setId(id);
                list.add(e);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return list;
    }
public static void ajouter(Employe e, String type, double valeur, boolean risque) {

    String sql = """
        INSERT INTO employe
        (nom, age, date_entree, type_employe, valeur, a_risque, salaire)
        VALUES (?, ?, ?, ?, ?, ?, ?)
    """;

    try (Connection c = DBConnection.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setString(1, e.getNom());
        ps.setInt(  2, e.getAge());
        ps.setString(3, e.getDateEntree());
        ps.setString(4, type);
        ps.setDouble(5, valeur);
        ps.setBoolean(6, risque);
        ps.setDouble(7, e.calculerSalaire());

        System.out.println("EXECUTING INSERT...");
        ps.executeUpdate();
        System.out.println("INSERT OK");

    } catch (Exception ex) {
        ex.printStackTrace();
    }
}

public static void modifier(Employe e) {

    String sql = """
        UPDATE employe
        SET nom = ?, age = ?, date_entree = ?, salaire = ?
        WHERE id = ?
    """;

    try (Connection c = DBConnection.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setString(1, e.getNom());
        ps.setInt(2, e.getAge());
        ps.setString(3, e.getDateEntree());
        ps.setDouble(4, e.calculerSalaire());
        ps.setInt(5, e.getId());

        ps.executeUpdate();

    } catch (Exception ex) {
        ex.printStackTrace();
    }
}

    public static void supprimer(int id) {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps =
                     c.prepareStatement("DELETE FROM employe WHERE id=?")) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
