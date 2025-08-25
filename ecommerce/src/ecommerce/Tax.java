package ecommerce;

public class Tax {
    private final double taxRate;
    public static Tax instance;

    private Tax(){
        this.taxRate = 10.0;
    };

    public static Tax getInstance(){
        if(instance == null){
            return new Tax();
        }

        return instance;
    }

    //get tax rate
    public double getTaxRate(){
        return this.taxRate;
    }

    public double calculateTax(double billing){
        return (billing * taxRate / 100.0);
    }

}
