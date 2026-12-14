package sg.edu.nus.iss.APIwalkthrough20261214.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import sg.edu.nus.iss.APIwalkthrough20261214.exception.model.UserCreateRequest;
import sg.edu.nus.iss.APIwalkthrough20261214.exception.model.UserResponse;
import sg.edu.nus.iss.APIwalkthrough20261214.exception.model.UserUpdateRequest;
import sg.edu.nus.iss.APIwalkthrough20261214.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;




@RestController
@RequestMapping("/api/users")
@Tag(name = "users", description = "Manage Users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("")
    @Operation(summary = "List all users")
    public List<UserResponse> list() {
        return userService.findAll().stream().map(UserResponse::from).toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a user record by ID")
    public UserResponse get(@PathVariable Long id) {
        return UserResponse.from(userService.findById(id));
    }

    @PostMapping("")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a new user record")
    public UserResponse create(@Valid @RequestBody UserCreateRequest entity) {
        
        return UserResponse.from(userService.create(entity.fullName(), entity.userName(), entity.password(), entity.active()));
    }
    
    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Update an existing user record")
    public UserResponse update(@PathVariable Long id, @Valid @RequestBody UserUpdateRequest entity) {
        
        return UserResponse.from(userService.update(id, entity.fullName(), entity.userName(), entity.password(), entity.active()));
    }


}
