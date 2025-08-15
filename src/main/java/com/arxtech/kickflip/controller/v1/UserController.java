package com.arxtech.kickflip.controller.v1;

import com.arxtech.kickflip.dto.request.UserRequest;
import com.arxtech.kickflip.dto.response.UserResponse;
import com.arxtech.kickflip.service.v1.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<?> getUsers() {

        List<UserResponse> response = new ArrayList<>();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<?> getUserById(@PathVariable Long userId) {

        UserResponse response = new UserResponse();

        return ResponseEntity.ok(response);

    }

    @PostMapping
    public ResponseEntity<?> addUser(@RequestBody UserRequest request) {

        UserResponse response = new UserResponse();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @PostMapping("/{userId}")
    public ResponseEntity<?> changeUser(@PathVariable Long userId, @RequestBody Map<String, Object> updates) {

        UserResponse response = new UserResponse();

        return ResponseEntity.ok(response);

    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<?> deleteUserById(@PathVariable Long userId) {

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();

    }

}
