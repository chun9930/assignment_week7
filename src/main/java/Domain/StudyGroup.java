package Domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Entity
@NoArgsConstructor // 기본생성자 생성
@Getter //가져오기
public class StudyGroup {
    @Id
    // 객체생성시 값 자동 증가
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long groupId;
    @Column(unique = true)
    private String groupName;
    private LocalDateTime createdAt;

    @Lob //대용량 데이터인 CLOB(문자열),BLOB(이진데이터)데이터와 매핑에 사용하는 어노테이션
    private String description;

    public StudyGroup(String groupName, String description){
        this.groupName = groupName;
        this.description = description;
        this.createdAt = LocalDateTime.now();
    }
}
