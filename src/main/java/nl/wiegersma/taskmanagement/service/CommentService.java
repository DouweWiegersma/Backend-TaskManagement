package nl.wiegersma.taskmanagement.service;
import lombok.RequiredArgsConstructor;
import nl.wiegersma.taskmanagement.dto.CommentsRequestDto;
import nl.wiegersma.taskmanagement.dto.CommentsResponseDto;
import nl.wiegersma.taskmanagement.entity.Comments;
import nl.wiegersma.taskmanagement.entity.Tasks;
import nl.wiegersma.taskmanagement.exceptions.RecordNotFoundException;
import nl.wiegersma.taskmanagement.mapper.CommentMapper;
import nl.wiegersma.taskmanagement.repository.CommentRepository;
import nl.wiegersma.taskmanagement.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Transactional
@RequiredArgsConstructor
@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final CommentMapper commentMapper;
    private final TaskRepository taskRepository;


    public CommentsResponseDto createComment(CommentsRequestDto commentsRequestDto){
        Long taskId = commentsRequestDto.getTask_id();
        Tasks task = taskRepository.findById(taskId).orElseThrow(() -> new RecordNotFoundException("Can't find task with id: " + taskId));
        Comments comment = commentMapper.toEntity(commentsRequestDto);
        comment.setTask(task);
        commentRepository.save(comment);
        return commentMapper.toDto(comment);
    }

    public CommentsResponseDto getCommentById(Long id){
        Comments comment = commentRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("Can't find comment with id: " + id));
        return commentMapper.toDto(comment);
    }

    public void deleteComment(Long id) {
        Comments comment = commentRepository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("Can't find comment with id: " + id));
        commentRepository.delete(comment);
    }
}
