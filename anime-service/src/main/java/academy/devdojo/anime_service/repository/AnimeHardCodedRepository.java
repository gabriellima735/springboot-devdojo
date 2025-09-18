package academy.devdojo.anime_service.repository;

import academy.devdojo.anime_service.domain.Anime;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AnimeHardCodedRepository {
    private static List<Anime> ANIMES = new ArrayList<>();

    static {
        ANIMES.addAll(List.of(
                new Anime(1L, "Naruto"),
                new Anime(2L, "Boruto"),
                new Anime(3L, "Spy Family"))
        );
    }

    public static List<Anime> findAll() {
        return ANIMES;
    }

    public Optional<Anime> findById(Long id){
        return ANIMES.stream().filter(anime -> anime.getId().equals(id)).findFirst();
    }

    public List<Anime> findByName(String name){
        return ANIMES.stream().filter(anime -> anime.getName().equalsIgnoreCase(name)).toList();
    }

    public Anime save(Anime anime){
        ANIMES.add(anime);
        return anime;
    }

    public void delete(Anime anime){
        ANIMES.remove(anime);
    }

    public void update(Anime anime){
        delete(anime);
        save(anime);
    }

}
