package hr.algebra.iisusersbackend.auth;

import hr.algebra.iisusersbackend.security.JwtService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JwtService jwtService;

    @Value("${app.cookie.secure}")
    private boolean secureCookie;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody LoginRequest request) {
        String role = getRole(request.getUsername(), request.getPassword());

        if (role == null) {
            Map<String, Object> body = new LinkedHashMap<>();
            body.put("message", "Invalid username or password");
            return ResponseEntity.status(401).body(body);
        }

        String accessToken = jwtService.generateToken(request.getUsername(), role, "access", 15);
        String refreshToken = jwtService.generateToken(request.getUsername(), role, "refresh", 120);

        ResponseCookie accessCookie = createCookie("accessToken", accessToken, Duration.ofMinutes(15), "/");
        ResponseCookie refreshCookie = createCookie("refreshToken", refreshToken, Duration.ofMinutes(120), "/api/auth/refresh");

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("message", "Login successful");
        body.put("username", request.getUsername());
        body.put("role", role);
        body.put("tokenStorage", "HttpOnly cookies");

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, accessCookie.toString())
                .header(HttpHeaders.SET_COOKIE, refreshCookie.toString())
                .body(body);
    }

    @PostMapping("/refresh")
    public ResponseEntity<Map<String, Object>> refresh(HttpServletRequest request) {
        String refreshToken = getCookieValue(request, "refreshToken");

        if (refreshToken == null || !jwtService.isValid(refreshToken, "refresh")) {
            Map<String, Object> body = new LinkedHashMap<>();
            body.put("message", "Refresh token is invalid");
            return ResponseEntity.status(401).body(body);
        }

        String username = jwtService.getUsername(refreshToken);
        String role = jwtService.getRole(refreshToken);

        String newAccessToken = jwtService.generateToken(username, role, "access", 15);
        ResponseCookie accessCookie = createCookie("accessToken", newAccessToken, Duration.ofMinutes(15), "/");

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("message", "Access token refreshed");

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, accessCookie.toString())
                .body(body);
    }

    @PostMapping("/logout")
    public ResponseEntity<Map<String, Object>> logout() {
        ResponseCookie accessCookie = deleteCookie("accessToken", "/");
        ResponseCookie refreshCookie = deleteCookie("refreshToken", "/api/auth/refresh");

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("message", "Logout successful");

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, accessCookie.toString())
                .header(HttpHeaders.SET_COOKIE, refreshCookie.toString())
                .body(body);
    }

    private String getRole(String username, String password) {
        if ("admin".equals(username) && "admin123".equals(password)) {
            return "FULL_ACCESS";
        }

        if ("reader".equals(username) && "reader123".equals(password)) {
            return "READ_ONLY";
        }

        return null;
    }

    private ResponseCookie createCookie(String name, String value, Duration duration, String path) {
        return ResponseCookie.from(name, value)
                .httpOnly(true)
                .secure(secureCookie)
                .sameSite("Strict")
                .path(path)
                .maxAge(duration)
                .build();
    }

    private ResponseCookie deleteCookie(String name, String path) {
        return ResponseCookie.from(name, "")
                .httpOnly(true)
                .secure(secureCookie)
                .sameSite("Strict")
                .path(path)
                .maxAge(0)
                .build();
    }

    private String getCookieValue(HttpServletRequest request, String name) {
        if (request.getCookies() == null) {
            return null;
        }

        for (Cookie cookie : request.getCookies()) {
            if (name.equals(cookie.getName())) {
                return cookie.getValue();
            }
        }

        return null;
    }
}