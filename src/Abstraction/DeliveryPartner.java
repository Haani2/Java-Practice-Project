package Abstraction;

public abstract class DeliveryPartner{
     String name;

     public DeliveryPartner(String name){
         this.name=name;
     }
     public String getName(){
         return name;
     }
     public abstract double calculateDistance(double distance);

}
