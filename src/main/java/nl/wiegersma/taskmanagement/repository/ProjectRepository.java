package nl.wiegersma.taskmanagement.repository;

import nl.wiegersma.taskmanagement.entity.Projects;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectRepository extends JpaRepository<Projects, Long> {
}
