package academy.devdojo.anime_service.repository;

import academy.devdojo.anime_service.domain.Producer;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class ProducerData {
    private final List<Producer> PRODUCERS = new ArrayList<>();

    {
        PRODUCERS.addAll(List.of(
                Producer.builder().id(1L).name("Mappa").createdAt(LocalDateTime.now()).build(),
                Producer.builder().id(2L).name("Kyoto").createdAt(LocalDateTime.now()).build(),
                Producer.builder().id(3L).name("MadHouse").createdAt(LocalDateTime.now()).build())
        );
    }

    public List<Producer> getProducers(){
        return PRODUCERS;
    }
}
