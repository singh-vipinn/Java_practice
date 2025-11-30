
public class Switch_demo {

	public static void main(String[] args) 
	{
		String role=("admin");
		switch (role) 
		{
		case "admin":
			System.out.println("you'r an admin");
			break;
			
		case"moderator":
			System.out.println("you are a moderator");
			break;
			
		default:
		    System.out.println("you're a gust");
		}

	}

}
