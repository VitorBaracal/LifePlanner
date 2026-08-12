package api.lifeplanner.models.entities.modules.sys;

import api.lifeplanner.models.entities.modules.usr.User;
import api.lifeplanner.shared.enums.modules.sys.EnumHttpMethod;
import api.lifeplanner.shared.enums.modules.sys.EnumLogStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * Created at: 21/03/2026
 * Author: Vitor Guimarães TI
 * Description: Entity representing API request logs for auditing and debugging.
 */

@Entity
@Table(name = "sys_logs")
public class Log {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(length = 255)
    private String endpoint;

    @Enumerated(EnumType.STRING)
    @Column(name = "http_method", length = 10, nullable = false)
    private EnumHttpMethod httpMethod;

    @Column(name = "status_code", nullable = false)
    private Integer statusCode;

    @Enumerated(EnumType.STRING)
    @Column(length = 20, nullable = false)
    private EnumLogStatus status;

    @Column(name = "duration_ms", nullable = false)
    private Long durationMs;

    @Column(name = "related_id")
    private Long relatedId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "apikey_prefix", length = 20)
    private String apikeyPrefix;

    @Column(name = "ip_address", length = 45)
    private String ipAddress;

    @Column(name = "error_code", length = 50)
    private String errorCode;

    public Log() { }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
    }

    public EnumHttpMethod getHttpMethod() {
        return httpMethod;
    }

    public void setHttpMethod(EnumHttpMethod httpMethod) {
        this.httpMethod = httpMethod;
    }

    public Integer getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
    }

    public EnumLogStatus getStatus() {
        return status;
    }

    public void setStatus(EnumLogStatus status) {
        this.status = status;
    }

    public Long getDurationMs() {
        return durationMs;
    }

    public void setDurationMs(Long durationMs) {
        this.durationMs = durationMs;
    }

    public Long getRelatedId() {
        return relatedId;
    }

    public void setRelatedId(Long relatedId) {
        this.relatedId = relatedId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getApikeyPrefix() {
        return apikeyPrefix;
    }

    public void setApikeyPrefix(String apikeyPrefix) {
        this.apikeyPrefix = apikeyPrefix;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
