package model;

public abstract class Product {
    private final int id;
    private String name;
    private double basePrice;
    private boolean available;

    public Product (int id, String name, double basePrice){
        validateName(name);
        validatePrice(basePrice);
        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
        this.available = true;
    }

    private static void validateName(String name){
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("Numele produsului nu poate fi gol.");
        }
    }

    private static void validatePrice(double price){
        if(price <= 0){
            throw new IllegalArgumentException("Pretul trebuie sa fie pozitiv.");
        }
    }

    public abstract double calcPrice();
    public abstract String description();

    public int getId() {return id;}
    public String getName() {return name;}
    public double getBasePrice() {return basePrice;}
    public boolean isAvailable() {return available;}

    public void setName(String name) { validateName(name); this.name = name;}
    public void setBasePrice(double basePrice) {validatePrice(basePrice); this.basePrice = basePrice;}
    public void setAvailable(boolean available) {this.available = available;}

    @Override
    public String toString(){
        return description() + " - " + String.format("%.2f", calcPrice()) + " lei";
    }
}
