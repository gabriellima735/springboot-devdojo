package academy.devdojo.anime_service.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class ProducerGetResponse {
    private String name;
    private LocalDateTime crestedAt;
}
