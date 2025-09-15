package academy.devdojo.anime_service.controllers;

import academy.devdojo.anime_service.domain.Anime;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;


@RestController
@RequestMapping("v1/animes")
@Slf4j
public class AnimeController {
    @GetMapping
    public List<Anime> listAll(@RequestParam(required = false) String name) {
        var animes = Anime.getAnimes();
        if (name == null) return  animes;
        return animes
                .stream()
                .filter(anime -> anime.getName().equalsIgnoreCase(name))
                .toList();
    }

    @GetMapping("{id}")
    public List<Anime> findById(@PathVariable Long id) {
        var animes = Anime.getAnimes();
        return animes
                .stream()
                .filter(anime -> anime.getId().equals(id))
                .toList();
    }

    @PostMapping
    public Anime save(@RequestBody Anime anime){
        anime.setId(ThreadLocalRandom.current().nextLong(100000));
        Anime.getAnimes().add(anime);
        return anime;
    }

}
