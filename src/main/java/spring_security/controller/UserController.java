package spring_security.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import spring_security.dto.UserRequest;
import spring_security.entity.UserEntity;
import spring_security.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class UserController {

    private final UserService userService;
    @Autowired
    public UserController(UserService userService){
        this.userService=userService;
    }

    @GetMapping("/users/admin/{id}")
    public UserEntity getById(@PathVariable Long id){
        return userService.getRecordById(id);
    }

    @GetMapping("/users/admin")
    public List<UserEntity> getAll(){
        return userService.getAllRecords();
    }

    @PostMapping("/admin")
    public UserEntity createRecord(@Valid @RequestBody UserRequest userRequest){
        return userService.userCreation(userRequest);
    }

    @PutMapping("/admin/{id}")
    public UserEntity updateUser(@PathVariable Long id,@RequestBody UserRequest userRequest){
        return userService.userUpdation(id,userRequest);
    }


    @DeleteMapping("/admin/{id}")
    public String deleteUser(@PathVariable Long id){
        return userService.userDeletion(id);
    }


}
