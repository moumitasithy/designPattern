

// ১. Product (ইন্টারফেস)
interface Transport1 {
    void deliver();
}

// ২. Concrete Products (বাস্তব ইমপ্লিমেন্টেশন)
class Truck1 implements Transport1 {
    @Override
    public void deliver() {
        System.out.println("Delivering cargo by land in a box truck.");
    }
}

class Ship1 implements Transport1 {
    @Override
    public void deliver() {
        System.out.println("Delivering cargo by sea in a container ship.");
    }
}

// ৩. Creator (অ্যাবস্ট্রাক্ট ক্লাস)
abstract class Logistics1 {
    // কোর Factory Method
    public abstract Transport1 createTransport();

    // বিজনেস লজিক যা প্রোডাক্টকে ব্যবহার করে
    public void planDelivery() {
        Transport1 transport = createTransport();
        transport.deliver();

    }
}

// ৪. Concrete Creators (নির্দিষ্ট সাবক্লাস)
class RoadLogistics1 extends Logistics1 {
    @Override
    public Transport1 createTransport() {
        return new Truck1();
    }
}

class SeaLogistics1 extends Logistics1 {
    @Override
    public Transport1 createTransport() {
        return new Ship1();
    }
}

// ৫. Client Code (এই ক্লাসের নাম অনুসারে ফাইলের নাম হবে)
public class MainApp {
    public static void main(String[] args) {
        System.out.println("--- Testing Factory Method Pattern --- \n");

        // রোড লজিস্টিকস দিয়ে ডেলিভারি
        Logistics1 roadLogistics = new RoadLogistics1();
        roadLogistics.planDelivery();

        // সী লজিস্টিকস দিয়ে ডেলিভারি
        Logistics1 seaLogistics = new SeaLogistics1();
        seaLogistics.planDelivery();
    }
}




























