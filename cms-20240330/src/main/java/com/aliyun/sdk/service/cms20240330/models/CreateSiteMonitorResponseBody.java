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
 * {@link CreateSiteMonitorResponseBody} extends {@link TeaModel}
 *
 * <p>CreateSiteMonitorResponseBody</p>
 */
public class CreateSiteMonitorResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("taskInfo")
    private TaskInfo taskInfo;

    private CreateSiteMonitorResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.taskInfo = builder.taskInfo;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSiteMonitorResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return taskInfo
     */
    public TaskInfo getTaskInfo() {
        return this.taskInfo;
    }

    public static final class Builder {
        private String requestId; 
        private TaskInfo taskInfo; 

        private Builder() {
        } 

        private Builder(CreateSiteMonitorResponseBody model) {
            this.requestId = model.requestId;
            this.taskInfo = model.taskInfo;
        } 

        /**
         * <p>The request ID of the API call.</p>
         * 
         * <strong>example:</strong>
         * <p>41E1B836-28DF-4732-9F2C-5A68BD11C204</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The information about the site monitoring task created in this request, including the task ID and task name.</p>
         */
        public Builder taskInfo(TaskInfo taskInfo) {
            this.taskInfo = taskInfo;
            return this;
        }

        public CreateSiteMonitorResponseBody build() {
            return new CreateSiteMonitorResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CreateSiteMonitorResponseBody} extends {@link TeaModel}
     *
     * <p>CreateSiteMonitorResponseBody</p>
     */
    public static class TaskInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("taskId")
        private String taskId;

        @com.aliyun.core.annotation.NameInMap("taskName")
        private String taskName;

        private TaskInfo(Builder builder) {
            this.taskId = builder.taskId;
            this.taskName = builder.taskName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TaskInfo create() {
            return builder().build();
        }

        /**
         * @return taskId
         */
        public String getTaskId() {
            return this.taskId;
        }

        /**
         * @return taskName
         */
        public String getTaskName() {
            return this.taskName;
        }

        public static final class Builder {
            private String taskId; 
            private String taskName; 

            private Builder() {
            } 

            private Builder(TaskInfo model) {
                this.taskId = model.taskId;
                this.taskName = model.taskName;
            } 

            /**
             * <p>The ID of the site monitoring task created in this request.</p>
             * 
             * <strong>example:</strong>
             * <p>249383d4-4e16-4c2b-85a7-5ab6d6cd70cb</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            /**
             * <p>The name of the site monitoring task created in this request.</p>
             * 
             * <strong>example:</strong>
             * <p>homepage_probe</p>
             */
            public Builder taskName(String taskName) {
                this.taskName = taskName;
                return this;
            }

            public TaskInfo build() {
                return new TaskInfo(this);
            } 

        } 

    }
}
