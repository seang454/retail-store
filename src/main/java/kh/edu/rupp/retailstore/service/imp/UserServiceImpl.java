package kh.edu.rupp.retailstore.service.imp;

import kh.edu.rupp.retailstore.domain.Customer;
import kh.edu.rupp.retailstore.domain.Role;
import kh.edu.rupp.retailstore.domain.User;
import kh.edu.rupp.retailstore.domain.UserRole;
import kh.edu.rupp.retailstore.domain.id.UserRoleId;
import kh.edu.rupp.retailstore.dto.user.ResetPassword;
import kh.edu.rupp.retailstore.dto.user.UserCreateRequest;
import kh.edu.rupp.retailstore.dto.user.UserResponse;
import kh.edu.rupp.retailstore.dto.user.UserUpdateRequest;
import kh.edu.rupp.retailstore.jwtResponse.JwtResponse;
import kh.edu.rupp.retailstore.mapper.UserMapper;
import kh.edu.rupp.retailstore.repository.CustomerRepository;
import kh.edu.rupp.retailstore.repository.RoleRepository;
import kh.edu.rupp.retailstore.repository.UserRepository;
import kh.edu.rupp.retailstore.repository.UserRoleRepository;
import kh.edu.rupp.retailstore.security.JwtUtil;
import kh.edu.rupp.retailstore.service.serviceInterface.UserService;
import kh.edu.rupp.retailstore.util.GenerateSlugWithName;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.sql.Date;
import java.sql.SQLDataException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService<UserCreateRequest, UserUpdateRequest, UserResponse> {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;
    private final UserRoleRepository userRoleRepository;
    private final UserMapper userMapper;
    private final JwtUtil jwtUtil;
    private final CustomerRepository customerRepository;
    private final AuthenticationManager authenticationManager;
    public JwtResponse register(UserCreateRequest userCreateRequest) throws SQLDataException {

        if (userRepository.existsByPhoneAndDeletedFalse(userCreateRequest.phone())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "User already exists");
        }
        Customer customer = new Customer();
        User newUser = userMapper.toUser(userCreateRequest);
        String uuid;
        do {
            uuid = UUID.randomUUID().toString();
        }while (customerRepository.existsByUuidAndIsDeletedFalse(uuid));
        if (uuid == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST," The system have a problem, Please try again");
        }

        String passwordEncoded = passwordEncoder.encode(userCreateRequest.password());
        int useId;
        do {
            useId= new Random().nextInt(10000);
        }while (userRepository.existsByIdAndDeletedFalse(useId));
        newUser.setId(useId);
        newUser.setUuid(UUID.randomUUID().toString());
        newUser.setPassword(passwordEncoded);
        newUser.setDeleted(false);
        newUser.setCustomer(customer);
        newUser.setSlug(User.toSlug(newUser.getFirstName(), newUser.getLastName()));

        customer.setCustomerId(null);
        customer.setUuid(uuid);
        customer.setSlug(User.toSlug(newUser.getFirstName(), newUser.getLastName()));
        customer.setDeleted(false);
        customer.setInsertedDate(Date.valueOf(LocalDate.now()));
        customer.setUser(newUser);
        customer.setOrders(null);

        Role userRole = roleRepository.findByNameIgnoreCaseAndDeletedIsFalse("USER")
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Role not found in system"));

        UserRoleId userRoleId = new UserRoleId(newUser.getId(), userRole.getId());
        UserRole userRoleEntity = UserRole.builder()
                .uuid(UUID.randomUUID().toString())
                .userRoleId(userRoleId)
                .user(newUser)
                .role(userRole)
                .deleted(false)
                .assignedDate(Date.valueOf(Instant.now().atZone(ZoneId.systemDefault()).toLocalDate()))
                .build();
        userRoleRepository.save(userRoleEntity);

        List<SimpleGrantedAuthority> authorities = List.of(new SimpleGrantedAuthority(userRole.getName()));

        String accessToken = jwtUtil.generateToken(newUser.getEmail(), authorities);
        String refreshToken = jwtUtil.generateToken(newUser.getEmail(), authorities);

        return JwtResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }
    public JwtResponse login(String email, String password) {
        User user = userRepository.findUsersByEmailAndDeletedFalse(email).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Your email and password is invalid"));
        if (!passwordEncoder.matches(password.trim(), user.getPassword())) {
            log.info("Invalid email or password for user: {}", user.getUsername());
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password");
        }
        List<SimpleGrantedAuthority> authorities = user.getRoles().stream().map(role -> new SimpleGrantedAuthority(role.getName())).toList();
        Authentication authentication = new UsernamePasswordAuthenticationToken(email,password,authorities);

        String accessToken = jwtUtil.generateToken(user.getEmail(),authentication.getAuthorities());
        String refreshToken = jwtUtil.generateToken(user.getEmail(),authentication.getAuthorities());
        return JwtResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();

    }
    @Override
    public UserResponse create(UserCreateRequest createRequest) {
        return null;
    }

    @Override
    public List<UserResponse> getAll() {
        List<User> userList = userRepository.findAllByDeletedIsFalse();
        if (userList.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NO_CONTENT, "User is empty");
        }
        return userList.stream().map(userMapper::fromUser).toList();
    }

    @Override
    public UserResponse updateByNumberPhone(String phone, UserUpdateRequest updateRequest) {
        if (!userRepository.existsByPhoneAndDeletedFalse(phone)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "he user you wanted to update was not found.");
        }
        User user = userRepository.findUsersByPhoneAndDeletedFalse(phone).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "he user you wanted to update was not found."));
        userMapper.updateUser(updateRequest,user); //reference
        if (updateRequest.firstName()!=null && updateRequest.lastName()!=null){
            user.setSlug(User.toSlug(updateRequest.firstName(), updateRequest.lastName()));
        }
        User savedUser = userRepository.save(user);
        return userMapper.fromUser(savedUser);
    }

    @Override
    public void deleteByNumberPhone(String numberPhone) {
        if (!userRepository.existsByPhoneAndDeletedFalse(numberPhone)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "he user you wanted to delete was not found.");
        }
        User user = userRepository.findUsersByPhoneAndDeletedFalse(numberPhone).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "he user you wanted to delete was not found."));
        user.setDeleted(true);
        userRepository.save(user);
    }

    @Override
    public UserResponse getByNumberPhone(String numberPhone) {
        User user = userRepository.findUsersByPhoneAndDeletedFalse(numberPhone).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"User does not exist"));
        log.info("user information: {}", user.getUsername());
        return userMapper.fromUser(user);
    }

    @Override
    public List<UserResponse> pagination(Integer pageNo, Integer pageSize) {
        List<User> userList = userRepository.findByPagination(pageNo,pageSize);
        if (userList.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User is empty");
        }
        return userList.stream().map(userMapper::fromUser).toList();
    }

    @Override
    public List<UserResponse> searchProductBySlug(String slug) {
        return userRepository.findBySlugContainingIgnoreCaseAndDeletedFalse(slug).stream().map(userMapper::fromUser).toList();
    }

    @Override
    public void resetPassword(ResetPassword resetPassword) {
        if (!userRepository.existsByPhoneAndDeletedFalse(resetPassword.phoneNumber())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid password or phone number");
        }
        User user = userRepository.findUsersByPhoneAndDeletedFalse(resetPassword.phoneNumber()).orElseThrow(()->new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid password or phone number"));
        if (!passwordEncoder.matches(resetPassword.oldPassword(),user.getPassword() )){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid password or phone number");
        }

        String encodedPassword = passwordEncoder.encode(resetPassword.newPassword());
        log.info("encodedPassword: {}", encodedPassword);
        user.setPassword(encodedPassword);
        userRepository.save(user);
    }
}
