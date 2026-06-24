package Repository;

import Domain.Attendance;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor

public class AttendanceRepositoryImpl implements AttendanceRepository{

    private final EntityManager em;
    @Override
    public void save(Attendance attendance) {
        em.persist(attendance);
    }

    @Override
    public Attendance findById(Long id) {
        return em.find(Attendance.class, id);
    }

    @Override
    public List<Attendance> findByUserId(Long userId) {
        return em.createQuery("select a from Attendance a where a.user.userId = :userId", Attendance.class)
                .setParameter("userId", userId)
                .getResultList();
    }

    @Override
    public List<Attendance> findByScheduleld(Long scheduleId) {
        return em.createQuery("select a from Attendance a where a.schedule.scheduleId = :scheduleId", Attendance.class)
                .setParameter("scheduleId",scheduleId)
                .getResultList();
    }
}
