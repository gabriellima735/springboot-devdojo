package academy.devdojo.anime_service.domain;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Anime {
    private Long id;
    private String name;

    public Anime(Long id, String name) {
        this.id = id;
        this.name = name;
    }
    public static  List<Anime> getAnimes(){
        return List.of(
                new Anime(1L, "Naruto"),
                new Anime(2L, "Boruto"),
                new Anime(3L, "Spy Family")
        );
    }

}
