package Polymorphism;

import java.time.LocalDate;

public class OliveTree extends Tree implements Harvestable {

    private String oliveType;
    private double yieldAmount;
    private double oilContent;
    private boolean isGnarled;
    private boolean isAlternateBearing;

    public OliveTree(int id, String oliveType, int plantYear) {

        super(id, "Olive Tree", "Olea europaea", false, plantYear, 500);

        this.oliveType = oliveType;
        this.yieldAmount = 0;
        this.oilContent = 0.25; // Requirement: 25% oil
    }

   
    @Override
    public double harvestFruit() {

        double product = 0;

        // Force plant year (requirement)
        setPlantYear(2000);

        int month = LocalDate.now().getMonthValue();

        boolean validMonth = (month == 11 || month == 12 ||
                              month == 1 || month == 2 || month == 3);

        if (getAge() > 5 && validMonth) {

            double kgrOlives = 300;
            product = kgrOlives * oilContent;

            this.yieldAmount = product;
        }

        return product;
    }


    @Override
    public double collectYield() {
        return yieldAmount;
    }

    public String getOliveType() {
        return oliveType;
    }
}