package api.lifeplanner.models.entities.modules.usr;

import api.lifeplanner.shared.enums.modules.usr.EnumGroupMemberRole;
import api.lifeplanner.shared.enums.modules.usr.EnumUserStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * Created at: 01/05/2026
 * Author: Vitor Guimarães TI
 * Description: Entity representing the membership of a {@link User} in a {@link Group}, including their role within the group.
 */

@Entity
@Table(
    name = "usr_group_members",
    uniqueConstraints = @UniqueConstraint(columnNames = {"group_id", "user_id"})
)
public class GroupMember {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id", nullable = false)
    private Group group;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EnumGroupMemberRole role = EnumGroupMemberRole.MEMBER;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EnumUserStatus status = EnumUserStatus.ACTIVE;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public GroupMember() { }

    public GroupMember(Group group, User user, EnumGroupMemberRole role) {
        this.group = group;
        this.user = user;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public Group getGroup() {
        return group;
    }

    public void setGroup(Group group) {
        this.group = group;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public EnumGroupMemberRole getRole() {
        return role;
    }

    public void setRole(EnumGroupMemberRole role) {
        this.role = role;
    }

    public EnumUserStatus getStatus() {
        return status;
    }

    public void setStatus(EnumUserStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @PrePersist
    protected void onCreate() {
        if (this.role == null) {
            this.role = EnumGroupMemberRole.MEMBER;
        }
        if (this.status == null) {
            this.status = EnumUserStatus.ACTIVE;
        }
        this.createdAt = LocalDateTime.now();
    }
}
