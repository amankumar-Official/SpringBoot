package SpringAOP.restAPI;

import SpringAOP.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Api {

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String userLogin() {
        userService.login();
        return "User logged in successfully";
    }
//    @GetMapping("/logout")
//    public String userLogout() {
//        try {
//            userService.logout();
//            return "User logged out successfully";
//        } catch (Exception e) {
//            return "Logout failed";
//        }
//    }
}
