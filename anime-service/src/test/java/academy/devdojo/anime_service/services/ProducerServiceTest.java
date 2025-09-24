package academy.devdojo.anime_service.services;

import academy.devdojo.anime_service.domain.Producer;
import academy.devdojo.anime_service.repository.ProducerHardCodedRepository;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static java.util.Collections.emptyList;
import static java.util.Collections.singletonList;

@ExtendWith(MockitoExtension.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ProducerServiceTest {
    @InjectMocks
    private ProducerService service;
    @Mock
    private ProducerHardCodedRepository repository;
    private List<Producer> producerList = new ArrayList<>();

    @BeforeEach
    void init(){
        var v1 = Producer.builder().id(1L).name("Mappa").createdAt(LocalDateTime.now()).build();
        var v2 = Producer.builder().id(2L).name("Kyoto").createdAt(LocalDateTime.now()).build();
        var v3 = Producer.builder().id(3L).name("MadHouse").createdAt(LocalDateTime.now()).build();
        producerList.addAll(List.of(v1, v2, v3));
    }

    @Test
    @Order(1)
    @DisplayName("findAll returns a list with all producers when argument is null")
    void findAll_ReturnsAllProducers_WhenArgumentIsNull(){
        BDDMockito.when(repository.findAll()).thenReturn(producerList);

        var producers = service.findAll(null);
        Assertions.assertThat(producers).isNotNull().hasSameElementsAs(producerList);
    }

    @Test
    @Order(2)
    @DisplayName("findAll returns a list with all producers when name exists")
    void findAllByName_ReturnsFoundProducer_WhenNameIsFound(){
        var producer = producerList.getFirst();
        var expectedProducerFound = singletonList(producer);

        BDDMockito.when(repository.findByName(producer.getName())).thenReturn(singletonList(producer));

        var producersFound = service.findAll(producer.getName());
        Assertions.assertThat(producersFound).containsAll(expectedProducerFound);
    }

    @Test
    @Order(3)
    @DisplayName("findAll returns empty list when name id not found")
    void findAllByName_ReturnsEmptyList_WhenNameIsNotFound(){
        var name = "not found";

        BDDMockito.when(repository.findByName(name)).thenReturn(emptyList());

        var producers = service.findAll(name);
        Assertions.assertThat(producers).isNotNull().isEmpty();
    }

    @Test
    @Order(4)
    @DisplayName("findAllById returns a producer with given id")
    void findById_ReturnsProducersById_WhenSuccessful(){
        var expectedProducer = producerList.getFirst();
        BDDMockito.when(repository.findById(expectedProducer.getId()))
                .thenReturn(Optional.of(expectedProducer));

        var producers = service.findByIdOrThrowNotFound(expectedProducer.getId());
        Assertions.assertThat(producers).isEqualTo(expectedProducer);
    }

    @Test
    @Order(5)
    @DisplayName("findAllById thows ResponseStatusException whan producer is not found")
    void findById_ReturnsProducersById_WhenProducerIsNotFound(){
        var expectedProducer = producerList.getFirst();
        BDDMockito.when(repository.findById(expectedProducer.getId()))
                .thenReturn(Optional.empty());

        Assertions.assertThatException()
                .isThrownBy(
                        () -> service.findByIdOrThrowNotFound(expectedProducer.getId())
                ).isInstanceOf(ResponseStatusException.class);
    }

    @Test
    @Order(6)
    @DisplayName("save creates a producer")
    void save_CreatesProducer_WhenSucessful(){
        var producerToSave = Producer.builder().id(99L).name("MAPPA").createdAt(LocalDateTime.now()).build();
        BDDMockito.when(repository.save(producerToSave)).thenReturn(producerToSave);

        var savedProducer = repository.save(producerToSave);

        Assertions.assertThat(savedProducer).isEqualTo(producerToSave).hasNoNullFieldsOrProperties();
    }

    @Test
    @Order(7)
    @DisplayName("delete creates a producer")
    void delete_RemoveProducer_WhenSucessful(){
        var producerToDelete = producerList.getFirst();
        BDDMockito.when(repository.findById(producerToDelete.getId())).thenReturn(Optional.of(producerToDelete));
        BDDMockito.doNothing().when(repository).delete(producerToDelete);

        Assertions.assertThatNoException().isThrownBy(() -> service.deleteById(producerToDelete.getId()));
    }

    @Test
    @Order(8)
    @DisplayName("delete thows ResponseStatusException when producer is not found")
    void delete_ThrowsResponseStatusException_WhenProducerIsNotFound(){
        var producerToDelete = producerList.getFirst();
        BDDMockito.when(repository.findById(producerToDelete.getId())).thenReturn(Optional.empty());
        Assertions.assertThatException()
                .isThrownBy(
                        () -> service.deleteById(producerToDelete.getId())
                ).isInstanceOf(ResponseStatusException.class);
    }

    @Test
    @Order(9)
    @DisplayName("update creates a producer")
    void upadate_UpadatesProducer_WhenSucessful(){
        var producerToUpdate = producerList.getFirst();
        producerToUpdate.setName("Aniplex");

        BDDMockito.when(repository.findById(producerToUpdate.getId())).thenReturn(Optional.of(producerToUpdate));
        BDDMockito.doNothing().when(repository).update(producerToUpdate);

        Assertions.assertThatNoException().isThrownBy(() -> service.uptade(producerToUpdate));

    }

    @Test
    @Order(10)
    @DisplayName("update thows ResponseStatusException when producer is not found")
    void upadate_ThrowsResponseStatusException_WhenProducerIsNotFound(){
        var producerToUpdate = producerList.getFirst();
        producerToUpdate.setName("Aniplex");

        BDDMockito.when(repository.findById(ArgumentMatchers.anyLong())).thenReturn(Optional.empty());

        Assertions.assertThatException()
                .isThrownBy(() -> service.uptade(producerToUpdate))
                .isInstanceOf(ResponseStatusException.class);

    }

}