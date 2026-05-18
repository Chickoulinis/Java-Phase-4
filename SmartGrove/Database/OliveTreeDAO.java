package Database;

import Polymorphism.OliveTree;

import java.sql.Connection;
import java.sql.Statement;

/*
 * DAO class for OliveTree database operations
 */
public class OliveTreeDAO {

    /*
     * Inserts OliveTree into MySQL table
     */
    public void insertOliveTree(OliveTree tree) {

        try {

            // Create connection
            Connection connection = DBConnection.getConnection();

            // Create SQL statement
            Statement statement = connection.createStatement();

            // SQL INSERT query
            String query =
                    "INSERT INTO olive_grove " +
                    "(id, olive_type, plant_year, oil_content, yield_amount) " +
                    "VALUES (" +
                    tree.getId() + ", '" +
                    tree.getOliveType() + "', " +
                    tree.getPlantYear() + ", " +
                    "0.25, " +
                    tree.collectYield() +
                    ")";

            // Execute query
            statement.executeUpdate(query);

            System.out.println("Olive Tree Saved!");

            // Close connection
            connection.close();

        } catch (Exception e) {

            System.out.println("Insert Failed!");
            e.printStackTrace();
        }
    }
}