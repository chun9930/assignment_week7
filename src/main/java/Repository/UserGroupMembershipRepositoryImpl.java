package Repository;

import Domain.StudyGroup;
import Domain.User;
import Domain.UserGroupMembership;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class UserGroupMembershipRepositoryImpl implements UserGroupMembershipRepository {

    private final EntityManager em;
    @Override
    public void save(UserGroupMembership userGroupMembership) {
        em.persist(userGroupMembership);
    }

    @Override
    public UserGroupMembership findById(Long id) {
        return em.find(UserGroupMembership.class, id);
    }

    @Override
    public List<StudyGroup> findByUserId(Long userId) {
            return em.createQuery("select m.studyGroup from UserGroupMembership m where m.user.userId = :userId", StudyGroup.class)
                .setParameter("userId", userId)
                .getResultList();
    }

    @Override
    public List<User> findByGroupId(Long groupId) {
        return em.createQuery("select m.user from UserGroupMembership m where m.studyGroup.groupId = :groupId", User.class)
                .setParameter("groupId", groupId)
                .getResultList();

    }
}
