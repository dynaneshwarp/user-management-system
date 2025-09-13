//package user.management.usermanagement.test;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import user.management.usermanagement.entity.User;
//import user.management.usermanagement.service.UserService;
//
//import static org.junit.Assert.assertEquals;
//import static org.junit.Assert.assertNotNull;
//
//import org.junit.Test;
//
//@SpringBootTest
//public class UserServiceTest {
//
//    @Autowired
//    private UserService userService;
//
//    @Test
//    void testRegisterAndFindUser() {
//        // Step 1: Create a new user
//        User user = new User();
//        user.setName("Test User");
//        user.setEmail("test@example.com");
//        user.setPassword("test123");
//
//        // Step 2: Register user
//        userService.registerUser(user);
//
//        // Step 3: Fetch user by email
//        User fetched = userService.findByEmail("test@example.com");
//
//        // Step 4: Check if fetched user matches
//        assertNotNull(fetched);
//        assertEquals("Test User", fetched.getName());
//        assertEquals("test@example.com", fetched.getEmail());
//
//        System.out.println("User fetched successfully: " + fetched.getName());
//    }
//}
