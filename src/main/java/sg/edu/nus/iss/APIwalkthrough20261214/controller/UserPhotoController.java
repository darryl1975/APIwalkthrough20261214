package sg.edu.nus.iss.APIwalkthrough20261214.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import io.swagger.v3.oas.annotations.Operation;
import sg.edu.nus.iss.APIwalkthrough20261214.exception.model.PhotoResponse;
import sg.edu.nus.iss.APIwalkthrough20261214.service.PhotoService;
import sg.edu.nus.iss.APIwalkthrough20261214.service.UserService;

@RestController
@RequestMapping("/api/users/{userId}/photos")
public class UserPhotoController {
    
    private final UserService userService;
    private final PhotoService photoService;

    public UserPhotoController(UserService userService, PhotoService photoService) {
        this.userService = userService;
        this.photoService = photoService;
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Upload one or more photos")
    public List<PhotoResponse> upload(@PathVariable Long userId, @RequestParam("files") List<MultipartFile> files) {
        userService.findById(userId);
        List<PhotoResponse> photoResponses = photoService.saveAll(userId, files).stream().map(p -> PhotoResponse.from(userId, p)).toList();
        
        return photoResponses;
    }

    @GetMapping("/{userId}")
    @Operation(summary = "List user photos")
    public List<PhotoResponse> list(@PathVariable Long userId) {
        userService.findById(userId);
        return photoService.list(userId).stream().map(p -> PhotoResponse.from(userId, p)).toList();
    }


}
