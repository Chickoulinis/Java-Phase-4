package Polymorphism;

public class Tree {

    private int id;
    private int plantYear;

    private double trunkDiameter;
    private double healthStatus;

    public Tree(int id, String species, String scientificName,
                boolean isDeciduous, int plantYear, int maxAge) {

        this.id = id;
        this.plantYear = plantYear;
        this.healthStatus = 1.0;
    }

    /*
     * Age calculation
     */
    public int getAge() {
        return java.time.Year.now().getValue() - plantYear;
    }

    public double harvestWood() {
        double woodAmount = trunkDiameter * 10;
        healthStatus = 0.0;
        return woodAmount;
    }

    public int getId() {
        return id;
    }

    public double getHealthStatus() {
        return healthStatus;
    }

    public int getPlantYear() {
        return plantYear;
    }

    public void setPlantYear(int plantYear) {
        this.plantYear = plantYear;
    }
}