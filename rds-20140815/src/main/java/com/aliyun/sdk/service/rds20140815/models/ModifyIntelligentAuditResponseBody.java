// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rds20140815.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link ModifyIntelligentAuditResponseBody} extends {@link TeaModel}
 *
 * <p>ModifyIntelligentAuditResponseBody</p>
 */
public class ModifyIntelligentAuditResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AuditRetentionDays")
    private Integer auditRetentionDays;

    @com.aliyun.core.annotation.NameInMap("AuditStatus")
    private String auditStatus;

    @com.aliyun.core.annotation.NameInMap("DBInstanceName")
    private String DBInstanceName;

    @com.aliyun.core.annotation.NameInMap("KeepOldAudit")
    private Boolean keepOldAudit;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TaskId")
    private Long taskId;

    private ModifyIntelligentAuditResponseBody(Builder builder) {
        this.auditRetentionDays = builder.auditRetentionDays;
        this.auditStatus = builder.auditStatus;
        this.DBInstanceName = builder.DBInstanceName;
        this.keepOldAudit = builder.keepOldAudit;
        this.requestId = builder.requestId;
        this.taskId = builder.taskId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyIntelligentAuditResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return auditRetentionDays
     */
    public Integer getAuditRetentionDays() {
        return this.auditRetentionDays;
    }

    /**
     * @return auditStatus
     */
    public String getAuditStatus() {
        return this.auditStatus;
    }

    /**
     * @return DBInstanceName
     */
    public String getDBInstanceName() {
        return this.DBInstanceName;
    }

    /**
     * @return keepOldAudit
     */
    public Boolean getKeepOldAudit() {
        return this.keepOldAudit;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return taskId
     */
    public Long getTaskId() {
        return this.taskId;
    }

    public static final class Builder {
        private Integer auditRetentionDays; 
        private String auditStatus; 
        private String DBInstanceName; 
        private Boolean keepOldAudit; 
        private String requestId; 
        private Long taskId; 

        private Builder() {
        } 

        private Builder(ModifyIntelligentAuditResponseBody model) {
            this.auditRetentionDays = model.auditRetentionDays;
            this.auditStatus = model.auditStatus;
            this.DBInstanceName = model.DBInstanceName;
            this.keepOldAudit = model.keepOldAudit;
            this.requestId = model.requestId;
            this.taskId = model.taskId;
        } 

        /**
         * <p>The number of days for which audit details are retained.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        public Builder auditRetentionDays(Integer auditRetentionDays) {
            this.auditRetentionDays = auditRetentionDays;
            return this;
        }

        /**
         * <p>The status of the SQL analysis task. After the current API operation delivers an asynchronous task, PENDING is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>PENDING</p>
         */
        public Builder auditStatus(String auditStatus) {
            this.auditStatus = auditStatus;
            return this;
        }

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-uf6wjk5xxxxxxx</p>
         */
        public Builder DBInstanceName(String DBInstanceName) {
            this.DBInstanceName = DBInstanceName;
            return this;
        }

        /**
         * <p>Indicates whether the legacy Simple Log Service (SLS) audit log delivery is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder keepOldAudit(Boolean keepOldAudit) {
            this.keepOldAudit = keepOldAudit;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>4C467B38-3910-447D-87BC-AC049166F216</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The task ID.</p>
         * 
         * <strong>example:</strong>
         * <p>99999</p>
         */
        public Builder taskId(Long taskId) {
            this.taskId = taskId;
            return this;
        }

        public ModifyIntelligentAuditResponseBody build() {
            return new ModifyIntelligentAuditResponseBody(this);
        } 

    } 

}
