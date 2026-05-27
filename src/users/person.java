package users;

public abstract class person {

    protected String username;

    // Constructor
    public person(String username) {
        this.username = username;
    }

    // Abstract Method
    public abstract void role();
}