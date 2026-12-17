
class User {
    String username;
    int attempts = 0;
    boolean locked = false;

    static int maxAttempts;

    static {
        maxAttempts = 3;
        System.out.println("Security Policy Loaded");
    }

    User(String name) {
        username = name;
    }

    void login(boolean correctPassword) {
        if (locked) {
            System.out.println(username + " Account Locked");
            return;
        }

        if (correctPassword) {
            System.out.println(username + " Login Successful");
            attempts = 0;
        } else {
            attempts++;
            System.out.println(username + " Incorrect Password");

            if (attempts >= maxAttempts) {
                locked = true;
                System.out.println(username + " Account Locked");
            }
        }
    }

    static boolean canLogin(User u) {
        return !u.locked;
    }
}

class SecuritySystem {
    public static void main(String[] args) {
        User u1 = new User("Arun");
        User u2 = new User("Bala");
        User u3 = new User("Kumar");

        u1.login(true);

        u2.login(false);
        u2.login(false);
        u2.login(false);

        u3.login(false);

        System.out.println("Arun Can Login: " + User.canLogin(u1));
        System.out.println("Bala Can Login: " + User.canLogin(u2));
        System.out.println("Kumar Can Login: " + User.canLogin(u3));
    }
}
