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
 * {@link GenerateSQLCatalogProfilesResponseBody} extends {@link TeaModel}
 *
 * <p>GenerateSQLCatalogProfilesResponseBody</p>
 */
public class GenerateSQLCatalogProfilesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Tasks")
    private java.util.List<Tasks> tasks;

    private GenerateSQLCatalogProfilesResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.tasks = builder.tasks;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GenerateSQLCatalogProfilesResponseBody create() {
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
     * @return tasks
     */
    public java.util.List<Tasks> getTasks() {
        return this.tasks;
    }

    public static final class Builder {
        private String requestId; 
        private java.util.List<Tasks> tasks; 

        private Builder() {
        } 

        private Builder(GenerateSQLCatalogProfilesResponseBody model) {
            this.requestId = model.requestId;
            this.tasks = model.tasks;
        } 

        /**
         * <p>The request ID, which is used for troubleshooting. This is not an asynchronous task ID.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-0000-0000-000000000000</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The asynchronous profile tasks for each template.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;TemplateId&quot;:&quot;t2_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa&quot;,&quot;TaskId&quot;:&quot;00000000-0000-0000-0000-000000000001&quot;,&quot;Status&quot;:&quot;READY&quot;}]</p>
         */
        public Builder tasks(java.util.List<Tasks> tasks) {
            this.tasks = tasks;
            return this;
        }

        public GenerateSQLCatalogProfilesResponseBody build() {
            return new GenerateSQLCatalogProfilesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GenerateSQLCatalogProfilesResponseBody} extends {@link TeaModel}
     *
     * <p>GenerateSQLCatalogProfilesResponseBody</p>
     */
    public static class Tasks extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("TaskId")
        private String taskId;

        @com.aliyun.core.annotation.NameInMap("TemplateId")
        private String templateId;

        private Tasks(Builder builder) {
            this.status = builder.status;
            this.taskId = builder.taskId;
            this.templateId = builder.templateId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tasks create() {
            return builder().build();
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return taskId
         */
        public String getTaskId() {
            return this.taskId;
        }

        /**
         * @return templateId
         */
        public String getTemplateId() {
            return this.templateId;
        }

        public static final class Builder {
            private String status; 
            private String taskId; 
            private String templateId; 

            private Builder() {
            } 

            private Builder(Tasks model) {
                this.status = model.status;
                this.taskId = model.taskId;
                this.templateId = model.templateId;
            } 

            /**
             * <p>The status of the current object. For a profile task, READY indicates that the task is complete, and PENDING or PROCESSING indicates that the task is accepted or in progress. To check the data progress status, you must also refer to CompleteThrough.</p>
             * 
             * <strong>example:</strong>
             * <p>READY</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The asynchronous task identifier. For switch tasks, use DescribeTaskInfo to query the task. For profile tasks, retrieve the status by reading ProfileStatus and ProfileTaskId in the template details.</p>
             * 
             * <strong>example:</strong>
             * <p>00000000-0000-0000-0000-000000000001</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            /**
             * <p>The SQL template identifier. The format is t2_ followed by 64 lowercase hexadecimal characters. It is obtained from the template list of the current instance.</p>
             * 
             * <strong>example:</strong>
             * <p>t2_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa</p>
             */
            public Builder templateId(String templateId) {
                this.templateId = templateId;
                return this;
            }

            public Tasks build() {
                return new Tasks(this);
            } 

        } 

    }
}
