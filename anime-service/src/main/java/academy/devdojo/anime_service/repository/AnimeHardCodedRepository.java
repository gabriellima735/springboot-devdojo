package academy.devdojo.anime_service.repository;

import academy.devdojo.anime_service.domain.Producer;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AnimeHardCodedRepository {
    private static List<Producer> producers = new ArrayList<>();

    static {
        producers.addAll(List.of(
                Producer.builder().id(1L).name("Mappa").createdAt(LocalDateTime.now()).build(),
                Producer.builder().id(2L).name("Kyoto").createdAt(LocalDateTime.now()).build(),
                Producer.builder().id(3L).name("MadHouse").createdAt(LocalDateTime.now()).build())
        );
    }

    public static List<Producer> findAll() {
        return producers;
    }
}
