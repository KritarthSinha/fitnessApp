package com.project.fitness_app.service;

import com.project.fitness_app.DTO.LoginRequest;
import com.project.fitness_app.DTO.RegisterUserDTO;
import com.project.fitness_app.DTO.UserDTO;
import com.project.fitness_app.models.Role;
import com.project.fitness_app.models.User;
import com.project.fitness_app.repo.UserRepo;
import com.project.fitness_app.security.CustomUserDetailsService;
import com.project.fitness_app.security.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Date;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    private final AuthenticationManager authenticationManager;
    public UserDTO register(RegisterUserDTO registerUserDTO) {
        User user = User.builder()
                .email(registerUserDTO.getEmail())
                .firstName(registerUserDTO.getFirstName())
                .password(passwordEncoder.encode(registerUserDTO.getPassword()))
                .lastName(registerUserDTO.getLastName())
                .role(Role.USER)
                .age(registerUserDTO.getAge())
                .gender(registerUserDTO.getGender())
                .isPremium(false)
                .build();
        return mapToResponse(userRepo.save(user));
    }
    @Cacheable(value = "users", key = "#userID")
    public User getUserById(String userID) {
        System.out.println("Fetching from DB...");
        User user = userRepo.findById(userID).orElseThrow(()->new RuntimeException("user not found"));
        return user;
    }

    public String verifyUser(LoginRequest loginRequest) {

        try {
            Authentication authentication =
                    authenticationManager.authenticate(
                            new UsernamePasswordAuthenticationToken(
                                    loginRequest.getEmail(),
                                    loginRequest.getPassword()
                            )
                    );

            System.out.println("AUTH SUCCESS");

            UserDetails userDetails = (UserDetails) authentication.getPrincipal();

            return jwtUtils.generateTokenFromUser(
                    userDetails.getUsername(),
                    userDetails.getAuthorities().iterator().next().getAuthority()
            );

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

    public boolean isPremiumUser(boolean isPremium, LocalDateTime expirationDate){
        if (!isPremium || expirationDate == null) {
            return false;
        }
        return expirationDate.isAfter(LocalDateTime.now());
    }


    private UserDTO mapToResponse(User user) {
        return UserDTO.builder().id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .createdAt(user.getCreatedAt())
                .updateAt(user.getUpdateAt()).
                build();

    }
}
