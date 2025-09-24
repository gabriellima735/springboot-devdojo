package academy.devdojo.anime_service.repository;

import academy.devdojo.anime_service.domain.Anime;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@AllArgsConstructor
public class AnimeData {
    private final List<Anime> ANIMES = new ArrayList<>();

    {
        var a1 = Anime.builder().id(1L).name("Naruto").build();
        var a2 = Anime.builder().id(2L).name("Boruto").build();
        var a3 = Anime.builder().id(3L).name("Spy Family").build();
        ANIMES.addAll(List.of(a1, a2, a3));
    }

    public List<Anime> getAnimes() {
        return ANIMES;
    }

}
