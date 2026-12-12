
class AppConfig {

    private static AppConfig instance;
    private String value = "";

    private AppConfig() {
        System.out.println("Application configuration initialized");
    }

    public static AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }

        return instance;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String newValue) {
        this.value = newValue;
    }
}

public class Main {
    public static void main(String[] args) {

        AppConfig config1 = AppConfig.getInstance();

        config1.setValue("Java Project");
        System.out.println(config1.getValue());

        AppConfig config2 = AppConfig.getInstance();

        System.out.println(config2.getValue());

        System.out.println(config1 == config2);
    }
}
