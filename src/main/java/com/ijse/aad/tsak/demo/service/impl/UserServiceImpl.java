package com.ijse.aad.tsak.demo.service.impl;

import com.ijse.aad.tsak.demo.dto.UserDTO;
import com.ijse.aad.tsak.demo.entity.User;
import com.ijse.aad.tsak.demo.repository.UserRepository;
import com.ijse.aad.tsak.demo.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void saveEmployee(UserDTO userDTO) {
        log.info("Execute method saveEmployee");
        try{

            User user = new User();
            user.setName(userDTO.getName());
            user.setRole(userDTO.getRole());

            userRepository.save(user);

        }catch (Exception e){
            log.error("Error in method saveEmployee : "+e.getMessage());
            throw e;
        }
    }

    @Override
    public List<UserDTO> getAllEmployees() {
        log.info("Execute method getAllEmployees");
        try{

            List<UserDTO> responseList = new ArrayList<>();

            List<User> userList = userRepository.findAll();

            for(User user : userList){

                UserDTO dto = new UserDTO(user.getUserId(), user.getName()
                ,user.getRole());

                responseList.add(dto);
            }

            return responseList;

        }catch (Exception e){
            log.error("Error in method getAllEmployees : "+e.getMessage());
            throw e;
        }
    }

    @Override
    public UserDTO getEmployeeDetails(long userId) {
        log.info("Execute method getEmployeeDetails");
        try{

            Optional<User> optionalUser = userRepository.findById(userId);
            if(optionalUser.isEmpty())
                throw new RuntimeException("Sorry, related user is not found.");

            User user = optionalUser.get();

            return new UserDTO(user.getUserId(),user.getName(),user.getRole());


        }catch (Exception e){
            log.error("Error in method getEmployeeDetails : "+e.getMessage());
            throw e;
        }
    }

    @Override
    public void updateEmployeeDetails(UserDTO userDTO) {
        log.info("Execute method updateEmployeeDetails");
        try{

            Optional<User> optionalUser = userRepository.findById(userDTO.getUserId());
            if(optionalUser.isEmpty())
                throw new RuntimeException("Sorry, related user is not found.");

            User user = optionalUser.get();
            user.setRole(userDTO.getRole());
            user.setName(userDTO.getName());

            userRepository.save(user);

        }catch (Exception e){
            log.error("Error in method updateEmployeeDetails : "+e.getMessage());
            throw e;
        }
    }
}
