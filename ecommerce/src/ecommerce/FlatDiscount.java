package ecommerce;

public class FlatDiscount implements Discount{
    private double discountRate;

    public FlatDiscount(double discountRate){
        this.discountRate = discountRate;
    }

    @Override
    public double calculateDiscount(double billing){
        return (billing * discountRate / 100.0);
    }
}
