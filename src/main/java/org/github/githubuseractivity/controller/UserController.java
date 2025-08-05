package org.github.githubuseractivity.controller;

import lombok.RequiredArgsConstructor;
import org.github.githubuseractivity.DTO.UserLoginDTO;
import org.github.githubuseractivity.DTO.UserResponseDTO;
import org.github.githubuseractivity.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/login-by-token")
    public ResponseEntity<UserResponseDTO> login(@RequestBody UserLoginDTO loginDTO) {
        return ResponseEntity.ok(userService.login(loginDTO));
    }

    @GetMapping("/find-by-username")
    public ResponseEntity<UserResponseDTO> findByUsername(@RequestBody UserLoginDTO loginDTO) {
        return ResponseEntity.ok(userService.findByUserName(loginDTO));
    }

    @GetMapping("/find-user-followers")
    public ResponseEntity<List<UserResponseDTO>> findUserFollowers(@RequestBody UserLoginDTO loginDTO) {
        return ResponseEntity.ok(userService.findUserFollowers(loginDTO));
    }

    @GetMapping("/find-user-following")
    public ResponseEntity<List<UserResponseDTO>> findUserFollowing(@RequestBody UserLoginDTO loginDTO) {
        return ResponseEntity.ok(userService.findUserFollowing(loginDTO));
    }
}
