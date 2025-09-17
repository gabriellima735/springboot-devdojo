package academy.devdojo.anime_service.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AnimePutRequest {
    private Long id;
    private String name;
}
