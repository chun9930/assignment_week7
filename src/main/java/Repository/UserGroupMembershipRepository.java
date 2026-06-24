package Repository;

import Domain.StudyGroup;
import Domain.User;
import Domain.UserGroupMembership;

import java.util.List;

public interface UserGroupMembershipRepository {
    void save(UserGroupMembership userGroupMembership);
    UserGroupMembership findById(Long id);
    List<StudyGroup> findByUserId(Long userId);
    List<User> findByGroupId(Long groupId);
}
