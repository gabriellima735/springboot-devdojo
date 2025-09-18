package academy.devdojo.anime_service.controllers;

import academy.devdojo.anime_service.domain.Anime;
import academy.devdojo.anime_service.domain.Producer;
import academy.devdojo.anime_service.mapper.AnimeMapper;
import academy.devdojo.anime_service.request.AnimeGetRequest;
import academy.devdojo.anime_service.request.AnimePostRequest;
import academy.devdojo.anime_service.request.AnimePutRequest;
import academy.devdojo.anime_service.response.AnimeGetResponse;
import academy.devdojo.anime_service.response.AnimePostResponse;
import academy.devdojo.anime_service.services.AnimeService;
import lombok.extern.slf4j.Slf4j;
import org.mapstruct.factory.Mappers;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;


@RestController
@RequestMapping("v1/animes")
@Slf4j
public class AnimeController {
    private AnimeService service;

    public AnimeController(){
        this.service = new AnimeService();
    }

    private static final AnimeMapper MAPPER = AnimeMapper.INSTANCE;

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
