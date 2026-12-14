package sg.edu.nus.iss.APIwalkthrough20261214.service;

import java.util.DuplicateFormatFlagsException;
import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import sg.edu.nus.iss.APIwalkthrough20261214.domain.User;
import sg.edu.nus.iss.APIwalkthrough20261214.exception.DuplicateUserNameException;
import sg.edu.nus.iss.APIwalkthrough20261214.exception.UserNotFoundException;
import sg.edu.nus.iss.APIwalkthrough20261214.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
    
    @Transactional(readOnly = true)
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Transactional(readOnly = true)
    public User findById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
    }

    public User create(String fullName, String userName, String password, boolean active) {
        if (userRepository.existsByUserName(userName)) {
            throw new DuplicateUserNameException(userName);
        } 
        
        return userRepository.save(new User(fullName, userName, passwordEncoder.encode(password), active));
    }

    public User update(Long id, String fullName, String userName, String password, boolean active) {
        User user = findById(id);

        if (!user.getUserName().equals(userName) && userRepository.existsByUserName(userName)) {
            throw new DuplicateUserNameException(userName);
        }
        user.updateDetails(fullName, userName, active);
        if (password != null && !password.isBlank())
            user.changePassword(passwordEncoder.encode(password));
        return user;

    }


}
