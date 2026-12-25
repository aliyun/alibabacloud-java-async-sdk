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
 * {@link CreateRcaTaskResponseBody} extends {@link TeaModel}
 *
 * <p>CreateRcaTaskResponseBody</p>
 */
public class CreateRcaTaskResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private CreateRcaTaskResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateRcaTaskResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(CreateRcaTaskResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The information about the newly created root cause analysis node, including the node ID, node status, and associated digital employee session information.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>cms_7a81d322643e4eb2a483d29f714dc4b6</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public CreateRcaTaskResponseBody build() {
            return new CreateRcaTaskResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CreateRcaTaskResponseBody} extends {@link TeaModel}
     *
     * <p>CreateRcaTaskResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("conversationName")
        private String conversationName;

        @com.aliyun.core.annotation.NameInMap("createTime")
        private Long createTime;

        @com.aliyun.core.annotation.NameInMap("digitalEmployeeName")
        private String digitalEmployeeName;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("taskId")
        private String taskId;

        @com.aliyun.core.annotation.NameInMap("threadId")
        private String threadId;

        private Data(Builder builder) {
            this.conversationName = builder.conversationName;
            this.createTime = builder.createTime;
            this.digitalEmployeeName = builder.digitalEmployeeName;
            this.status = builder.status;
            this.taskId = builder.taskId;
            this.threadId = builder.threadId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return conversationName
         */
        public String getConversationName() {
            return this.conversationName;
        }

        /**
         * @return createTime
         */
        public Long getCreateTime() {
            return this.createTime;
        }

        /**
         * @return digitalEmployeeName
         */
        public String getDigitalEmployeeName() {
            return this.digitalEmployeeName;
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
         * @return threadId
         */
        public String getThreadId() {
            return this.threadId;
        }

        public static final class Builder {
            private String conversationName; 
            private Long createTime; 
            private String digitalEmployeeName; 
            private String status; 
            private String taskId; 
            private String threadId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.conversationName = model.conversationName;
                this.createTime = model.createTime;
                this.digitalEmployeeName = model.digitalEmployeeName;
                this.status = model.status;
                this.taskId = model.taskId;
                this.threadId = model.threadId;
            } 

            /**
             * <p>The title of the digital employee conversation. This field is populated when the operation retrieves the title.</p>
             * 
             * <strong>example:</strong>
             * <p>Application alert root cause analysis</p>
             */
            public Builder conversationName(String conversationName) {
                this.conversationName = conversationName;
                return this;
            }

            /**
             * <p>The creation time of the task, represented as a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1767225600000</p>
             */
            public Builder createTime(Long createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The name of the digital employee associated with the task, which is the same as <code>digitalEmployeeName</code> in the request.</p>
             * 
             * <strong>example:</strong>
             * <p>apsara-ops</p>
             */
            public Builder digitalEmployeeName(String digitalEmployeeName) {
                this.digitalEmployeeName = digitalEmployeeName;
                return this;
            }

            /**
             * <p>The status of the root cause analysis task. For example, <code>analyzing</code> indicates that the analysis is in progress, and <code>failed</code> indicates that the analysis failed.</p>
             * 
             * <strong>example:</strong>
             * <p>analyzing</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The ID generated by the system for the newly created root cause analysis task.</p>
             * 
             * <strong>example:</strong>
             * <p>bdfd2cad-e0f2-4cc1-9f6c-8a03900d0401</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            /**
             * <p>The ID of the digital employee conversation associated with the task, which is the same as <code>threadId</code> in the request.</p>
             * 
             * <strong>example:</strong>
             * <p>thread-k8m3p2-6r0sq4bv1dz9c</p>
             */
            public Builder threadId(String threadId) {
                this.threadId = threadId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
