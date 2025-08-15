package kh.edu.rupp.retailstore.controller;

import kh.edu.rupp.retailstore.dto.user.ResetPassword;
import kh.edu.rupp.retailstore.dto.user.UserCreateRequest;
import kh.edu.rupp.retailstore.dto.user.UserResponse;
import kh.edu.rupp.retailstore.dto.user.UserUpdateRequest;
import kh.edu.rupp.retailstore.jwtResponse.JwtResponse;
import kh.edu.rupp.retailstore.jwtResponse.LoginResponse;
import kh.edu.rupp.retailstore.service.imp.UserServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLDataException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@RestController
public class UserController {
    private final UserServiceImpl userServiceImpl;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/register")
    public JwtResponse register(@RequestBody UserCreateRequest userCreateRequest) throws SQLDataException {
        return userServiceImpl.register(userCreateRequest);
    }
    @PostMapping("/login")
    public JwtResponse login(@RequestBody LoginResponse loginResponse) {
        return userServiceImpl.login(loginResponse.email(), loginResponse.password());
    }
    @GetMapping
    public List<UserResponse> getAllUsers(){
        return userServiceImpl.getAll();
    }

    @ResponseStatus(HttpStatus.FOUND)
    @GetMapping("/{phone}")
    public UserResponse getUserByNumberPhone(@PathVariable String phone) {
        log.info("getUserByNumberPhone: phone={}", phone);
        return userServiceImpl.getByNumberPhone(phone);
    }
    @ResponseStatus(HttpStatus.OK)
    @PatchMapping("/{phone}")
    public UserResponse updateUser(@PathVariable String phone,@RequestBody UserUpdateRequest userUpdateRequest) {
        return userServiceImpl.updateByNumberPhone(phone, userUpdateRequest);
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/page")
    public List<UserResponse> getUserByPage(@RequestParam Integer pageNo,@RequestParam Integer pageSize) {
        return userServiceImpl.pagination(pageNo,pageSize);
    }

    @DeleteMapping("/{phone}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUser(@PathVariable String phone) {
        userServiceImpl.deleteByNumberPhone(phone);
    }

    @GetMapping("/slug")
    public List<UserResponse> getUserBySlug(@RequestParam String slug) {
        return userServiceImpl.searchProductBySlug(slug);
    }
    @PostMapping("/password")
    public ResponseEntity<?> resetPassword(@RequestBody ResetPassword resetPassword) {
        userServiceImpl.resetPassword(resetPassword);
        Map<String, Object> response = new HashMap<>();
        response.put("status", HttpStatus.NO_CONTENT.value());
        response.put("message", "You re-set password successfully.");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
