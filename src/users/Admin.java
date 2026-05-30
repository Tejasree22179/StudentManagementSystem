package users;

public class Admin extends Person {
	public Admin(String username) {
		super(username);
	}
	@Override
public void role() {
	System.out.println("welcome to admin: "+ username);
}
}
