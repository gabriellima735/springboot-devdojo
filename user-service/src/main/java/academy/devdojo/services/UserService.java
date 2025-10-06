package academy.devdojo.services;

import academy.devdojo.domain.User;
import academy.devdojo.exception.NotFoundException;
import academy.devdojo.repository.UserHardCodedRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserHardCodedRepository repository;

    public List<User> findAll(String firstName){
        return firstName == null ? repository.findAll() : repository.findByFristName(firstName);
    }

    public User findByIdOrThrowNotFound(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("User Not Found"));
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
