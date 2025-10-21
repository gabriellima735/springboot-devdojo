package academy.devdojo.services;

import academy.devdojo.commons.UserUtils;
import academy.devdojo.domain.User;
import academy.devdojo.repository.UserRepository;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.BDDMockito;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static java.util.Collections.emptyList;
import static java.util.Collections.singletonList;

@ExtendWith(MockitoExtension.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class UserServiceTest {
    @InjectMocks
    private UserUtils userUtils;
    @InjectMocks
    private UserService service;
    @Mock
    private UserRepository repository;
    private List<User> userList = new ArrayList<>();

    @BeforeEach
    void init(){
        userList = userUtils.newUserList();
    }

    @Test
    @Order(1)
    @DisplayName("findAll returns a list with all users when argument is null")
    void findAll_ReturnsAllUsers_WhenArgumentIsNull(){
        BDDMockito.when(repository.findAll()).thenReturn(userList);

        var users = service.findAll(null);
        Assertions.assertThat(users).isNotNull().hasSameElementsAs(userList);
    }

    @Test
    @Order(2)
    @DisplayName("findAll returns a list with all users when name exists")
    void findAllByName_ReturnsFoundUser_WhenNameIsFound(){
        var user = userList.getFirst();
        var expectedUserFound = singletonList(user);

        BDDMockito.when(repository.findByFirstNameIgnoreCase(user.getFirstName())).thenReturn(singletonList(user));

        var usersFound = service.findAll(user.getFirstName());
        Assertions.assertThat(usersFound).containsAll(expectedUserFound);
    }

    @Test
    @Order(3)
    @DisplayName("findAllByName returns empty list when name id not found")
    void findAllByName_ReturnsEmptyList_WhenNameIsNotFound(){
        var name = "not found";

        BDDMockito.when(repository.findByFirstNameIgnoreCase(name)).thenReturn(emptyList());

        var users = service.findAll(name);
        Assertions.assertThat(users).isNotNull().isEmpty();
    }

    @Test
    @Order(4)
    @DisplayName("findAllById returns a user with given id")
    void findById_ReturnsUsersById_WhenSuccessful(){
        var expectedUser = userList.getFirst();
        BDDMockito.when(repository.findById(expectedUser.getId()))
                .thenReturn(Optional.of(expectedUser));

        var users = service.findByIdOrThrowNotFound(expectedUser.getId());
        Assertions.assertThat(users).isEqualTo(expectedUser);
    }

    @Test
    @Order(5)
    @DisplayName("findAllById thows ResponseStatusException whan user is not found")
    void findById_ReturnsUsersById_WhenUserIsNotFound(){
        var expectedUser = userList.getFirst();
        BDDMockito.when(repository.findById(expectedUser.getId()))
                .thenReturn(Optional.empty());

        Assertions.assertThatException()
                .isThrownBy(
                        () -> service.findByIdOrThrowNotFound(expectedUser.getId())
                ).isInstanceOf(ResponseStatusException.class);
    }

    @Test
    @Order(6)
    @DisplayName("save creates a user")
    void save_CreatesUser_WhenSucessful(){
        var userToSave = userUtils.newUserToSave();

        BDDMockito.when(repository.save(userToSave)).thenReturn(userToSave);

        var savedUser = repository.save(userToSave);

        Assertions.assertThat(savedUser).isEqualTo(userToSave).hasNoNullFieldsOrProperties();
    }

    @Test
    @Order(7)
    @DisplayName("delete creates a user")
    void delete_RemoveUser_WhenSucessful(){
        var userToDelete = userList.getFirst();
        BDDMockito.when(repository.findById(userToDelete.getId())).thenReturn(Optional.of(userToDelete));
        BDDMockito.doNothing().when(repository).delete(userToDelete);

        Assertions.assertThatNoException().isThrownBy(() -> service.deleteById(userToDelete.getId()));
    }

    @Test
    @Order(8)
    @DisplayName("delete thows ResponseStatusException when user is not found")
    void delete_ThrowsResponseStatusException_WhenUserIsNotFound(){
        var userToDelete = userList.getFirst();
        BDDMockito.when(repository.findById(userToDelete.getId())).thenReturn(Optional.empty());
        Assertions.assertThatException()
                .isThrownBy(
                        () -> service.deleteById(userToDelete.getId())
                ).isInstanceOf(ResponseStatusException.class);
    }

    @Test
    @Order(9)
    @DisplayName("update creates a user")
    void upadate_UpadatesUser_WhenSucessful(){
        var userToUpdate = userList.getFirst().withFirstName("Aniplex");
        var email = userToUpdate.getEmail();
        var id = userToUpdate.getId();

        BDDMockito.when(repository.findById(userToUpdate.getId())).thenReturn(Optional.of(userToUpdate));
        BDDMockito.when(repository.findByEmailAndIdNot(email, id)).thenReturn(Optional.empty());
        BDDMockito.when(repository.save(userToUpdate)).thenReturn(userToUpdate);

        Assertions.assertThatNoException().isThrownBy(() -> service.update(userToUpdate));
    }

    @Test
    @Order(10)
    @DisplayName("update thows ResponseStatusException when user is not found")
    void upadate_ThrowsResponseStatusException_WhenUserIsNotFound(){
        var userToUpdate = userList.getFirst();
        userToUpdate.setFirstName("Aniplex");

        BDDMockito.when(repository.findById(ArgumentMatchers.anyLong())).thenReturn(Optional.empty());

        Assertions.assertThatException()
                .isThrownBy(() -> service.update(userToUpdate))
                .isInstanceOf(ResponseStatusException.class);

    }

    @Test
    @Order(11)
    @DisplayName("update thows EmailAlreadyExists when email belongas to another user")
    void upadate_ThrowsEmailAlreadyExistsException_WhenUserIsNotFound(){
        var savedUser = userList.getLast();
        var userToUpdate = userList.getFirst().withEmail(savedUser.getEmail());
        var email = userToUpdate.getEmail();
        var id = userToUpdate.getId();

        BDDMockito.when(repository.findById(userToUpdate.getId())).thenReturn(Optional.of(userToUpdate));
        BDDMockito.when(repository.findByEmailAndIdNot(email, id)).thenReturn(Optional.of(savedUser));

        Assertions.assertThatException()
                .isThrownBy(() -> service.update(userToUpdate))
                .isInstanceOf(ResponseStatusException.class);

    }

    @Test
    @Order(11)
    @DisplayName("update thows EmailAlreadyExists when email exists")
    void upadate_ThrowsEmailAlreadyExistsException_WhenEmailAlreadyExists(){
        var savedUser = userList.getLast();
        var userToSave = userList.getFirst().withEmail(savedUser.getEmail());
        var email = userToSave.getEmail();

        BDDMockito.when(repository.findByEmail(email)).thenReturn(Optional.of(savedUser));

        Assertions.assertThatException()
                .isThrownBy(() -> service.save(userToSave))
                .isInstanceOf(ResponseStatusException.class);

    }

}