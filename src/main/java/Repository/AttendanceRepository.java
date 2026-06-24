package Repository;

import Domain.Attendance;

import java.util.List;

public interface AttendanceRepository {
    void save(Attendance attendance);
    Attendance findById(Long id);
    List<Attendance>  findByUserId(Long userId);
    List<Attendance> findByScheduleld(Long scheduleId);
}
