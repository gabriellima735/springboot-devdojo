package academy.devdojo.anime_service.repository;

import academy.devdojo.anime_service.commons.AnimeUtils;
import academy.devdojo.anime_service.domain.Anime;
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
public class AnimeHardCodedRepositoryTests {
    @InjectMocks
    private AnimeHardCodedRepository repository;
    @InjectMocks
    private AnimeUtils animeUtils;
    @Mock
    private AnimeData animeData;
    private List<Anime> animeList = new ArrayList<>();

    @BeforeEach
    void init(){
        animeList = animeUtils.newAnimeList();
    }

    @Test
    @Order(1)
    @DisplayName("findAll returns all animes")
    void findAll_ReturnsAllAnimes_Sucessesfull() {
        BDDMockito.when(animeData.getAnimes()).thenReturn(animeList);
        var animesFindAll = repository.findAll();
        Assertions.assertThat(animesFindAll).isNotNull().hasSameElementsAs(animeList);
    }

    @Test
    @Order(2)
    @DisplayName("findById returns an imes by id")
    void findById_ReturnsEmpty_Sucessesfull() {
        BDDMockito.when(animeData.getAnimes()).thenReturn(animeList);

        var animesFindById = repository.findById(null);

        Assertions.assertThat(animesFindById).isNotNull().isEmpty();
    }

    @Test
    @Order(3)
    @DisplayName("findById returns animes by id")
    void findById_ReturnsAnimeByid_Sucessesfull() {
        BDDMockito.when(animeData.getAnimes()).thenReturn(animeList);

        var animeExpected = animeList.getFirst();
        var animesFindById = repository.findById(animeExpected.getId());

        Assertions.assertThat(animesFindById).isPresent().contains(animeExpected);
    }

    @Test
    @Order(4)
    @DisplayName("findByName returns animes by name")
    void findByName_ReturnsAnimeByName_Sucessesfull() {
        BDDMockito.when(animeData.getAnimes()).thenReturn(animeList);

        var animeExpected = animeList.getFirst();
        var animesFindById = repository.findByName(animeExpected.getName());

        Assertions.assertThat(animesFindById).hasSize(1).contains(animeExpected);
    }

    @Test
    @Order(5)
    @DisplayName("save returns anime saved")
    void save_ReturnsAnimeSaved_Sucessesfull() {
        BDDMockito.when(animeData.getAnimes()).thenReturn(animeList);

        var animeExpected = Anime.builder().id(99L).name("Boku No Hero").build();
        var animeSave = repository.save(animeExpected);

        Assertions.assertThat(animeSave).isEqualTo(animeExpected).hasNoNullFieldsOrProperties();

        var animeSaveOptional = repository.findById(animeSave.getId());

        Assertions.assertThat(animeSaveOptional).isPresent().contains(animeSave);
    }

    @Test
    @Order(6)
    @DisplayName("delete returns anime deleted")
    void delete_ReturnsAnimeDeleted_Sucessesfull() {
        BDDMockito.when(animeData.getAnimes()).thenReturn(animeList);

        var animeToDelete = animeList.getFirst();
        repository.delete(animeToDelete);

        var animes = repository.findAll();
        Assertions.assertThat(animes).doesNotContain(animeToDelete);
    }

    @Test
    @Order(7)
    @DisplayName("update returns anime updated")
    void upadate_ReturnsAnimeUpdated_Sucessesfull() {
        BDDMockito.when(animeData.getAnimes()).thenReturn(animeList);

        var animeToUpdate = this.animeList.getFirst();
        animeToUpdate.setName("Anipex");

        repository.update(animeToUpdate);

        Assertions.assertThat(this.animeList).contains(animeToUpdate);

        var animeUpdateOptional = repository.findById(animeToUpdate.getId());

        Assertions.assertThat(animeUpdateOptional).isPresent();
        Assertions.assertThat(animeUpdateOptional.get().getName()).isEqualTo(animeToUpdate.getName());
    }

}
