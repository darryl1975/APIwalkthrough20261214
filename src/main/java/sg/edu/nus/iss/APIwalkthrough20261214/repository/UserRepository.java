package sg.edu.nus.iss.APIwalkthrough20261214.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sg.edu.nus.iss.APIwalkthrough20261214.domain.User;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByUserName(String userName);

}
