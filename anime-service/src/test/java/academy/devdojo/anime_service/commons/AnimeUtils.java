package academy.devdojo.anime_service.commons;

import academy.devdojo.anime_service.domain.Anime;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class AnimeUtils {
    public List<Anime> newAnimeList() {
        var a1 = Anime.builder().id(1L).name("Akamigakill").build();
        var a2 = Anime.builder().id(2L).name("Nanatsu no taizai").build();
        var a3 = Anime.builder().id(3L).name("Kimetsu no Yaiba").build();
        return new ArrayList<>(List.of(a1, a2, a3));
    }

    public static Anime newAnimeToSave() {
        return Anime.builder().id(99L).name("Akamigakill").build();
    }
}
