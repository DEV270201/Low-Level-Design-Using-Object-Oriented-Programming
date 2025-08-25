package ecommerce;

public class CheckoutService {
    public double getCheckoutPrice(Cart cart, Discount discountStrategy){

        //iterate over the items in the cart and get the total price
        double totalPrice = 0.0;
        for(CartItem cartItem: cart.cart_items.values()){
            totalPrice += (cartItem.getItemQuantity() * cartItem.getProduct().getProductPrice());
        }

        //apply discount to the whole cart
        double discountPrice = discountStrategy.calculateDiscount(totalPrice);
        totalPrice -= discountPrice;

        //apply tax
        double taxSlab = Tax.getInstance().calculateTax(totalPrice);
        totalPrice += taxSlab;

        //return total calculated price
        return totalPrice;
    }
}
