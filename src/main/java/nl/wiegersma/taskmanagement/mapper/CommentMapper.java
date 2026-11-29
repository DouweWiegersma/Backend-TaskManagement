package nl.wiegersma.taskmanagement.mapper;

import nl.wiegersma.taskmanagement.dto.CommentsRequestDto;
import nl.wiegersma.taskmanagement.dto.CommentsResponseDto;
import nl.wiegersma.taskmanagement.entity.Comments;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;


@Mapper(componentModel = "spring")
public interface CommentMapper {

    @Mapping(source = "id", target = "commentId")
    @Mapping(source = "user_id", target = "username")
    @Mapping(source = "created_at", target = "createdAt")
    CommentsResponseDto toDto(Comments comment);

    List<CommentsResponseDto> toDtoList(List<Comments> comments);

    Comments toEntity(CommentsRequestDto commentsRequestDto);
}
