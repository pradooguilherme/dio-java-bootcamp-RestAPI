package pradooguilherme.api_rest.repository;

import org.springframework.stereotype.Repository;
import pradooguilherme.api_rest.handler.BusinessException;
import pradooguilherme.api_rest.model.User;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository {
    
    public void save(User user){

        if(user.getLogin() == null){
            throw new BusinessException("Login is required");
        }

        if(user.getId() == null){
            System.out.println("Saving user: " + user);
        }else {
            System.out.println("Updating user: " + user);
        }
        System.out.println(user);
    }

    public void deleteById(Integer id){
        System.out.printf("Deleting user with id: %d%n", id);
        System.out.println(id);
    }

    public List<User> findAll(){
        System.out.printf("Finding all users%n");
        List<User> users = new ArrayList<>();
        users.add(new User("Gui", "password"));
        users.add(new User("Felipe", "password"));
        return users;
    }

    public User findById(Integer id){
        System.out.printf("Finding user with id: %d%n", id);
        return new User("Gui", "password");
    }

    public User findByUsername(String username){
        System.out.printf("Finding user with name: %s%n", username);
        return new User("Gui", "password");
    }
}
