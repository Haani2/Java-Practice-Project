package Abstraction;

public class CarRider extends DeliveryPartner implements Payable{
 public CarRider(String name){
     super(name);
 }
    @Override
    public double calculateDistance(double distance) {
        return 10*distance;
    }

    @Override
    public boolean pay(double distance) {
     double paid = calculateDistance(distance);
        System.out.println("paid " + paid);
        return true;
    }


    @Override
    public void printReceipt(double amount) {
        if(pay(amount)) {
            Payable.super.printReceipt(amount);
        }
        else{
            System.out.println(" you have to pay first gareeb ");
        }
    }
}
