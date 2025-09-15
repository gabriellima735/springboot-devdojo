package academy.devdojo.anime_service.model;

import lombok.Getter;
import lombok.Setter;

import java.beans.ConstructorProperties;

@Getter
@Setter
public class Anime {
    private String name;
    private long episodies;

    public Anime(String name, long episodies) {
        this.name = name;
        this.episodies = episodies;
    }
}
