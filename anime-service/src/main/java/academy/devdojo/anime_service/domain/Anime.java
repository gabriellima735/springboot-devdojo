package academy.devdojo.anime_service.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class Anime {
    private Long id;
    private String name;

    private static List<Anime> animes = new ArrayList<>();

    static {
        animes.addAll(List.of(
            new Anime(1L, "Naruto"),
            new Anime(2L, "Boruto"),
            new Anime(3L, "Spy Family"))
        );
    }

    public static List<Anime> getAnimes() {
        return animes;
    }
}
