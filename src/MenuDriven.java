import java.sql.*;
import java.util.Scanner;

        public class MenuDriven {

            public static void main(String[] args) {

                String url = "jdbc:mysql://localhost:3306/college";
                String user = "root";
                String password = "vaishnavi";

                try (
                        Connection con = DriverManager.getConnection(url, user, password);
                        Scanner sc = new Scanner(System.in)
                ) {

                    while (true) {
                        System.out.println("Chose One Option To Perform Operation");
                        System.out.println("1. Insert Record");
                        System.out.println("2. Update Record");
                        System.out.println("3. Delete Record");
                        System.out.println("4. Display Records");

                        int choice = sc.nextInt();

                        switch (choice) {

                            // INSERT Operation
                            case 1:
                                System.out.print("Enter ID: ");
                                int id = sc.nextInt();
                                System.out.print("Enter Name: ");
                                String name = sc.next();
                                System.out.print("Enter Marks: ");
                                int marks = sc.nextInt();

                                PreparedStatement psInsert = con.prepareStatement(
                                        "INSERT INTO student VALUES (?, ?, ?)");
                                psInsert.setInt(1, id);
                                psInsert.setString(2, name);
                                psInsert.setInt(3, marks);

                                psInsert.executeUpdate();
                                System.out.println("Record Inserted Successfully");
                                break;

                            // UPDATE Operation
                            case 2:
                                System.out.println("Enter ID to Update: ");
                                int uid = sc.nextInt();
                                System.out.println("Enter New Marks: ");
                                int newMarks = sc.nextInt();

                                PreparedStatement psUpdate = con.prepareStatement(
                                        "UPDATE student SET marks=? WHERE id=?");
                                psUpdate.setInt(1, newMarks);
                                psUpdate.setInt(2, uid);

                                psUpdate.executeUpdate();
                                System.out.println("Record Updated Successfully");
                                break;

                            // DELETE Operation
                            case 3:
                                System.out.println("Enter ID to Delete: ");
                                int did = sc.nextInt();

                                PreparedStatement psDelete = con.prepareStatement(
                                        "DELETE FROM student WHERE id=?");
                                psDelete.setInt(1, did);

                                psDelete.executeUpdate();
                                System.out.println("Record Deleted Successfully");
                                break;

                            // DISPLAY On Screen
                            case 4:
                                Statement stmt = con.createStatement();
                                ResultSet rs = stmt.executeQuery("SELECT * FROM student");

                                System.out.println("\nID\tName\tMarks");
                                while (rs.next()) {
                                    System.out.println(
                                            rs.getInt(1) + "\t" +
                                                    rs.getString(2) + "\t" +
                                                    rs.getInt(3));
                                }
                                break;
                        }
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
