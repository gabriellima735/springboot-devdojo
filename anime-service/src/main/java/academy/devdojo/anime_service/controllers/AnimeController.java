package academy.devdojo.anime_service.controllers;

import academy.devdojo.anime_service.model.Anime;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;


@RestController
@RequestMapping("v1")
public class AnimeController {
    List<Anime> animes = new ArrayList<>(
            List.of(
                    new Anime("Naruto", 324),
                    new Anime("Boruto", 122),
                    new Anime("Spy Family", 78)
            )
    );

    @GetMapping("animes")
    public List<Anime> getAnimes(){
        return animes;
    }
}
