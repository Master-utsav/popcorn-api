package org.utsav.web.popcorn.controller;

import jakarta.mail.MessagingException;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.utsav.web.popcorn.dto.ApiResponse;
import org.utsav.web.popcorn.dto.UserDTO;
import org.utsav.web.popcorn.dto.UserLoginDTO;
import org.utsav.web.popcorn.enums.ResponseType;
import org.utsav.web.popcorn.exception.auth.AuthException;
import org.utsav.web.popcorn.service.IUserService;
import org.utsav.web.popcorn.service.MailService;


@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    IUserService userService;

    @Autowired
    MailService mailService;

    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<Void>> authSignupPostMapper(@RequestBody UserDTO userDTO) {
        userService.createUser(userDTO);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ApiResponse<>(HttpStatus.OK.value(), ResponseType.SUCCESS, "User Created Successfully", null));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<UserDTO>> authLoginPostMapper(@RequestBody UserLoginDTO userLoginDTO, HttpSession httpSession) {
        UserDTO userDTO = userService.validateUser(userLoginDTO);
        mailService.sendLoginMail(userDTO.email(), userDTO.userName());
        httpSession.setAttribute("user", userDTO);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ApiResponse<>(HttpStatus.CREATED.value(), ResponseType.SUCCESS, "User Logged in Successfully", userDTO));
    }

    @GetMapping("/logout")
    public ResponseEntity<ApiResponse<UserDTO>> authLogoutGetMapper(HttpSession httpSession) {
        httpSession.invalidate();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ApiResponse<>(HttpStatus.OK.value(), ResponseType.SUCCESS, "User Logged out Successfully", null));
    }

}
