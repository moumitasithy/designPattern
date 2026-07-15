


interface Transport2 {
    void deliver();
}


class Truck2 implements Transport {
    @Override
    public void deliver() {
        System.out.println("Delivering cargo by land in a box truck.");
    }
}


class Ship2 implements Transport {
    @Override
    public void deliver() {
        System.out.println("Delivering cargo by sea in a container ship.");
    }
}


class TransportFactory {
    public static Transport getTransport(String mode) {
        if (mode == null) {
            return null;
        }

        
        if (mode.equalsIgnoreCase("Road")) {
            return new Truck();
        } else if (mode.equalsIgnoreCase("Sea")) {
            return new Ship();
        }

        
        throw new IllegalArgumentException("Unknown transport mode: " + mode);
    }
}

// 5. Client Code
public class Factor_If {
    public static void main(String[] args) {
       
        try {
            Transport roadTransport = TransportFactory.getTransport("Road");
            roadTransport.deliver();

            
            Transport seaTransport = TransportFactory.getTransport("Sea");
            seaTransport.deliver();

           
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }
}