




interface Processor {
    void printProcessor();
}

interface Display {
    void printDisplay();
}


class IntelProcessor implements Processor {
    public void printProcessor() {
        System.out.println("Processor: High-performance Desktop Intel Core i9");
    }
}

class ArmProcessor implements Processor {
    public void printProcessor() {
        System.out.println("Processor: Energy-efficient ARM-based M-series chip");
    }
}

class IpsDisplay implements Display {
    public void printDisplay() {
        System.out.println("Display: 27-inch IPS Panel Color Accurate Display");
    }
}

class OledDisplay implements Display {
    public void printDisplay() {
        System.out.println("Display: Super Thin Bright OLED Display");
    }
}

// ৩. Abstract Factory Interface
interface ComputerModel {
    Display createDisplay();
    Processor createProcessor();
}

// ৪. Concrete Factories
class WorkPro implements ComputerModel {
    public Display createDisplay() {
        return new IpsDisplay();
    }
    public Processor createProcessor() {
        return new IntelProcessor();
    }
}

class LiteMax implements ComputerModel {
    public Display createDisplay() {
        return new OledDisplay();
    }
    public Processor createProcessor() {
        return new ArmProcessor();
    }
}


class Applications {
    private final Processor p;
    private final Display d;

    // কনস্ট্রাক্টরে অবজেক্টগুলো ভ্যারিয়েবলে অ্যাসাইন করা হলো
    public Applications(ComputerModel factory) {
        this.p = factory.createProcessor();
        this.d = factory.createDisplay();
    }

    // অবজেক্ট ভ্যারিয়েবল (p এবং d) ব্যবহার করে নন-স্ট্যাটিক মেথড কল করা হলো
    public void displaySpecs() {
        p.printProcessor();
        d.printDisplay();
    }
}

// 6. Main Class (ফাইলটির নাম ComputerModels.java রাখবে)
public class ComputerModels {
    public static void main(String[] args) {
        System.out.println("=== Building WorkPro Model ===");
        ComputerModel workProFactory = new WorkPro();
        Applications app1 = new Applications(workProFactory);
        app1.displaySpecs();

        System.out.println("\n-------------------------------\n");

        System.out.println("=== Building LiteMax Model ===");
        ComputerModel liteMaxFactory = new LiteMax();
        Applications app2 = new Applications(liteMaxFactory);
        app2.displaySpecs();
    }
}