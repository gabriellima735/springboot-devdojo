package academy.devdojo.anime_service.controllers;

import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("v1/heroes")
public class HeroController {
    private static final List<String> HEROES = List.of("Gutz", "kakashi", "Deku");

    @GetMapping
    List<String> listAllHeroes() {
        return HEROES;
    }

    @GetMapping("filter")
    public List<String> lisAllHeroesParam(@RequestParam(required = false) String name) {
        return HEROES.stream().filter(hero -> hero.equalsIgnoreCase(name)).toList();
    }

    @GetMapping("filterList")
    public List<String> lisAllHeroesParamList(@RequestParam(required = false) List<String> names) {
        return HEROES.stream().filter(names::contains).toList();
    }

    @GetMapping("{name}")
    public List<String> findByName(@PathVariable String name) {
        return Collections.singletonList(HEROES
                .stream()
                .filter(hero -> hero.equalsIgnoreCase(name))
                .findFirst()
                .orElse(""));
    }

}