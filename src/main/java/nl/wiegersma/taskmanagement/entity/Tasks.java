package nl.wiegersma.taskmanagement.entity;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import nl.wiegersma.taskmanagement.enums.Priority;
import nl.wiegersma.taskmanagement.enums.TaskStatus;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@Entity
@Table(name = "tasks")
public class Tasks {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TaskStatus status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Priority priority;

    private LocalDate dueDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id")
    private Projects project;

    @OneToMany(mappedBy = "task", fetch = FetchType.LAZY)
    private List<Comments> comments = new ArrayList<>();

    @Column(name = "created_by_id")
    private String createdById;

    @Column(name = "assignee_id")
    private String assigneeId;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    @JsonFormat(pattern = "dd-MM-yyyy HH:mm")
    private LocalDateTime created_at;

    @UpdateTimestamp
    @Column(name = "updated_at")
    @JsonFormat(pattern = "dd-MM-yyyy HH:mm")
    private LocalDateTime updated_at;

    @Column(name = "completed_at")
    @JsonFormat(pattern = "dd-MM-yyyy HH:mm")
    private LocalDateTime completedAt;


}
