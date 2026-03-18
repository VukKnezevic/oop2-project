package oop2;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    public List<User> getAllUsers() throws Exception {
        return service.getAllUsers();
    }

    @PostMapping
    public String addUser(@RequestBody User user) throws Exception {
        service.saveUser(user);
        return "User saved!";
    }
}