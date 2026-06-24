package Repository;
import Domain.StudyGroup;
import java.util.List;

public interface StudyGroupRepository {
    void save(StudyGroup studyGroup);
    StudyGroup findById(Long id);
    List<StudyGroup> findAll();
}
