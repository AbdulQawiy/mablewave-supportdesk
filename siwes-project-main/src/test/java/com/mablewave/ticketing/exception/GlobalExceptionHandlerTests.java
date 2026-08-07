package com.mablewave.ticketing.exception;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;

import static org.assertj.core.api.Assertions.assertThat;

class GlobalExceptionHandlerTests {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void mapsDuplicateResourceToConflict() {
        ResponseEntity<ApiErrorResponse> response = handler.handleRuntimeException(
                new RuntimeException("Role already exists."),
                request("PUT", "/api/roles/1")
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CONFLICT);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().code()).isEqualTo("RESOURCE_ALREADY_EXISTS");
        assertThat(response.getBody().message()).isEqualTo("Role already exists.");
        assertThat(response.getBody().path()).isEqualTo("/api/roles/1");
    }

    @Test
    void mapsMissingResourceToNotFound() {
        ResponseEntity<ApiErrorResponse> response = handler.handleRuntimeException(
                new RuntimeException("Role not found."),
                request("GET", "/api/roles/99")
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().code()).isEqualTo("RESOURCE_NOT_FOUND");
    }

    @Test
    void mapsKnownBusinessRuleToBadRequest() {
        ResponseEntity<ApiErrorResponse> response = handler.handleRuntimeException(
                new RuntimeException("Staff is not available."),
                request("PUT", "/api/tickets/1/assign/1")
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().code()).isEqualTo("BUSINESS_RULE_VIOLATION");
    }

    @Test
    void hidesUnexpectedExceptionDetails() {
        ResponseEntity<ApiErrorResponse> response = handler.handleRuntimeException(
                new RuntimeException("database password leaked here"),
                request("GET", "/api/roles")
        );

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().code()).isEqualTo("INTERNAL_ERROR");
        assertThat(response.getBody().message()).doesNotContain("password");
    }

    private MockHttpServletRequest request(String method, String path) {
        MockHttpServletRequest request = new MockHttpServletRequest(method, path);
        request.setRequestURI(path);
        return request;
    }
}
