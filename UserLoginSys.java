abstract class User {
    private String username;
    private String password;

    public User(String username, String password) {
        if (username == null || password == null) {
            throw new IllegalArgumentException("Username/Password cannot be null!");
        }
        this.username = username;
        this.password = password;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }

    public abstract void login(String inputUser, String inputPass);
}

class Admin extends User {
    public Admin(String username, String password) { super(username, password); }
    @Override
    public void login(String inputUser, String inputPass) {
        if (getUsername().equals(inputUser) && getPassword().equals(inputPass)) {
            System.out.println("Admin login successful!");
        } else {
            throw new SecurityException("Invalid Admin credentials!");
        }
    }
}

class Editor extends User {
    public Editor(String username, String password) { super(username, password); }
    @Override
    public void login(String inputUser, String inputPass) {
        if (getUsername().equals(inputUser) && getPassword().equals(inputPass)) {
            System.out.println("Editor login successful!");
        } else {
            throw new SecurityException("Invalid Editor credentials!");
        }
    }
}

class Viewer extends User {
    public Viewer(String username, String password) { super(username, password); }
    @Override
    public void login(String inputUser, String inputPass) {
        if (getUsername().equals(inputUser) && getPassword().equals(inputPass)) {
            System.out.println("Viewer login successful!");
        } else {
            throw new SecurityException("Invalid Viewer credentials!");
        }
    }
}

public class UserLoginSys {
    public static void main(String[] args) {
        try {
            User admin = new Admin("adminUser", "admin123");
            User editor = new Editor("editUser", "edit123");
            User viewer = new Viewer("viewUser", "view123");

            admin.login("adminUser", "admin123");
            editor.login("wrongUser", "edit123"); // Will throw exception
        } catch (Exception e) {
            System.out.println("Login Error: " + e.getMessage());
        }
    }
}


