package academy.devdojo.services;

import academy.devdojo.domain.User;
import academy.devdojo.repository.UserHardCodedRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserHardCodedRepository repository;

    public List<User> findAll(String fristName){
        return fristName == null ? repository.findAll() : repository.findByFristName(fristName);
    }

    public User findByIdOrThrowNotFound(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User Not Found"
                ));
    }

    public User save(User user){
        return repository.save(user);
    }

    public void deleteById(Long id){
        User user = findByIdOrThrowNotFound(id);
        repository.delete(user);
    }

    public void update(User userToUpdate){
        var user = findByIdOrThrowNotFound(userToUpdate.getId());
        deleteById(user.getId());
        repository.update(userToUpdate);
    }
}
