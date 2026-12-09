package model;

public enum Size {
    SMALL(0.8, "mica"),
    MEDIUM(1.0, "medie"),
    LARGE(1.3, "mare");

    private final double multiplier;
    private final String label;

    Size(double multiplier, String label){
        this.multiplier = multiplier;
        this.label = label;
    }

    public double getMultiplier(){return multiplier;}
    public String getLabel(){return label;}
}
