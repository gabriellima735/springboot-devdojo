package academy.devdojo.anime_service.domain;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Producer {
    @EqualsAndHashCode.Include
    private Long id;
    private String name;
    private LocalDateTime createdAt;
    private static List<Producer> producers = new ArrayList<>();

    static {
        producers.addAll(List.of(
             Producer.builder().id(1L).name("Mappa").createdAt(LocalDateTime.now()).build(),
             Producer.builder().id(2L).name("Kyoto").createdAt(LocalDateTime.now()).build(),
             Producer.builder().id(3L).name("MadHouse").createdAt(LocalDateTime.now()).build())
        );
    }

    public static List<Producer> getProducers() {
        return producers;
    }
}
