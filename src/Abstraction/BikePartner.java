package Abstraction;

public class BikePartner extends DeliveryPartner implements Payable{

    public BikePartner(String name) {
        super(name);
    }

    @Override
    public String getName() {
        return super.getName();
    }

    @Override
    public boolean pay(double distance) {
        double fee = calculateDistance(distance);
        double walletBalance = 100;   // simulate a real constraint
        if (fee > walletBalance) {
            System.out.println("Payment failed — fee ₹" + fee + " exceeds balance ₹" + walletBalance);
            return false;
        }
        System.out.println("You have to pay: " + fee);
        return true;
    }


    @Override
    public void printReceipt(double amount) {

        if(pay(amount)){
            Payable.super.printReceipt(amount);
        }
        else{
            System.out.println("Pay the bill first gareeb");
        }

    }

    @Override
    public double calculateDistance(double distance) {
        return 5*distance;

    }
}
