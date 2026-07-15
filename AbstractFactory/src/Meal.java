
// ১. প্রোডাক্ট ক্লাস যা ফাইনাল মিল রিপ্রেজেন্ট করে (প্রশ্নের রিকোয়ারমেন্ট অনুযায়ী)
class Meal2 {
    private String starter;
    private String mainDish;
    private String dessert;

    public void setStarter(String starter) { this.starter = starter; }
    public void setMainDish(String mainDish) { this.mainDish = mainDish; }
    public void setDessert(String dessert) { this.dessert = dessert; }

    public void showMeal() {
        System.out.println("Meal Plan Includes:");
        System.out.println("  - Starter: " + starter);
        System.out.println("  - Main Dish: " + mainDish);
        System.out.println("  - Dessert: " + dessert);
    }
}

// ২. Abstract Factory (ইন্টারফেস)
interface MealFactory {
    String createStarter();
    String createMainDish();
    String createDessert();
}

// ৩. Concrete Factory 1: Bengali Meal Factory
class BengaliMealFactory implements MealFactory {
    @Override
    public String createStarter() { return "Vegetable"; }
    @Override
    public String createMainDish() { return "Chicken Curry"; }
    @Override
    public String createDessert() { return "Sweet Curd"; }
}

// ৪. Concrete Factory 2: Chinese Meal Factory
class ChineseMealFactory implements MealFactory {
    @Override
    public String createStarter() { return "Soup"; }
    @Override
    public String createMainDish() { return "Peking Duck"; }
    @Override
    public String createDessert() { return "Pudding"; }
}

// ৫. Director / Restaurant System (যা ফ্যাক্টরি ব্যবহার করে ফাইনাল মিল অ্যাসেম্বল করে)
class MealDirector {
    public Meal2 prepareMeal(MealFactory factory) {
        Meal2 meal = new Meal2();
        // ধাপে ধাপে ফ্যাক্টরি থেকে স্ট্রিং ভ্যালু নিয়ে সেট করা হচ্ছে
        meal.setStarter(factory.createStarter());
        meal.setMainDish(factory.createMainDish());
        meal.setDessert(factory.createDessert());
        return meal;
    }
}

// ৬. Client Application (ফাইলটির নাম হবে RestaurantApp.java)
public class Meal {
    public static void main(String[] args) {
        System.out.println("=== Restaurant Meal Plan System ===\n");

        MealDirector director = new MealDirector();
        MealFactory factory;
        Meal2 finalMeal;

        // ধরো ইউজার "Bengali" সিলেক্ট করলো
        System.out.println("--- User ordered Bengali Meal ---");
        factory = new BengaliMealFactory();
        finalMeal = director.prepareMeal(factory);
        finalMeal.showMeal();

        System.out.println("\n-----------------------------------\n");

        // ধরো ইউজার "Chinese" সিলেক্ট করলো
        System.out.println("--- User ordered Chinese Meal ---");
        factory = new ChineseMealFactory();
        finalMeal = director.prepareMeal(factory);
        finalMeal.showMeal();
    }
}