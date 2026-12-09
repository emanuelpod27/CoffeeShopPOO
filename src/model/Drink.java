package model;

public class Drink extends Product{
    private Size size;
    private boolean extraShot;
    private static final double EXTRA_SHOT_PRICE = 3.0;

    public Drink(int id, String name, double basePrice, Size size, boolean extraShot){
        super(id, name, basePrice);
        this.extraShot = extraShot;
        validateSize(size);
        this.size = size;
    }

    private static void validateSize(Size size){
        if(size == null){
            throw new IllegalArgumentException("Alege o marime.");
        }
    }

    public Drink(int id, String name, double basePrice){
        this(id,name,basePrice,Size.MEDIUM,false);
    }

    @Override
    public double calcPrice() {
        double price = getBasePrice() * size.getMultiplier();
        if(extraShot){
            price += EXTRA_SHOT_PRICE;
        }
        return price;
    }

    @Override
    public String description(){
        return getName() + " (" + size.getLabel() + (extraShot ? ", extra shot" : "") + ")";
    }

    public Size getSize(){return size;}
    public boolean isExtraShot(){return extraShot;}

    public void setSize(Size size){validateSize(size); this.size = size;}
    public void setExtraShot(boolean extraShot){this.extraShot = extraShot;}
}
