//package in.kenz.travelagency.user.controller;
//
//import in.kenz.travelagency.user.dto.UserDTO;
//import in.kenz.travelagency.user.service.UserService;
//import jakarta.validation.Valid;
//import lombok.AllArgsConstructor;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.validation.BindingResult;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.servlet.mvc.support.RedirectAttributes;
//
//import java.security.Principal;
//
//@Slf4j
//@RestController Controller
//@RequestMapping("/user")
//@RequiredArgsConstructor
//
//public class UserController {
//
//    private final UserService userService;
//
//    /**
//     * ✅ GET  /user/register     → Registration form
//     * ✅ POST /user/register     → Create → redirect:/
//     * ✅ GET  /user/profile      → User Profile view
//     * ✅ GET  /user/profile/edit → User Profile edit form
//     * ✅ POST /user/profile      → Update profile → redirect:/user/profile
//     */
//
//    // ========== REGISTRATION (SIGNUP) ==========
//
//    @GetMapping("/register")
//    public String showRegisterForm(Model model) {
//        model.addAttribute("userDTO", new UserDTO());
//        return "user/register";    // /WEB-INF/view/user/register.jsp
//    }
//
//    @PostMapping("/register")
//    public String register(@Valid @ModelAttribute("userDTO") UserDTO userDTO,
//                           BindingResult result,
//                           RedirectAttributes redirectAttributes) {
//
//        if (result.hasErrors()) {
//            return "user/register";
//        }
//
//        // You can add duplicate checks in service (username/email exists)
//        userService.register(userDTO);
//        redirectAttributes.addFlashAttribute("success", "Registration successful! Please login.");
//        return "redirect:/";       // back to index.jsp (login on right)
//    }
//
//    // ========== PROFILE VIEW (LOGGED-IN USER) ==========
//
//    @GetMapping("/profile")
//    public String profile(Principal principal, Model model) {
//        if (principal == null) {
//            return "redirect:/";   // not logged in → go to login page
//        }
//        String username = principal.getName();
//        model.addAttribute("user", userService.findByUsername(username));
//        return "user/profile";     // /WEB-INF/view/user/profile.jsp
//    }
//
//    // ========== PROFILE EDIT FORM ==========
//
//    @GetMapping("/profile/edit")
//    public String editProfileForm(Principal principal, Model model) {
//        if (principal == null) {
//            return "redirect:/";
//        }
//        String username = principal.getName();
//        UserDTO dto = userService.getProfileDTO(username);
//        model.addAttribute("userDTO", dto);
//        return "user/profile-edit"; // /WEB-INF/view/user/profile-edit.jsp
//    }
//
//    // ========== PROFILE UPDATE SUBMIT ==========
//
//    @PostMapping("/profile")
//    public String updateProfile(@Valid @ModelAttribute("userDTO") UserDTO userDTO,
//                                BindingResult result,
//                                Principal principal,
//                                RedirectAttributes redirectAttributes) {
//        if (principal == null) {
//            return "redirect:/";
//        }
//        if (result.hasErrors()) {
//            return "user/profile-edit";
//        }
//        userService.updateProfile(principal.getName(), userDTO);
//        redirectAttributes.addFlashAttribute("success", "Profile updated!");
//        return "redirect:/user/profile";
//    }
//}
