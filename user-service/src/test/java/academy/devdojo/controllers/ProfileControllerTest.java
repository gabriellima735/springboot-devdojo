package academy.devdojo.controllers;

import academy.devdojo.commons.FileUtils;
import academy.devdojo.commons.ProfileUtils;
import academy.devdojo.domain.Profile;
import academy.devdojo.repository.ProfileRepository;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.ArgumentMatchers;
import org.mockito.BDDMockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

@WebMvcTest(controllers = ProfileController.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@ComponentScan("academy.devdojo")
class ProfileControllerTest {
    private static final String URL = "/v1/profiles";

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private FileUtils fileUtils;
    @Autowired
    private ProfileUtils profileUtils;

    @MockitoBean
    private ProfileRepository repository;

    private List<Profile> profileList = new ArrayList<>();

    @BeforeEach
    void init(){
        profileList = profileUtils.newProfileList();
    }

    @Test
    @Order(1)
    @DisplayName("GET v1/profiles findAll returs a list")
    void findAll_ReturnsProfileList_WhenSuccessful() throws Exception {
        BDDMockito.when(repository.findAll()).thenReturn(profileList);

        var response = fileUtils.readResourceFile("profile/get-profiles-200.json");

        mockMvc.perform(MockMvcRequestBuilders.get(URL))
                .andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().json((response)));
    }

    @Test
    @Order(2)
    @DisplayName("GET v1/profile?firstName=Alex findAll returns a list with all profiles when firstName exists")
    void findAll_ReturnFoundProfiles_WhenNameIsFound() throws Exception {
        var response = fileUtils.readResourceFile("profile/get-profile-Alex-firstName-200.json");
        var firstName = "Alex";
        var alex = profileList.stream().filter(profile -> profile.getFirstName().equals(firstName)).findFirst().orElse(null);
        BDDMockito.when(repository.findByFirstNameIgnoreCase(firstName)).thenReturn(Collections.singletonList(alex));

        mockMvc.perform(MockMvcRequestBuilders.get(URL).param("firstName", firstName))
                .andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().json(response));
    }

    @Test
    @Order(3)
    @DisplayName("GET v1/profile returns empty list when nothing is not found")
    void findAll_Retur nsEmptyList_WhenNameIsNotFound() throws Exception {
        var response = fileUtils.readResourceFile("profile/get-profile-empty-list-200.json");
        var firstName = "x";

        mockMvc.perform(MockMvcRequestBuilders.get(URL).param("firstName", firstName))
                .andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().json(response));
    }


    @Test
    @Order(6)
    @DisplayName("POST v1/profilees save creates a profile")
    void save_CreatesProfile_WhenSucessful() throws Exception {
        var request = fileUtils.readResourceFile("profile/post-request-profile-200.json");
        var response = fileUtils.readResourceFile("profile/post-response-profile-201.json");
        var profileToSave = ProfileUtils.newProfileToSave();
        BDDMockito.when(repository.save(ArgumentMatchers.any())).thenReturn(profileToSave);

        mockMvc.perform(MockMvcRequestBuilders
                        .post(URL)
                        .content(request)
                        .header("x-api-key", "v1")
                        .contentType(MediaType.APPLICATION_JSON)
                )
                .andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isCreated())
                .andExpect(MockMvcResultMatchers.content().json(response));
    }

    @Test
    @Order(7)
    @DisplayName("PUT v1/profiles update creates a profile")
    void upadate_UpadatesProfile_WhenSucessful() throws Exception {
        var request = fileUtils.readResourceFile("profile/put-request-profile-200.json");
        var id = 1L;
        var foundProfile = profileList.stream().filter(profile -> profile.getId().equals(id)).findFirst();
        BDDMockito.when(repository.findById(id)).thenReturn(foundProfile);

        mockMvc.perform(MockMvcRequestBuilders
                        .put(URL)
                        .content(request)
                        .contentType(MediaType.APPLICATION_JSON)
                )
                .andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isNoContent());
    }

    @Test
    @Order(8)
    @DisplayName("PUT v1/profiles update thows NotFound when profile is not found")
    void upadate_ThrowsNotFound_WhenProfileIsNotFound() throws Exception {
        var request = fileUtils.readResourceFile("profile/put-request-profile-404.json");

        mockMvc.perform(MockMvcRequestBuilders
                        .put(URL)
                        .content(request)
                        .contentType(MediaType.APPLICATION_JSON)
                )
                .andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isNotFound());

    }

    @Test
    @Order(9)
    @DisplayName("DELETE v1/profiles/1 removes an profile")
    void delete_RemoveProfile_WhenSucessful() throws Exception{
        var id = profileList.getFirst().getId();
        var foundProfile = profileList.stream().filter(profile -> profile.getId().equals(id)).findFirst();
        BDDMockito.when(repository.findById(id)).thenReturn(foundProfile);

        mockMvc.perform(MockMvcRequestBuilders.delete(URL + "/{id}", id))
                .andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isNoContent());
    }

    @Test
    @Order(10)
    @DisplayName("DELETE v1/profiles delete thows NotFound when profile is not found")
    void delete_ThrowsNotFound_WhenProfileIsNotFound() throws Exception{
        var response = fileUtils.readResourceFile("profile/delete-profile-by-id-404.json");
        var id = 99L;
        mockMvc.perform(MockMvcRequestBuilders.delete(URL + "/{id}", id))
                .andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isNotFound())
                .andExpect(MockMvcResultMatchers.content().json(response));

    }

    @ParameterizedTest
    @MethodSource("postProfileBadRequestSource")
    @Order(11)
    @DisplayName("POST v1/profiles bad request when fields are invalid")
    void save_ReturnsBadRequest_WhenFieldsAreBlank(String fileName, List<String> errors) throws Exception {
        var request = fileUtils.readResourceFile("profile/%s".formatted(fileName));

        var mvcResult = mockMvc.perform(MockMvcRequestBuilders
                        .post(URL)
                        .content(request)
                        .contentType(MediaType.APPLICATION_JSON)
                )
                .andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isBadRequest())
                .andReturn();

        var resolvedException = mvcResult.getResolvedException();

        Assertions.assertThat(resolvedException).isNotNull();

        Assertions.assertThat(resolvedException.getMessage()).contains(errors);
    }

    private static Stream<Arguments> postProfileBadRequestSource(){
        var allErrors = allRequiredErrors();
        var emailError = allRequiredEmailErrors();

        return Stream.of(
                Arguments.of("post-request-profile-blank-fields-400.json", allErrors),
                Arguments.of("post-request-profile-empty-fields-400.json", allErrors), );
    }

    private static List<String> allRequiredErrors() {
        var nameRequiredError = "The field 'name' is required";
        var descriptionRequiredError = "The field 'description' is required";
        return new ArrayList<>(List.of(nameRequiredError, descriptionRequiredError, emailRequiredError));
    }

}