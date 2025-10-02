package academy.devdojo.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class UserPostResponse {
    private Long id;
    private String fristName;
    private String lastName;
    private String email;
}
