package Prices;

public class Medium implements IPrice {
    private double price = 100.0;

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
