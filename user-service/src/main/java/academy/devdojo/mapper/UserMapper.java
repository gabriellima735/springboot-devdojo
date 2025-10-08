package academy.devdojo.mapper;

import academy.devdojo.domain.User;
import academy.devdojo.request.UserPostRequest;
import academy.devdojo.request.UserPutRequest;
import academy.devdojo.response.UserGetResponse;
import academy.devdojo.response.UserPostResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {
    User toUser(UserPostRequest postRequest);

    User toUser(UserPutRequest putRequest);

    UserGetResponse toUserGetResponse(User user);
    UserPostResponse toUserPostResponse(User user);

    List<UserGetResponse> toListUserGetResponse(List<User> user);
}
