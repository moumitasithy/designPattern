
interface Transport1 {
    void deliver();
}


class Truck1 implements Transport {
    @Override
    public void deliver() {
        System.out.println("Delivering cargo by land in a box truck.");
    }
}

class Ship1 implements Transport {
    @Override
    public void deliver() {
        System.out.println("Delivering cargo by sea in a container ship.");
    }
}


abstract class Logistics1 {
   
    public abstract Transport createTransport();

    
    public void planDelivery() {
        Transport transport = createTransport();
        transport.deliver();
    }
}


class RoadLogistics1 extends Logistics {
    @Override
    public Transport createTransport() {
        return new Truck();
    }
}

class SeaLogistics1 extends Logistics {
    @Override
    public Transport createTransport() {
        return new Ship();
    }
}


public class MainApp {
    public static void main(String[] args) {
        System.out.println("--- Testing Factory Method Pattern --- \n");

        Logistics roadLogistics = new RoadLogistics();
        roadLogistics.planDelivery();

      
        Logistics seaLogistics = new SeaLogistics();
        seaLogistics.planDelivery();
    }
}