package academy.devdojo.anime_service.controllers;

import academy.devdojo.anime_service.domain.Anime;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("v1")
@Slf4j
public class AnimeController {

//    @GetMapping("animes")
//    public List<Anime> getAllAnimes(){
//        log.info("LOG ###########" + Thread.currentThread().getName());
//        return animes;
//    }

//    @GetMapping("animes/name")
//    public List<Anime> getAnime(@RequestParam String name){
//        return animes
//                .stream()
//                .filter(anime -> anime.equals(name))
//                .toList();
//    }
//
//    @GetMapping("animes/{id}")
//    public Anime getAnimeById(@PathVariable long id){
//        return animes
//                .stream()
//                .filter(anime -> animes.contains(anime.getId().equals(id)));
//    }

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

}
