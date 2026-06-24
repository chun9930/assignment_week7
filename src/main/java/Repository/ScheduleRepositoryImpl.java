package Repository;

import Domain.Schedule;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ScheduleRepositoryImpl implements ScheduleRepository{

    private final EntityManager em;
    @Override
    public void save(Schedule schedule) {
        em.persist(schedule);
    }
    @Override
    public Schedule findById(Long id) {
        return em.find(Schedule.class, id);
    }

    @Override
    public List<Schedule> findByGroupId(Long groupId) {
        return em.createQuery("select s from Schedule s where s.UserGroupMembership.studyGroup.groupId = :groupId", Schedule.class)
                .setParameter("groupId", groupId)
                .getResultList();
    }
}
