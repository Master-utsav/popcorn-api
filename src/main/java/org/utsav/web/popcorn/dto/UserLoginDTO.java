package org.utsav.web.popcorn.dto;

public record UserLoginDTO(String userNameOrEmail, String password) {
    public UserLoginDTO() {
        this(
                null,
                null
        );
    }
}
