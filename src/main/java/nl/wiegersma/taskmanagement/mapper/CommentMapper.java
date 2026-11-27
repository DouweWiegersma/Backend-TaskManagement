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
    CommentsResponseDto toDto(Comments comment);

    @Mapping(source = "id", target = "commentId")
    List<CommentsResponseDto> toDtoList(List<Comments> comments);

    Comments toEntity(CommentsRequestDto commentsRequestDto);
}
