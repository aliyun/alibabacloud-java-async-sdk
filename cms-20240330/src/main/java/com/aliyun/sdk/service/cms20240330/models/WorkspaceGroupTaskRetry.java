// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link WorkspaceGroupTaskRetry} extends {@link TeaModel}
 *
 * <p>WorkspaceGroupTaskRetry</p>
 */
public class WorkspaceGroupTaskRetry extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("accepted")
    private Boolean accepted;

    @com.aliyun.core.annotation.NameInMap("retryAt")
    private String retryAt;

    @com.aliyun.core.annotation.NameInMap("taskId")
    private String taskId;

    private WorkspaceGroupTaskRetry(Builder builder) {
        this.accepted = builder.accepted;
        this.retryAt = builder.retryAt;
        this.taskId = builder.taskId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static WorkspaceGroupTaskRetry create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accepted
     */
    public Boolean getAccepted() {
        return this.accepted;
    }

    /**
     * @return retryAt
     */
    public String getRetryAt() {
        return this.retryAt;
    }

    /**
     * @return taskId
     */
    public String getTaskId() {
        return this.taskId;
    }

    public static final class Builder {
        private Boolean accepted; 
        private String retryAt; 
        private String taskId; 

        private Builder() {
        } 

        private Builder(WorkspaceGroupTaskRetry model) {
            this.accepted = model.accepted;
            this.retryAt = model.retryAt;
            this.taskId = model.taskId;
        } 

        /**
         * <p>true 表示已提前退避时间或已经到期；仍由 worker 正常认领执行。</p>
         */
        public Builder accepted(Boolean accepted) {
            this.accepted = accepted;
            return this;
        }

        /**
         * <p>数据库记录的 UTC ISO 8601 最早可重试时间。</p>
         */
        public Builder retryAt(String retryAt) {
            this.retryAt = retryAt;
            return this;
        }

        /**
         * <p>被安排重试的当前任务 UUID。</p>
         */
        public Builder taskId(String taskId) {
            this.taskId = taskId;
            return this;
        }

        public WorkspaceGroupTaskRetry build() {
            return new WorkspaceGroupTaskRetry(this);
        } 

    } 

}
