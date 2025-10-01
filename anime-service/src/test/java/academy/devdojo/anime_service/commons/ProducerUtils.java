package academy.devdojo.anime_service.commons;

import academy.devdojo.anime_service.domain.Producer;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Component
public class ProducerUtils {
    public List<Producer> newProducerList() {
        var dateTime = "2025-09-23T16:44:46.7748322";
        var formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSSSSS");
        var localDateTime = LocalDateTime.parse(dateTime, formatter);
        var v1 = Producer.builder().id(1L).name("Mappa").createdAt(localDateTime).build();
        var v2 = Producer.builder().id(2L).name("Kyoto").createdAt(localDateTime).build();
        var v3 = Producer.builder().id(3L).name("mokitoMadHouse").createdAt(localDateTime).build();
        return new ArrayList<>(List.of(v1, v2, v3));
    }

    public static Producer newProducerToSave() {
        return Producer.builder().id(99L).name("Mappa").createdAt(LocalDateTime.now()).build();
    }
}
