
class AppConfig {
    static String appName;
    static String version;
    static int maxUsers;

    static {
        appName = "Student Management System";
        version = "2.0";
        maxUsers = 100;

        System.out.println("Application Configuration Loaded");
    }

    static void display() {
        System.out.println("Application: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Users: " + maxUsers);
    }

    static boolean checkVersion(String v) {
        return version.equals(v);
    }
}

class Configuration {
    public static void main(String[] args) {
        AppConfig.display();

        System.out.println("Version Supported: "
                + AppConfig.checkVersion("2.0"));

        System.out.println("Version Supported: "
                + AppConfig.checkVersion("3.0"));
    }
}
