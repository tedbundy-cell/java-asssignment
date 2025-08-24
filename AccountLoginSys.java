abstract class Account {
    private String username;
    private String password;

    public Account(String username, String password) throws Exception {
        if (username == null || password == null) throw new Exception("Null data not allowed!");
        this.username = username;
        this.password = password;
    }

    public String getUsername() { return username; }

    public abstract void login() throws Exception;
}

class GoogleAccount extends Account {
    public GoogleAccount(String username, String password) throws Exception { super(username, password); }

    @Override
    public void login() throws Exception {
        System.out.println("Google account login successful for " + getUsername());
    }
}

class FacebookAccount extends Account {
    public FacebookAccount(String username, String password) throws Exception { super(username, password); }

    @Override
    public void login() throws Exception {
        System.out.println("Facebook account login successful for " + getUsername());
    }
}

class TwitterAccount extends Account {
    public TwitterAccount(String username, String password) throws Exception { super(username, password); }

    @Override
    public void login() throws Exception {
        System.out.println("Twitter account login successful for " + getUsername());
    }
}
