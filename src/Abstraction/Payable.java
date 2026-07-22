package Abstraction;

public interface Payable {

    public boolean pay(double amount);

    default public void printReceipt(double amount){
        System.out.println("You paid "+amount + " here is your bill");
    }

    private void haha(){
        System.out.println(" hahaha");
    }

}
