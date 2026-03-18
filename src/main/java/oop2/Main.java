package oop2;

public class Main {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		UserService service = new UserService();

		User user = new User();
		user.setFirstName("Marko");
		user.setLastName("Markovic");

		service.saveUser(user);

		service.getAllUsers().forEach(u ->
		    System.out.println(u.getFirstName() + " " + u.getLastName())
		);
	}

}
