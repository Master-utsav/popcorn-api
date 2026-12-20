package org.utsav.web.popcorn.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.utsav.web.popcorn.dto.ApiResponse;
import org.utsav.web.popcorn.dto.UserDTO;
import org.utsav.web.popcorn.enums.ResponseType;
import org.utsav.web.popcorn.service.IUserService;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    IUserService userService;

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserDTO>> userGetMapper(@PathVariable("id") Integer id) {
        UserDTO userDTO = userService.getUser(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ApiResponse<>(HttpStatus.OK.value(), ResponseType.SUCCESS, "User details fetched successfully", userDTO));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<UserDTO>> userPatchMapper(@PathVariable("id") Integer id, @RequestBody UserDTO userDTO) {
        userService.updateUser(id, userDTO);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ApiResponse<>(HttpStatus.OK.value(), ResponseType.SUCCESS, "User updated successfully", userDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> userDeleteMapper(@PathVariable("id") Integer id) {
        userService.deleteUser(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ApiResponse<>(HttpStatus.OK.value(), ResponseType.SUCCESS, "User delete successfully", null));
    }
}
