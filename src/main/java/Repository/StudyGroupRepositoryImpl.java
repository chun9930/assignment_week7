package Repository;

import Domain.StudyGroup;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Subgraph;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class StudyGroupRepositoryImpl implements StudyGroupRepository {

    private final EntityManager em;
    @Override
    public void save(StudyGroup studyGroup) {
        em.persist(studyGroup);
    }
    @Override
    public StudyGroup findById(Long id) {
        return em.find(StudyGroup.class, id);
    }

    @Override
    public List<StudyGroup> findAll() {
        return em.createQuery("select g from StudyGroup g", StudyGroup.class)
                .getResultList();
    }
}
