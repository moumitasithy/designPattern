






import java.util.Scanner;

interface Button1 {
    void paint();
}

interface Checkbox1 {
    void paint();
}



class WinButton implements Button1 {
    public void paint() {
        System.out.println("Rendering a button in Windows style.");
    }
}

class WinCheckbox implements Checkbox1 {
    public void paint() {
        System.out.println("Rendering a checkbox in Windows style.");
    }
}



class MacButton implements Button1 {
    public void paint() {
        System.out.println("Rendering a button in macOS style.");
    }
}

class MacCheckbox implements Checkbox1 {
    public void paint() {
        System.out.println("Rendering a checkbox in macOS style.");
    }
}

// === 4. Abstract Factory (Interface) ===

interface GUIFactory {
    Button1 createButton();
    Checkbox1 createCheckbox();
}

// === 5. Concrete Factories ===

class WinFactory implements GUIFactory {
    public Button1 createButton() {
        return new WinButton();
    }
    public Checkbox1 createCheckbox() {
        return new WinCheckbox();
    }
}

class MacFactory implements GUIFactory {
    public Button1 createButton() {
        return new MacButton();
    }
    public Checkbox1 createCheckbox() {
        return new MacCheckbox();
    }
}

// === 6. Client Code ===

class Application1 {
    private final GUIFactory factory;
    private Button1 button;
    private Checkbox1 checkbox; // Added checkbox to match the theme initialization

    public Application1(GUIFactory factory) {
        this.factory = factory;
    }

    public void createUI() {
        this.button = factory.createButton();
        this.checkbox = factory.createCheckbox();
    }

    public void paint() {
        button.paint();
        checkbox.paint();
    }
}

// === 7. Main Runner (Application Configurator) ===

public class MacWindow {
    public static void main(String[] args) {

        Scanner scanner=new Scanner(System.in!=null?System.in:null);
       
        String osConfig= scanner.nextLine().trim();

        GUIFactory factory1;

        
        if (osConfig.equalsIgnoreCase("Windows")) {
            factory1 = new WinFactory();
        } else if (osConfig.equalsIgnoreCase("Mac")) {
            factory1 = new MacFactory();
        } else {
            System.out.println("Error! Unknown operating system.");
            return;
        }

        // Pass the chosen factory to the Application
        Application1 app = new Application(factory1);
        app.createUI();
        app.paint();
    }
}













