import Abstraction.BikePartner;
import Abstraction.DeliveryPartner;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        BikePartner zomatoOrder = new BikePartner("Rahul");
        System.out.println( zomatoOrder.getName() + " Your delivery partner is arrived: ");

        zomatoOrder.pay(5);
        zomatoOrder.printReceipt(5);

        List<DeliveryPartner> BikePartners=new ArrayList<>();
//        List<DeliveryPartner> CarRider = new ArrayList<>();

        BikePartners.add(new BikePartner("Raju"));
        BikePartners.add(new BikePartner("Satyam"));
        BikePartners.add(new BikePartner("Zack"));
        BikePartners.add(new BikePartner("Dr"));

        //Comparator
        BikePartners.sort(Comparator.comparingDouble(p-> p.calculateDistance(15)));

        for(DeliveryPartner d :BikePartners){
            System.out.println(d.getName() + "->" + d.calculateDistance(15));
        }
    }
}