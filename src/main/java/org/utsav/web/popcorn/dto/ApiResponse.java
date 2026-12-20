package org.utsav.web.popcorn.dto;

import org.utsav.web.popcorn.enums.ResponseType;

public record ApiResponse<T>(int status, ResponseType responseType, String message, T result) {
}
