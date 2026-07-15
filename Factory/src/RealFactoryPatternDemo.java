

interface Button {
    void render();
    void onClick();
}


class WindowsButton implements Button {
    @Override
    public void render() {
        System.out.println("Rendering a Windows style button.");
    }

    @Override
    public void onClick() {
        System.out.println("Windows Button Clicked! OS event triggered.");
    }
}

class MacButton implements Button {
    @Override
    public void render() {
        System.out.println("Rendering a macOS style button.");
    }

    @Override
    public void onClick() {
        System.out.println("macOS Button Clicked! OS event triggered.");
    }
}

// 3. Creator (Abstract Class)
// 
abstract class Dialog {

    
    public abstract Button createButton();

    //রে
    public void renderWindow() {
        // 
        Button okButton = createButton();

        // 
        System.out.println("Dialog: Preparing the window container...");
        okButton.render();
        okButton.onClick();
    }
}



class WindowsDialog extends Dialog {
    @Override
    public Button createButton() {
        return new WindowsButton(); // 
    }
}

class MacDialog extends Dialog {
    @Override
    public Button createButton() {
        return new MacButton(); //
    }
}

// 5. Client Application (Main Class)
public class RealFactoryPatternDemo {
    private static Dialog dialog;

    public static void main(String[] args) {
        System.out.println("=== Real Factory Method Pattern Structure ===\n");

        System.out.println("--- App running on Windows ---");
        dialog = new WindowsDialog();
        dialog.renderWindow();

        System.out.println("\n-----------------------------------\n");

        
        System.out.println("--- App running on macOS ---");
        dialog = new MacDialog();
        dialog.renderWindow();
    }
}
