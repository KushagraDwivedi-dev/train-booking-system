import java.util.HashMap;
import java.util.Map;

public class UserService
{
    // Mapping username --> user

    private Map<String, User> userMap = new HashMap<>();

    private User currentUser = null;

    // Functionality
    public boolean registerUser(String username,String password,String fullName, String contact)
    {
        if(userMap.containsKey(username))
        {
            System.out.println("Username already taken, please choose another");
            return false;
        }
        User user = new User(username,password,fullName,contact); // user object
        userMap.put(username,user); // putting data
        System.out.println("Registration successful!");
        return true;
    }

    public boolean loginUser(String username,String password)
    {
        if(!userMap.containsKey(username))
        {
            System.out.println("No user found with this username");
            return false;
        }
        User user = userMap.get(username); // when username found (else) condition
        if(!user.getPassword().equals(password))
        {
            System.out.println("Incorrect password");
            return false;
        }
        currentUser = user;// same as above
        System.out.println("Welcome: "+currentUser.getFullname()+ "!");
        return true;
    }
    public void logOutUser()
    {
        if(currentUser!=null)
        {
            System.out.println("Logged Out: "+currentUser.getFullname());
        }
        currentUser = null;
    }
    public User getCurrentUser()
    {
        return currentUser;
    }
    public boolean isLoggedIn()
    {
        return currentUser!=null;
    }
}
