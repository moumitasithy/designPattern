// ১. Products এর ইন্টারফেসসমূহ (যেমন Button/Checkbox এর মতো)
interface Starter { void eatStarter(); }
interface MainDish { void eatMain(); }
interface Dessert { void eatDessert(); }

// ২. Concrete Products (Bengali Meal এর জন্য)
class Vegetable implements Starter {
    public void eatStarter() { System.out.println("Eating Vegetable starter."); }
}
class ChickenCurry implements MainDish {
    public void eatMain() { System.out.println("Eating Chicken Curry as main dish."); }
}
class SweetCurd implements Dessert {
    public void eatDessert() { System.out.println("Eating Sweet Curd as dessert."); }
}

// Concrete Products (Chinese Meal এর জন্য)
class Soup implements Starter {
    public void eatStarter() { System.out.println("Eating Soup starter."); }
}
class PekingDuck implements MainDish {
    public void eatMain() { System.out.println("Eating Peking Duck as main dish."); }
}
class Pudding implements Dessert {
    public void eatDessert() { System.out.println("Eating Pudding as dessert."); }
}

// ৩. Abstract Factory Interface (ঠিক Themefactory এর মতো)
interface MealFactory {
    Starter createStarter();
    MainDish createMainDish();
    Dessert createDessert();
}

// ৪. Concrete Factories (ঠিক Light/Dark Factory এর মতো)
class BengaliMealFactory implements MealFactory {
    public Starter createStarter() { return new Vegetable(); }
    public MainDish createMainDish() { return new ChickenCurry(); }
    public Dessert createDessert() { return new SweetCurd(); }
}

class ChineseMealFactory implements MealFactory {
    public Starter createStarter() { return new Soup(); }
    public MainDish createMainDish() { return new PekingDuck(); }
    public Dessert createDessert() { return new Pudding(); }
}

// ৫. Application Class (ঠিক তোমার Application ক্লাসের মতো)
class RestaurantOrder {
    private final Starter starter;
    private final MainDish mainDish;
    private final Dessert dessert;

    public RestaurantOrder(MealFactory factory) {
        this.starter = factory.createStarter();
        this.mainDish = factory.createMainDish();
        this.dessert = factory.createDessert();
    }

    public void serveMeal() {
        starter.eatStarter();
        mainDish.eatMain();
        dessert.eatDessert();
    }
}

// ৬. Main Class
public class RestaurantApp {
    public static void main(String[] args) {
        System.out.println("--- Ordering Bengali Meal ---");
        MealFactory bengaliFactory = new BengaliMealFactory();
        RestaurantOrder order1 = new RestaurantOrder(bengaliFactory);
        order1.serveMeal();

        System.out.println("\n--- Ordering Chinese Meal ---");
        MealFactory chineseFactory = new ChineseMealFactory();
        RestaurantOrder order2 = new RestaurantOrder(chineseFactory);
        order2.serveMeal();
    }
}
