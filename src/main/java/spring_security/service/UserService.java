package spring_security.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import spring_security.dto.UserRequest;
import spring_security.entity.UserEntity;
import spring_security.exception.UserNotFound;
import spring_security.repository.UserRepository;

import java.util.List;

@Service
public class UserService {


    private final UserRepository userRepository;
    @Autowired
    public UserService(UserRepository userRepository){
        this.userRepository=userRepository;
    }


    public UserEntity getRecordById(Long id){
       UserEntity user= userRepository.findById(id).orElseThrow(()-> new UserNotFound(id));
       return user ;
    }

    public List<UserEntity> getAllRecords(){
        return userRepository.findAll();
    }


    public UserEntity userCreation(UserRequest userRequest){
        UserEntity user=UserEntity.builder()
                .userName(userRequest.userName())
                .email(userRequest.email())
                .age(userRequest.age())
                .build();
        userRepository.save(user);
        return user;
    }

    public UserEntity userUpdation(Long id,UserRequest userRequest){
        UserEntity user=userRepository.findById(id).orElseThrow(()-> new UserNotFound(id));
        user.setId(id);
        user.setEmail(userRequest.email());
        user.setUserName(userRequest.userName());
        user.setAge(userRequest.age());
        userRepository.save(user);
        return user;
    }

    public String userDeletion(Long id){
      userRepository.findById(id).orElseThrow(()->new UserNotFound(id));
       userRepository.deleteById(id);
       return "record deleted.";
    }

}
