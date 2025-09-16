package academy.devdojo.anime_service.controllers;

import academy.devdojo.anime_service.domain.Producer;
import academy.devdojo.anime_service.mapper.ProducerMapper;
import academy.devdojo.anime_service.request.AnimeGetRequest;
import academy.devdojo.anime_service.request.ProducerGetRequest;
import academy.devdojo.anime_service.request.ProducerPostRequest;
import academy.devdojo.anime_service.response.ProducerGetResponse;
import academy.devdojo.anime_service.response.ProducerPostResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;


@RestController
@RequestMapping("v1/producers")
@Slf4j
public class ProducerController {

    private static final ProducerMapper MAPPER = ProducerMapper.INSTANCE;

    @GetMapping
    public ResponseEntity<List<ProducerGetResponse>> listAll(@RequestParam(required = false) ProducerGetRequest producer) {
        var producers = MAPPER.toListProducersGetResponse(Producer.getProducers());
        if (producer == null) return  ResponseEntity.ok().body(producers);
        var producerGetResponse = producers
                .stream()
                .filter(p -> p.getName().equalsIgnoreCase(producer.getName()))
                .toList();

        return ResponseEntity.ok(producerGetResponse);
    }

    @GetMapping("{id}")
    public ResponseEntity<ProducerGetResponse> findById(@PathVariable Long id) {

        var producerById = Producer.getProducers()
                .stream()
                .filter(producer -> producer.getId().equals(id))
                .findFirst()
                .map(MAPPER::toProducerGetResponse)
                .orElse(null);

        return ResponseEntity.ok(producerById);
    }

    @PostMapping
    public ResponseEntity<ProducerPostResponse>
        save(@RequestBody ProducerPostRequest producerPostRequest) {

        var producer = MAPPER.toProducer(producerPostRequest);
        var response = MAPPER.toProducerPostResponse(producer);

        Producer.getProducers().add(producer);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}
