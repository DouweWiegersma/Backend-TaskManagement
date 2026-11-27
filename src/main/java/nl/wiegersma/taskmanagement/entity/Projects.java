package nl.wiegersma.taskmanagement.entity;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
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
public class Projects {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @OneToMany(mappedBy = "project" , fetch = FetchType.LAZY)
    private List<Tasks> tasks = new ArrayList<>();

    private String name;
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "project_status")
    private TaskStatus project_status;

    @Column(name = "start_Date")
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate startDate;

    @Column(name = "end_Date")
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate endDate;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    @JsonFormat(pattern = "dd-MM-yyyy HH:mm")
    private LocalDateTime created_at;

    @UpdateTimestamp
    @Column(name = "updated_at")

    @JsonFormat(pattern = "dd-MM-yyyy HH:mm")
    private LocalDateTime updated_at;






}
