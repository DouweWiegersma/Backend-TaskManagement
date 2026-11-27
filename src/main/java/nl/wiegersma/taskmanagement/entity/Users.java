package nl.wiegersma.taskmanagement.entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import lombok.Getter;
import lombok.Setter;


@Entity
@Getter
@Setter
@Table(name = "users")
public class Users {

    @Id
    private String sub;
    @Column(name = "user_name")
    private String userName;
    @Email
    @Column(name = "e_mail")
    private String eMail;

}
