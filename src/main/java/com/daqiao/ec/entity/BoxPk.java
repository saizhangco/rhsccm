package com.daqiao.ec.entity;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class BoxPk implements Serializable {

    // 对应数据库 boxid
    @Column(name = "boxid")
    private String boxId;

    // 对应数据库 terminalid
    @Column(name = "terminalid")
    private String terminalId;

    // 必须提供 无参构造
    public BoxPk() {}

    public BoxPk(String boxId, String terminalId) {
        this.boxId = boxId;
        this.terminalId = terminalId;
    }

    // getter & setter
    public String getBoxId() {
        return boxId;
    }

    public void setBoxId(String boxId) {
        this.boxId = boxId;
    }

    public String getTerminalId() {
        return terminalId;
    }

    public void setTerminalId(String terminalId) {
        this.terminalId = terminalId;
    }

    // 重写 equals 和 hashCode（核心，JPA 缓存/查询依赖）
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BoxPk boxPk = (BoxPk) o;
        return Objects.equals(boxId, boxPk.boxId) && Objects.equals(terminalId, boxPk.terminalId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(boxId, terminalId);
    }
}
