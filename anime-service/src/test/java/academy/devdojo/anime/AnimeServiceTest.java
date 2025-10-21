package academy.devdojo.anime;

import academy.devdojo.commons.AnimeUtils;
import academy.devdojo.domain.Anime;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.BDDMockito;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static java.util.Collections.emptyList;
import static java.util.Collections.singletonList;

@ExtendWith(MockitoExtension.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class AnimeServiceTest {
    @InjectMocks
    private AnimeUtils animeUtils;
    @InjectMocks
    private AnimeService service;
    @Mock
    private AnimeRepository repository;
    private List<Anime> animeList = new ArrayList<>();

    @BeforeEach
    void init(){
        animeList = animeUtils.newAnimeList();
    }

    @Test
    @Order(1)
    @DisplayName("findAll returns a list with all animes when argument is null")
    void findAll_ReturnsAllAnimes_WhenArgumentIsNull(){
        BDDMockito.when(repository.findAll()).thenReturn(animeList);

        var animes = service.findAll(null);

        Assertions.assertThat(animes).isNotNull().hasSameElementsAs(animeList);
    }

    @Test
    @Order(1)
    @DisplayName("findAllPaginated returns a paginated list of animes")
    void findAllPaginated_ReturnsPaginatedAnimes_WhenSuccescful() throws Exception {
        var pageRequest = PageRequest.of(0, animeList.size());
        var pageAnime = new PageImpl<Anime>(animeList, pageRequest, 1);

        BDDMockito.when(repository.findAll(BDDMockito.any(Pageable.class))).thenReturn(pageAnime);

        var animesFound = service.findAllPaginated(pageRequest);

        Assertions.assertThat(animesFound).isNotNull().hasSameElementsAs(animeList);
    }

    @Test
    @Order(2)
    @DisplayName("findAll returns a list with all animes when name exists")
    void findAllByName_ReturnsFoundAnime_WhenNameIsFound(){
        var anime = animeList.getFirst();
        var expectedAnimeFound = singletonList(anime);

        BDDMockito.when(repository.findByName(anime.getName())).thenReturn(singletonList(anime));

        var animesFound = service.findAll(anime.getName());

        Assertions.assertThat(animesFound).containsAll(expectedAnimeFound);
    }

    @Test
    @Order(3)
    @DisplayName("findAllByName returns empty list when name id not found")
    void findAllByName_ReturnsEmptyList_WhenNameIsNotFound(){
        var name = "not found";

        BDDMockito.when(repository.findByName(name)).thenReturn(emptyList());

        var animes = service.findAll(name);

        Assertions.assertThat(animes).isNotNull().isEmpty();
    }

    @Test
    @Order(4)
    @DisplayName("findAllById returns a anime with given id")
    void findById_ReturnsAnimesById_WhenSuccessful(){
        var expectedAnime = animeList.getFirst();

        BDDMockito.when(repository.findById(expectedAnime.getId()))
                .thenReturn(Optional.of(expectedAnime));

        var animes = service.findByIdOrThrowNotFound(expectedAnime.getId());

        Assertions.assertThat(animes).isEqualTo(expectedAnime);
    }

    @Test
    @Order(5)
    @DisplayName("findAllById thows ResponseStatusException whan anime is not found")
    void findById_ReturnsAnimesById_WhenAnimeIsNotFound(){
        var expectedAnime = animeList.getFirst();

        BDDMockito.when(repository.findById(expectedAnime.getId())).thenReturn(Optional.empty());

        Assertions.assertThatException()
                .isThrownBy(
                        () -> service.findByIdOrThrowNotFound(expectedAnime.getId())
                ).isInstanceOf(ResponseStatusException.class);
    }

    @Test
    @Order(6)
    @DisplayName("save creates a anime")
    void save_CreatesAnime_WhenSucessful(){
        var animeToSave = animeUtils.newAnimeToSave();

        BDDMockito.when(repository.save(animeToSave)).thenReturn(animeToSave);

        var savedAnime = repository.save(animeToSave);

        Assertions.assertThat(savedAnime).isEqualTo(animeToSave).hasNoNullFieldsOrProperties();
    }

    @Test
    @Order(7)
    @DisplayName("delete creates a anime")
    void delete_RemoveAnime_WhenSucessful(){
        var animeToDelete = animeList.getFirst();

        BDDMockito.when(repository.findById(animeToDelete.getId())).thenReturn(Optional.of(animeToDelete));
        BDDMockito.doNothing().when(repository).delete(animeToDelete);

        Assertions.assertThatNoException().isThrownBy(() -> service.deleteById(animeToDelete.getId()));
    }

    @Test
    @Order(8)
    @DisplayName("delete thows ResponseStatusException when anime is not found")
    void delete_ThrowsResponseStatusException_WhenAnimeIsNotFound(){
        var animeToDelete = animeList.getFirst();

        BDDMockito.when(repository.findById(animeToDelete.getId())).thenReturn(Optional.empty());

        Assertions.assertThatException()
                .isThrownBy(
                        () -> service.deleteById(animeToDelete.getId())
                ).isInstanceOf(ResponseStatusException.class);
    }

    @Test
    @Order(9)
    @DisplayName("update creates a anime")
    void upadate_UpadatesAnime_WhenSucessful(){
        var animeToUpdate = animeList.getFirst();
        animeToUpdate.setName("Aniplex");

        BDDMockito.when(repository.findById(animeToUpdate.getId())).thenReturn(Optional.of(animeToUpdate));
        BDDMockito.when(repository.save(animeToUpdate)).thenReturn(animeToUpdate);

        Assertions.assertThatNoException().isThrownBy(() -> service.update(animeToUpdate));
    }

    @Test
    @Order(10)
    @DisplayName("update thows ResponseStatusException when anime is not found")
    void upadate_ThrowsResponseStatusException_WhenAnimeIsNotFound(){
        var animeToUpdate = animeList.getFirst();
        animeToUpdate.setName("Aniplex");

        BDDMockito.when(repository.findById(ArgumentMatchers.anyLong())).thenReturn(Optional.empty());

        Assertions.assertThatException()
                .isThrownBy(() -> service.update(animeToUpdate))
                .isInstanceOf(ResponseStatusException.class);
    }

}