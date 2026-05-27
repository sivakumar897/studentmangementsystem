package users;

public class normaluser extends person {
	public normaluser(String username) {
		super(username);
	}
	@Override
	public void role() {
		System.out.println("welcome user: "+username);
	}
	

}
