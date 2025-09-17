package academy.devdojo.anime_service.mapper;

import academy.devdojo.anime_service.domain.Anime;
import academy.devdojo.anime_service.domain.Producer;
import academy.devdojo.anime_service.request.AnimeGetRequest;
import academy.devdojo.anime_service.request.AnimePostRequest;
import academy.devdojo.anime_service.request.AnimePutRequest;
import academy.devdojo.anime_service.request.ProducerPostRequest;
import academy.devdojo.anime_service.response.AnimeGetResponse;
import academy.devdojo.anime_service.response.AnimePostResponse;
import academy.devdojo.anime_service.response.ProducerGetResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface AnimeMapper {
    AnimeMapper INSTANCE = Mappers.getMapper(AnimeMapper.class);

    @Mapping(target = "id", expression = "java(java.util.concurrent.ThreadLocalRandom.current().nextLong(100000))")
    Anime toAnime(AnimePostRequest postRequest);

    Anime toAnime(AnimePutRequest putRequest);

    AnimeGetResponse toAnimeGetResponse(Anime anime);
    AnimePostResponse toAnimePostResponse(Anime anime);

    List<AnimeGetResponse> toListAnimeGetResponse(List<Anime> anime);
}
