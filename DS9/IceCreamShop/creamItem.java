package IceCreamShop;

public class creamItem {
    private double price;
    private String base;
    private String toppings;
    private String flavor;
    private String scoops;
    public creamItem(String base,  String toppings, String flavor, String scoops, double price){
        this.base = base;
        this.toppings = toppings;
        this.flavor = flavor;
        this.scoops = scoops;
        this.price = price;
    }
    public String getBase(){
        return base;
    }
    public String getToppings(){
        return toppings;
    }
    public String getFlavor(){
        return flavor;
    }
    public String getScoops(){
        return scoops;
    }
    public String toString(){
        String s = base + "," + toppings + "," + flavor + "," + scoops + "," + price;
        return s;
    }
}
