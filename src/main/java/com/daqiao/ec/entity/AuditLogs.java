package com.daqiao.ec.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.io.Serializable;
import java.sql.Timestamp;

/**
 * 审计日志表实体类
 * 对应数据库表：public.t_auditlogs
 */
@Entity
@Table(name = "t_auditlogs", schema = "public") // 指定schema为public
public class AuditLogs implements Serializable {

    private static final long serialVersionUID = 1L;

    // 主键字段（logsn）
    @Id
    @Column(name = "logsn", nullable = false)
    private Integer logsn;

    // 终端ID（terminalid）
//    @Column(name = "terminalid", length = 18)
//    private String terminalId;

//    // 用户ID（userid）
//    @Column(name = "userid", length = 32)
//    private String userId;

//    // 操作时间（datetime）
//    @Column(name = "datetime", nullable = false)
//    private Timestamp datetime;

//    // 操作ID（actionid）
//    @Column(name = "actionid", length = 18)
//    private String actionId;

    // 操作结果（result）
    @Column(name = "result", nullable = false, length = 255)
    private String result;

    // 操作内容（content）
    @Column(name = "content", columnDefinition = "TEXT")
    private String content;

    // 无参构造函数（Hibernate 要求必须有）
    public AuditLogs() {
    }

    // Getter 和 Setter 方法
    public Integer getLogsn() {
        return logsn;
    }

    public void setLogsn(Integer logsn) {
        this.logsn = logsn;
    }

//    public String getTerminalId() {
//        return terminalId;
//    }
//
//    public void setTerminalId(String terminalId) {
//        this.terminalId = terminalId;
//    }

//    public String getUserId() {
//        return userId;
//    }
//
//    public void setUserId(String userId) {
//        this.userId = userId;
//    }

//    public Timestamp getDatetime() {
//        return datetime;
//    }
//
//    public void setDatetime(Timestamp datetime) {
//        this.datetime = datetime;
//    }

//    public String getActionId() {
//        return actionId;
//    }
//
//    public void setActionId(String actionId) {
//        this.actionId = actionId;
//    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
