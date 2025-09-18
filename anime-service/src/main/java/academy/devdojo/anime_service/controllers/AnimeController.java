package academy.devdojo.anime_service.controllers;

import academy.devdojo.anime_service.mapper.AnimeMapper;
import academy.devdojo.anime_service.request.AnimePostRequest;
import academy.devdojo.anime_service.request.AnimePutRequest;
import academy.devdojo.anime_service.response.AnimeGetResponse;
import academy.devdojo.anime_service.response.AnimePostResponse;
import academy.devdojo.anime_service.services.AnimeService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("v1/animes")
public class AnimeController {
    private final AnimeService service;
    private final AnimeMapper MAPPER;

    @GetMapping
    public ResponseEntity<List<AnimeGetResponse>> listAll(@RequestParam(required = false) String name) {

        var animesGetResponse = MAPPER.toListAnimeGetResponse(
                service.findAll(name));

        return ResponseEntity.ok(animesGetResponse);
    }

    @GetMapping("{id}")
    public ResponseEntity<AnimeGetResponse> findById(@PathVariable Long id) {

        var animeGetResponse =
                MAPPER.toAnimeGetResponse(service.findByIdOrThrowNotFound(id));

        return ResponseEntity.ok().body(animeGetResponse);
    }

    @PostMapping
    public ResponseEntity<AnimePostResponse>
        save(@RequestBody AnimePostRequest animePostRequest){

        var anime = MAPPER.toAnime(animePostRequest);
        var response = MAPPER.toAnimePostResponse(
                        service.save(anime));

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {

        service.deleteById(id);

        return ResponseEntity.noContent().build();
    }

    @PutMapping()
    public ResponseEntity<Void> updateById(@RequestBody AnimePutRequest request) {

        service.update(MAPPER.toAnime(request));

        return ResponseEntity.noContent().build();
    }
}
