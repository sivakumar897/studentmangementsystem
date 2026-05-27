package users;

public class admin extends person {

    // Constructor
    public admin(String username) {
        super(username);
    }

    // Override Method
    @Override
    public void role() {

        System.out.println("Welcome Admin : " + username);
    }
}