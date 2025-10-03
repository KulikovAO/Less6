package edu.t1.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepo userRepo;

    public void createUser (String username) {
        User existUser = findByUsername(username);
        if (existUser != null) {
            updateUser(username, username);
        } else {
            userRepo.save(new User(username));
        }
    }

    public User updateUser (String oldName, String newName) {
        User user = userRepo.findByUsername(oldName);
        if (user == null) {
            throw new RuntimeException("User not found with username: " + oldName);
        }
        user.setUsername(newName);
        return userRepo.save(user);
    }

    public User findByUsername(String username) {
        return userRepo.findByUsername(username);
    }

    public List<User> findAll() {
        return userRepo.findAll();
    }

    public void deleteUser(Long id) {
        userRepo.deleteById(id);
    }
}
