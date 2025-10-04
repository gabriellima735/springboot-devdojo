package academy.devdojo.repository;

import academy.devdojo.domain.User;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@AllArgsConstructor
public class UserData {
    private final List<User> USER = new ArrayList<>();

    {
        var u1 = User.builder().id(1L).firstName("Diego").lastName("Bezerra").email("diego@gmail.com").build();
        var u2 = User.builder().id(2L).firstName("Arthur").lastName("Lima").email("arthur@gmail.com").build();
        var u3 = User.builder().id(3L).firstName("Rafaella").lastName("Alcantara").email("reafaella@gmail.com").build();
        USER.addAll(List.of(u1, u2, u3));
    }

    public List<User> getUsers() {
        return USER;
    }

}
