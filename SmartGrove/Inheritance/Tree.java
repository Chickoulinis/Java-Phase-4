package Inheritance;

public class Tree {

    private int id;
    private int plantYear;

    // Physical Dimensions
    private double height;
    private double trunkDiameter;
    private double canopyRadius;
    private double rootDepth;

    // Biological Identity
    private String species;
    private String scientificName;
    private boolean isDeciduous;
    private int maxAge;

    // State and Health
    private double healthStatus; // 0.0 (dead) - 1.0 (healthy)
    private boolean isFlowering;
    private double foliageDensity;
    private double waterLevel;

    public Tree(int id, String species, String scientificName,
                boolean isDeciduous, int plantYear, int maxAge) {

        this.id = id;
        this.species = species;
        this.scientificName = scientificName;
        this.isDeciduous = isDeciduous;
        this.plantYear = plantYear;
        this.maxAge = maxAge;

        // Default healthy tree initialization
        this.healthStatus = 1.0;
        this.isFlowering = true;
        this.foliageDensity = 1.0;
        this.waterLevel = 1.0;
    }

    /*
     * Age Calculation according to current year
     */
    public int getAge() {
        return java.time.Year.now().getValue() - plantYear;
    }

    public double harvestWood() {
        double woodAmount = trunkDiameter * 10;
        healthStatus = 0.0;
        return woodAmount;
    }

    // Getters
    public int getId() {
        return id;
    }

    public double getHealthStatus() {
        return healthStatus;
    }
}