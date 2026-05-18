package Polymorphism;

import java.util.ArrayList;
import Database.OliveTreeDAO;

public class OliveGrove {

    public static void main(String[] args) {
        
        OliveTreeDAO dao = new OliveTreeDAO();

        System.out.println("===== SMART GROVE MANAGEMENT SYSTEM =====");

        // Data Structure to store all trees
        ArrayList<OliveTree> grove = new ArrayList<>();

        grove.add(new OliveTree(1, "Kalamata", 2000));
        grove.add(new OliveTree(2, "Koroneiki", 2025));
        grove.add(new OliveTree(3, "Sparti", 2010));

        for (OliveTree tree : grove) {

            dao.insertOliveTree(tree);

            try {

                // Perform harvest
                tree.harvestFruit();

                // Stored yield
                double yield = tree.collectYield();

                // Threshold check
                if (yield < 50) {
                    throw new LowYieldException(
                        "Low yield for Tree ID: " + tree.getId() +
                        " (Age: " + tree.getAge() + ")"
                    );
                }

                System.out.println(
                        "Tree ID: " + tree.getId() +
                        " | Type: " + tree.getOliveType() +
                        " | Oil Produced: " + yield + " liters"
                );

            } catch (LowYieldException e) {

                // Graceful error handling
                System.out.println("ALERT: " + e.getMessage());
            }
        }
    }
}