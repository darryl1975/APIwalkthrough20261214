package sg.edu.nus.iss.APIwalkthrough20261214.domain;

import jakarta.persistence.*;

@Entity
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="full_name", nullable=false)
    private String fullName;

    @Column(name="user_name", nullable=false, unique=true)
    private String userName;

    @Column(nullable=false)
    private String password;

    @Column(nullable=false)
    private boolean active;
    
    public User() {
    }

    public User(String fullName, String userName, String password, boolean active) {
        this.fullName = fullName;
        this.userName = userName;
        this.password = password;
        this.active = active;
    }

    public void updateDetails(String fullName, String userName, boolean active) {
        this.fullName = fullName;
        this.userName = userName;
        this.active = active;
    }

    public void changePassword(String encodedPassword) {
        this.password = encodedPassword;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    



}
