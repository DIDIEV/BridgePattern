package Prices;

public class Cheap implements IPrice {
    private double price = 50.0;

    @Override
    public void setPrice(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }
    @Override
    public String toString() {
        return "this books price's is " + price;
    }
    @Override
    public void discountPrice() {
        price = price * 0.8;
        this.setPrice(price);
    }
    
    
}
