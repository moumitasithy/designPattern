interface Button{
    void render();
}
interface Checkbox{
    void toggle();
}
class lightbutton implements Button{
    public void render(){
        System.out.println("brightening");
    }
}



class darkbutton implements Button{
    public void render(){
        System.out.println("dark");
    }
}

class Lightcheckbox implements Checkbox

{
    public void toggle(){
        System.out.println("brightening");
    }
}


class darkcheckbox implements Checkbox

{
    public void toggle(){
        System.out.println("dark");
    }
}



interface Themefactory{
    Button CreateButton();
    Checkbox CreateCheckbox();
}

class Lightthemefactory implements Themefactory{
    public Button CreateButton(){
        return new lightbutton();
    }
    public Checkbox CreateCheckbox(){
        return new Lightcheckbox();
    }
}

class darkthmefactory implements Themefactory{
    public Button CreateButton(){
        return new darkbutton();
    }
    public Checkbox CreateCheckbox(){
        return new darkcheckbox();
    }
}

class Application{
    private final Button button;
    private final Checkbox checkbox;

    public Application(Themefactory factory){
        button=factory.CreateButton();
        checkbox=factory.CreateCheckbox();
    }
    public void renderUI(){
        button.render();
        checkbox.toggle();
    }

}

public class Main{
    public static void main(String[] args) {
        System.out.println("booting app in darktheme");
        Themefactory darkfactory=new darkthmefactory();
        Application darkapp=new Application(darkfactory);
        darkapp.renderUI();


        System.out.println("--- Switching App to Light Mode ---");
        Themefactory lightFactory = new Lightthemefactory();
        Application lightApp = new Application(lightFactory);
        lightApp.renderUI();

    }

}