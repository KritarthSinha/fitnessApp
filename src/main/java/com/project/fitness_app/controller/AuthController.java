package com.project.fitness_app.controller;

import com.project.fitness_app.DTO.LoginRequest;
import com.project.fitness_app.DTO.RegisterUserDTO;
import com.project.fitness_app.DTO.UserDTO;
import com.project.fitness_app.models.User;
import com.project.fitness_app.service.UserService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    @PostMapping("/register")
    public ResponseEntity<UserDTO> register(@Valid  @RequestBody RegisterUserDTO registerUserDTO){
        System.out.println("register end point");
        UserDTO userDto = userService.register(registerUserDTO);
        return new ResponseEntity<>(userDto, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest loginRequest){
        System.out.println("LOGIN CONTROLLER HIT");

        String jwt = userService.verifyUser(loginRequest);
        if(jwt==null){
            return new ResponseEntity<>("User does not exist",HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(jwt, HttpStatusCode.valueOf(200));
    }

    @GetMapping("/getUser")
    public ResponseEntity<String> login( ){
        return new ResponseEntity<>("hello", HttpStatusCode.valueOf(200));
    }
}
