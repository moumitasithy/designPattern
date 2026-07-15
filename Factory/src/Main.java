
interface Transport {
    void deliver();
}
class Truck implements Transport {
    public void deliver() { System.out.println("Delivering cargo by land."); }
}

class Ship implements Transport {
    public void deliver() { System.out.println("Delivering cargo by sea."); }
}
abstract class Logistics {
    
    public abstract Transport createTransport();

    
    public void planDelivery() {
        Transport transport = createTransport();
        transport.deliver();
    }
}

class RoadLogistics extends Logistics {
    @Override
    public Transport createTransport() {
        return new Truck(); 
    }
}

class SeaLogistics extends Logistics {
    @Override
    public Transport createTransport() {
        return new Ship(); 
    }
}











public class Main {
    public static void main(String[] args) {
        // 
        Logistics roadLogistics = new RoadLogistics();
        roadLogistics.planDelivery(); // 

        // 
        Logistics seaLogistics = new SeaLogistics();
        seaLogistics.planDelivery(); 
    }
}





