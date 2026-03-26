package hospital;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PatientDAO {

    public void addPatient(Patient p) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "insert into patient values(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, p.id);
            ps.setString(2, p.name);
            ps.setInt(3, p.age);
            ps.setString(4, p.disease);

            ps.executeUpdate();

            System.out.println("Patient Added");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void viewPatient() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "select * from patient";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("ID  Name  Age  Disease");

            while (rs.next()) {

                System.out.println(
                        rs.getInt(1) + " "
                                + rs.getString(2) + " "
                                + rs.getInt(3) + " "
                                + rs.getString(4)
                );
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void deletePatient(int id) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "delete from patient where id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Patient Deleted");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}