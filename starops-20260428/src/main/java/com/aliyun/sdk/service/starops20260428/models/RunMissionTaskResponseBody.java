// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.starops20260428.models;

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
 * {@link RunMissionTaskResponseBody} extends {@link TeaModel}
 *
 * <p>RunMissionTaskResponseBody</p>
 */
public class RunMissionTaskResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("digitalEmployeeName")
    private String digitalEmployeeName;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("taskId")
    private String taskId;

    @com.aliyun.core.annotation.NameInMap("threadId")
    private String threadId;

    private RunMissionTaskResponseBody(Builder builder) {
        this.digitalEmployeeName = builder.digitalEmployeeName;
        this.requestId = builder.requestId;
        this.taskId = builder.taskId;
        this.threadId = builder.threadId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RunMissionTaskResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return digitalEmployeeName
     */
    public String getDigitalEmployeeName() {
        return this.digitalEmployeeName;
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
    public String getTaskId() {
        return this.taskId;
    }

    /**
     * @return threadId
     */
    public String getThreadId() {
        return this.threadId;
    }

    public static final class Builder {
        private String digitalEmployeeName; 
        private String requestId; 
        private String taskId; 
        private String threadId; 

        private Builder() {
        } 

        private Builder(RunMissionTaskResponseBody model) {
            this.digitalEmployeeName = model.digitalEmployeeName;
            this.requestId = model.requestId;
            this.taskId = model.taskId;
            this.threadId = model.threadId;
        } 

        /**
         * <p>The name of the digital employee that executes the Mission task.</p>
         * 
         * <strong>example:</strong>
         * <p>ops-bot</p>
         */
        public Builder digitalEmployeeName(String digitalEmployeeName) {
            this.digitalEmployeeName = digitalEmployeeName;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>0E5B3C2A-1D4F-4A6B-8C9D-7E1F2A3B4C5D</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The ID of the task created by this run.</p>
         * 
         * <strong>example:</strong>
         * <p>task-20260601080000-001</p>
         */
        public Builder taskId(String taskId) {
            this.taskId = taskId;
            return this;
        }

        /**
         * <p>The ID of the session created by this run.</p>
         * 
         * <strong>example:</strong>
         * <p>thread-1a2b3c4d5e6f</p>
         */
        public Builder threadId(String threadId) {
            this.threadId = threadId;
            return this;
        }

        public RunMissionTaskResponseBody build() {
            return new RunMissionTaskResponseBody(this);
        } 

    } 

}
