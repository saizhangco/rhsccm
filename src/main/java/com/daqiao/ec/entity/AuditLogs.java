package com.daqiao.ec.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * 审计日志表实体类
 * 对应数据库表：public.t_auditlogs
 */
@Entity
@Data
@Table(name = "t_auditlogs", schema = "public") // 指定schema为public
public class AuditLogs implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 日志序列号 (serial4 自增主键)
     */
    @Id
    @Column(name = "logsn", nullable = false)
    private Integer logsn;

    /**
     * 终端ID
     */
    @Column(name = "terminal_id", length = 18)
    private String terminalId;

    /**
     * 用户ID
     */
    @Column(name = "user_id", length = 32)
    private String userId;

    /**
     * 操作时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Column(name = "action_time", nullable = false)
    private LocalDateTime actionTime;

    /**
     * 操作ID
     */
    @Column(name = "action_id", length = 18)
    private String actionId;

    /**
     * 操作结果
     */
    @Column(name = "result", nullable = false, length = 255)
    private String result;

    /**
     * 日志内容
     */
    @Column(name = "content", columnDefinition = "text")
    private String content;

    /**
     * 上下文信息 (PostgreSQL jsonb 类型)
     */
//    @Column(name = "context", columnDefinition = "jsonb")
//    private Map<String, Object> context;
}
