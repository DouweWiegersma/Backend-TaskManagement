package nl.wiegersma.taskmanagement.repository;

import nl.wiegersma.taskmanagement.entity.Comments;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CommentRepository extends JpaRepository<Comments, Long> {
    void deleteByTask_Id(Long taskId);
}
