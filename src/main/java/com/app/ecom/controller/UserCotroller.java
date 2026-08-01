package com.app.ecom.controller;

import com.app.ecom.dto.UserRequest;
import com.app.ecom.dto.UserResponse;
import com.app.ecom.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserCotroller
{
    private final UserService userService;

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllusers()
    {
        return new ResponseEntity<>(userService.fetchAllusers(),HttpStatus.OK);
        //  return ResponseEntity.ok(userService.fetchAllusers());
    }


    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUser (@PathVariable Long id)
    {
        return userService.fetchUser(id)
                .map(ResponseEntity::ok)
                .orElseGet(()-> ResponseEntity.notFound().build());
    }


    @PostMapping
    public ResponseEntity<String> createuser(@RequestBody UserRequest userRequest)
    {
        userService.addusers(userRequest);
        return ResponseEntity.ok("User Added Successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateuser(@PathVariable Long id, @RequestBody UserRequest updatedUserRequest)
    {
        boolean updated = userService.updateUser(id,updatedUserRequest);
        if (updated)
              return ResponseEntity.ok("User Updated Successfully");
        return ResponseEntity.notFound().build();
    }
}
