package pradooguilherme.api_rest.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import pradooguilherme.api_rest.model.User;
import pradooguilherme.api_rest.repository.UserRepository;

import java.util.List;

@RestController
@RequestMapping("/users")
@Tag(name = "User management" , description = "APIs for managing users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Operation(summary = "List all users", description = "Lists all the users in the database")
    @GetMapping
    public List<User> getUsers() {
        return userRepository.findAll();
    }

    @Operation(summary = "Get user by username", description = "Retrieve a user's data using their ID")
    @GetMapping("/{username}")
    public User getByUsername(@PathVariable String username){
        return userRepository.findByUsername(username);
    }

    @Operation(summary = "Delete a user using ID", description = "Delete a user from the database using their ID")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id){
        userRepository.deleteById(id);
    }

    @Operation(summary = "Create a new user", description = "Add a new user to the database")
    @PostMapping
    public void postUser(@RequestBody User user){
        userRepository.save(user);
    }

    @PutMapping
    public void putUser(@RequestBody User user){
        userRepository.save(user);
    }
}