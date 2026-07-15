
class GameConfig {
    // Rule 1: Private static variable to hold the single instance
    private static GameConfig instance;

    // Attributes for game settings
    private String resolution;
    private int audioVolume;
    private String difficultyLevel;

    // Rule 2: Private constructor prevents instantiation from outside
    private GameConfig() {
        // Simulating the expensive disk-loading process mentioned in the prompt
        System.out.println("Loading configuration settings from disk... (Expensive operation done ONCE)");
        this.resolution = "1920x1080";
        this.audioVolume = 80;
        this.difficultyLevel = "Medium";
    }

    // Rule 3: Public static getter method
    public static GameConfig getInstance() {
        if (instance == null) {
            instance = new GameConfig(); // Lazy initialization
        }
        return instance;
    }

    // Getters and setters to allow the game modules to read/modify settings
    public String getResolution() { return resolution; }
    public void setResolution(String resolution) { this.resolution = resolution; }

    public int getAudioVolume() { return audioVolume; }
    public void setAudioVolume(int audioVolume) { this.audioVolume = audioVolume; }

    public String getDifficultyLevel() { return difficultyLevel; }
    public void setDifficultyLevel(String difficultyLevel) { this.difficultyLevel = difficultyLevel; }

    public void displaySettings() {
        System.out.println("Current Settings -> Resolution: " + resolution +
                ", Volume: " + audioVolume + ", Difficulty: " + difficultyLevel);
    }
}









public class Game {
    public static void main(String[] args) {

        System.out.println("--- Booting Game Components ---");

        // 1. Graphics Engine accesses config
        GameConfig graphicsConfig = GameConfig.getInstance();
        graphicsConfig.displaySettings();

        System.out.println();

        // 2. Audio Engine accesses config and modifies a setting
        GameConfig audioConfig = GameConfig.getInstance();
        System.out.println("Audio Engine changing volume setting...");
        audioConfig.setAudioVolume(50); // Audio module changes volume to 50%

        System.out.println();

        // 3. Proof of consistent state across the whole game
        System.out.println("--- Verifying State Consistency ---");
        System.out.print("Graphics Engine sees updated volume: ");
        graphicsConfig.displaySettings(); // Should show volume as 50

        if (graphicsConfig == audioConfig) {
            System.out.println("\nSUCCESS: Both subsystems share the exact same configuration instance in memory.");
        }
    }
}
