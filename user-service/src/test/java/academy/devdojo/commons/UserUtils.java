package academy.devdojo.commons;

import academy.devdojo.domain.User;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class UserUtils {
    public List<User> newUserList() {
        var u1 = User.builder().id(1L).firstName("Alex").lastName("Gustavo").email("alex@gmail.com").build();
        var u2 = User.builder().id(2L).firstName("Ana").lastName("Cristina").email("ana@gmail.com").build();
        var u3 = User.builder().id(3L).firstName("Fabio").lastName("Lino").email("lino@gmail.com").build();
        return new ArrayList<>(List.of(u1, u2, u3));
    }

    public static User newUserToSave() {
        return User.builder().id(99L).firstName("Guilherme").lastName("Silva").email("guilherme@gmail.com").build();
    }
}
