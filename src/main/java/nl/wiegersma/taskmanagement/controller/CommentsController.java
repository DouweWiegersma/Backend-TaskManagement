package nl.wiegersma.taskmanagement.controller;

import jakarta.validation.Valid;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import nl.wiegersma.taskmanagement.dto.CommentsRequestDto;
import nl.wiegersma.taskmanagement.dto.CommentsResponseDto;
import nl.wiegersma.taskmanagement.service.CommentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/v1/comment")
@Data
@RequiredArgsConstructor
public class CommentsController {

    private final CommentService commentService;

    @PostMapping
    public ResponseEntity<CommentsResponseDto> createComment(@Valid @RequestBody CommentsRequestDto commentsRequestDto){
        CommentsResponseDto response = commentService.createComment(commentsRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("{id}")
    public ResponseEntity<CommentsResponseDto> getComments(@PathVariable Long id){
        CommentsResponseDto response = commentService.getCommentById(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteComment(@PathVariable Long id) {
        commentService.deleteComment(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
