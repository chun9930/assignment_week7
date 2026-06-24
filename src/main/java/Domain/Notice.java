package Domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@Getter
public class Notice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long noticeId;

    @Column(nullable = false)
    private String title;

    @Lob
    @Column(nullable = false)
    private String content;

    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name ="membership_id", nullable = false)
    private UserGroupMembership userGroupMembership;

    public Notice(String title, String content, UserGroupMembership userGroupMembership){
        this.title = title;
        this.content = content;
        this.createdAt = LocalDateTime.now();
        this.userGroupMembership = userGroupMembership;
    }


}
