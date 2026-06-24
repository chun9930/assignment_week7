package Repository;

import Domain.Notice;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class NoticeRepositoryImpl implements NoticeRepository {

    private final EntityManager em;

    @Override
    public void save(Notice notice) {
     em.persist(notice);
    }

    @Override
    public Notice findById(Long id) {
        return em.find(Notice.class, id);
    }

    @Override
    public List<Notice> findByGroupId(Long groupId) {
        return em.createQuery("select n from Notice n where n.userGroupMembership.studyGroup.groupId = :groupId", Notice.class)
                .setParameter("groupId", groupId)
                .getResultList();
    }


}
