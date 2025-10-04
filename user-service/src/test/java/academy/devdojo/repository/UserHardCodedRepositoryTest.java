package academy.devdojo.repository;

import academy.devdojo.commons.UserUtils;
import academy.devdojo.domain.User;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.BDDMockito;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

@ExtendWith(MockitoExtension.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class UserHardCodedRepositoryTest {
    @InjectMocks
    private UserHardCodedRepository repository;
    @InjectMocks
    private UserUtils userUtils;
    @Mock
    private UserData userData;
    private List<User> userList = new ArrayList<>();

    @BeforeEach
    void init(){
        userList = userUtils.newUserList();
    }

    @Test
    @Order(1)
    @DisplayName("findAll returns all users")
    void findAll_ReturnsAllUsers_Sucessesfull() {
        BDDMockito.when(userData.getUsers()).thenReturn(userList);
        var usersFindAll = repository.findAll();
        Assertions.assertThat(usersFindAll).isNotNull().hasSameElementsAs(userList);
    }

    @Test
    @Order(2)
    @DisplayName("findById returns an imes by id")
    void findById_ReturnsEmpty_Sucessesfull() {
        BDDMockito.when(userData.getUsers()).thenReturn(userList);

        var usersFindById = repository.findById(null);

        Assertions.assertThat(usersFindById).isNotNull().isEmpty();
    }

    @Test
    @Order(3)
    @DisplayName("findById returns users by id")
    void findById_ReturnsUserByid_Sucessesfull() {
        BDDMockito.when(userData.getUsers()).thenReturn(userList);

        var userExpected = userList.getFirst();
        var usersFindById = repository.findById(userExpected.getId());

        Assertions.assertThat(usersFindById).isPresent().contains(userExpected);
    }

    @Test
    @Order(4)
    @DisplayName("findByName returns users by name")
    void findByName_ReturnsUserByName_Sucessesfull() {
        BDDMockito.when(userData.getUsers()).thenReturn(userList);

        var userExpected = userList.getFirst();
        var usersFindById = repository.findByFristName(userExpected.getFirstName());

        Assertions.assertThat(usersFindById).hasSize(1).contains(userExpected);
    }

    @Test
    @Order(5)
    @DisplayName("save returns user saved")
    void save_ReturnsUserSaved_Sucessesfull() {
        BDDMockito.when(userData.getUsers()).thenReturn(userList);

        var userExpected = User.builder().id(99L).firstName("Diogo").lastName("Santos").email("diogo@gmail.com").build();
        var userSave = repository.save(userExpected);

        Assertions.assertThat(userSave).isEqualTo(userExpected).hasNoNullFieldsOrProperties();

        var userSaveOptional = repository.findById(userSave.getId());

        Assertions.assertThat(userSaveOptional).isPresent().contains(userSave);
    }

    @Test
    @Order(6)
    @DisplayName("delete returns user deleted")
    void delete_ReturnsUserDeleted_Sucessesfull() {
        BDDMockito.when(userData.getUsers()).thenReturn(userList);

        var userToDelete = userList.getFirst();
        repository.delete(userToDelete);

        var users = repository.findAll();
        Assertions.assertThat(users).doesNotContain(userToDelete);
    }

    @Test
    @Order(7)
    @DisplayName("update returns user updated")
    void upadate_ReturnsUserUpdated_Sucessesfull() {
        BDDMockito.when(userData.getUsers()).thenReturn(userList);

        var userToUpdate = this.userList.getFirst();
        userToUpdate.setFirstName("Anipex");

        repository.update(userToUpdate);

        Assertions.assertThat(this.userList).contains(userToUpdate);

        var userUpdateOptional = repository.findById(userToUpdate.getId());

        Assertions.assertThat(userUpdateOptional).isPresent();
        Assertions.assertThat(userUpdateOptional.get().getFirstName()).isEqualTo(userToUpdate.getFirstName());
    }

}
