import java.sql.*;
import java.util.Scanner;

public class UpdateStudent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
             "jdbc:mysql://localhost:3306/college",
            "root",
            "Vishal@123"
            );

            System.out.print("Enter Student ID to update: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Name: ");
            String name = sc.nextLine();

            System.out.print("Enter New Marks: ");
            int marks = sc.nextInt();

            String query = "update student set name=?, marks=? where id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setInt(2, marks);
            ps.setInt(3, id);
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student record updated successfully.");
            } else {
                System.out.println("Student ID not found.");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
