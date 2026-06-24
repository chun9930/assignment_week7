package Domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@Getter
public class Schedule {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long scheduleId;

    private String title;
    private LocalDate data;
    private String place;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "memberShip_id")
    private UserGroupMembership userGroupMembership;

    public Schedule(String title, String place, UserGroupMembership userGroupMembership){
        this.title = title;
        this.data = LocalDate.now();
        this.place = place;
        this.userGroupMembership = userGroupMembership;
    }
}
