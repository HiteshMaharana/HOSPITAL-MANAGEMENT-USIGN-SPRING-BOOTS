
    import java.sql.*;
import java.util.Scanner;

public class pres {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/googly";
        String user = "root";
        String password = "@Hitesh123";

        String insertSql = "INSERT INTO hi (id, name) VALUES (?, ?)";
        String selectSql = "SELECT * FROM hi";

        try (Connection con = DriverManager.getConnection(url, user, password);
                PreparedStatement insertPs = con.prepareStatement(insertSql);
                PreparedStatement selectPs = con.prepareStatement(selectSql);
                Scanner sc = new Scanner(System.in)) {

            char choice = 'Y';

            while (choice == 'Y') {

                System.out.print("Enter id: ");
                String id = sc.nextLine();

                System.out.print("Enter name: ");
                String name = sc.nextLine();

                insertPs.setString(1, id);
                insertPs.setString(2, name);

                insertPs.executeUpdate();
                System.out.println("Data inserted successfully!");

                System.out.print("DO YOU WANT TO INSERT DATA? (Y/N): ");
                choice = sc.nextLine().toUpperCase().charAt(0);
            }

            System.out.println("\n--- STUDENT TABLE DATA ---");
            ResultSet rs = selectPs.executeQuery();

            while (rs.next()) {
                System.out.println(
                        //rs.getInt("id") + " | " +
                                rs.getString("id") + " | " +
                                rs.getString("name"));
            }

        } catch (Exception e) {
            System.err.println("Error occurred: " + e.getMessage());
            e.printStackTrace(System.err);
        }
    }
}
    

