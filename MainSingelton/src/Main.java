// The Singleton Logger Class
class Logger {
    // 1. Private static variable to hold the single instance
    private static Logger instance;

    // 2. Private constructor to prevent instantiation from other classes
    private Logger() {
        System.out.println("Logger initialized. (This should only appear ONCE)");
    }

    // 3. Public static method to provide global access to the instance
    public static Logger getInstance() {
        if (instance == null) {
            instance = new Logger(); // Created only on the first call
        }
        return instance;
    }

    // A method to log transactions
    public void log(String message) {
        System.out.println("[LOG]: " + message);
    }
}
public class Main {
    public static void main(String[] args) {

        // --- Client 1: Deposit Module ---
        System.out.println("--- Client 1 accessing the logger ---");
        Logger loggerFromDeposit = Logger.getInstance();
        loggerFromDeposit.log("User deposited $500 into account.");

        System.out.println(); // Formatting spacing

        // --- Client 2: Withdrawal Module ---
        System.out.println("--- Client 2 accessing the logger ---");
        Logger loggerFromWithdrawal = Logger.getInstance();
        loggerFromWithdrawal.log("User withdrew $100 from account.");

        System.out.println(); // Formatting spacing

        // --- Proof: Check if both clients are using the exact same memory instance ---
        System.out.println("--- Verification ---");
        if (loggerFromDeposit == loggerFromWithdrawal) {
            System.out.println("SUCCESS: Both modules are using the EXACT SAME Logger instance.");
        } else {
            System.out.println("FAILURE: Multiple instances exist.");
        }
    }
}