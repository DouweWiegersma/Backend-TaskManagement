package nl.wiegersma.taskmanagement.mapper;

import nl.wiegersma.taskmanagement.dto.UserResponseDto;
import nl.wiegersma.taskmanagement.entity.Users;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {


    UserResponseDto toDto(Users users);
}
