package br.com.traumfabrik.starwars.service;

import java.util.List;
import org.springframework.stereotype.Service;
import br.com.traumfabrik.starwars.model.User;
import br.com.traumfabrik.starwars.repository.UserRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
    
    private final UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}