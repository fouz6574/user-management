package com.example.usermang.Controller;

import com.example.usermang.API.ApiResponse;
import com.example.usermang.Model.User;
import com.example.usermang.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllUsers(){
        return ResponseEntity.status(200).body(userService.getAllUsers());
    }


    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody @Valid User user, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        userService.addUser(user);
        return ResponseEntity.status(200).body(new ApiResponse("user added successfully"));
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id, @RequestBody @Valid User user, Errors errors){

        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        Boolean isUpdated = userService.updateUser(id, user);

        if(!isUpdated){
            return ResponseEntity.status(400).body(new ApiResponse("user not found"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("user updated successfully"));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id){

        Boolean isDeleted = userService.deleteUser(id);

        if(!isDeleted){
            return ResponseEntity.status(400).body(new ApiResponse("user not found"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("user deleted successfully"));
    }


    @GetMapping("/check/{username}/{password}")
    public ResponseEntity<?> checkUser(@PathVariable String username, @PathVariable String password){

        Boolean isValid = userService.checkUsernameAndPassword(username, password);

        if(!isValid){
            return ResponseEntity.status(400).body(new ApiResponse("username or password wrong"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("correct credentials"));
    }


    @GetMapping("/get-email/{email}")
    public ResponseEntity<?> getUserByEmail(@PathVariable String email){

        User user = userService.getUserByEmail(email);

        if(user == null){
            return ResponseEntity.status(400).body(new ApiResponse("user not found"));
        }

        return ResponseEntity.status(200).body(user);
    }


    @GetMapping("/get-role/{role}")
    public ResponseEntity<?> getUsersByRole(@PathVariable String role){

        List<User> users = userService.getUsersByRole(role);

        if(users.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("no users with this role"));
        }

        return ResponseEntity.status(200).body(users);
    }


    @GetMapping("/get-age/{age}")
    public ResponseEntity<?> getUsersByAge(@PathVariable Integer age){

        List<User> users = userService.getUsersByAge(age);

        if(users.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("no users with this age or above"));
        }

        return ResponseEntity.status(200).body(users);
    }

}
