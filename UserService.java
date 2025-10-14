import java.util.HashMap;
import java.util.Map;

public class UserService {
    //username---->UserDetails
    private Map<String,User> userMap=new HashMap<>();
    private User currentUser=null;
    public boolean registeredUser(String UserName,String password,String fullName,String contact){
        if(userMap.containsKey(UserName)){
            System.out.print("UserName is already exits,Please choose another");
            return false;
        }
        User user=new User(UserName,password,fullName,contact);
        userMap.put(UserName,user);
        System.out.println("Registration Successful");
        return true;

    }
    public boolean LoginUser(String UserName,String password){
        if(!userMap.containsKey(UserName)){
            System.out.print("No user found with this Username");
            return false;
        }
        User user=userMap.get(UserName);
        if(!user.getPass().equals(password)){
            System.out.println("Incorrect Pass");
            return false;
        }
        currentUser=user;
        System.out.println("Welcome "+currentUser.getFullName() +"!");
        return true;
    }

    public void logoutUser(){
        if(currentUser==null){

           System.out.println("Logged out"+currentUser.getFullName());

        }
        currentUser=null;
    }
    public User getCurrentUser(){
        return currentUser;

    }
    public boolean isLoggedIn(){
        return currentUser!=null;
    }

}
