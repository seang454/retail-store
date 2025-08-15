package kh.edu.rupp.retailstore.mapper;

import kh.edu.rupp.retailstore.domain.User;
import kh.edu.rupp.retailstore.dto.user.UserCreateRequest;
import kh.edu.rupp.retailstore.dto.user.UserResponse;
import kh.edu.rupp.retailstore.dto.user.UserUpdateRequest;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponse fromUser(User user);

    User toUser(UserCreateRequest userCreateRequest);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateUser(UserUpdateRequest userUpdateRequest, @MappingTarget User user);
}
