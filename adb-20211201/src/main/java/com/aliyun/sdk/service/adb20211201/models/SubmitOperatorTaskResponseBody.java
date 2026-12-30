// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.adb20211201.models;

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
 * {@link SubmitOperatorTaskResponseBody} extends {@link TeaModel}
 *
 * <p>SubmitOperatorTaskResponseBody</p>
 */
public class SubmitOperatorTaskResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private SubmitOperatorTaskResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitOperatorTaskResponseBody create() {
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

        private Builder(SubmitOperatorTaskResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The response data.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;Success&quot;: true,
         *     &quot;TraceId&quot;: &quot;tr_1a2b3c4d5e6f&quot;,
         *     &quot;TaskId&quot;: &quot;op_9f1c2b3a4d5e6f708192a3b4c5d6e7f8&quot;,
         *     &quot;Operator&quot;: &quot;resize_image&quot;,
         *     &quot;Version&quot;: &quot;v1&quot;,
         *     &quot;Status&quot;: &quot;PENDING&quot;,
         *     &quot;Summary&quot;: {&quot;Total&quot;:2,&quot;Pending&quot;:2,&quot;Running&quot;:0,&quot;Succeeded&quot;:0,&quot;Failed&quot;:0,&quot;Cancelled&quot;:0,&quot;Held&quot;:0},
         *     &quot;Items&quot;: [{&quot;Id&quot;:&quot;item_0&quot;,&quot;Status&quot;:&quot;PENDING&quot;},{&quot;Id&quot;:&quot;item_b&quot;,&quot;Status&quot;:&quot;PENDING&quot;}],
         *     &quot;Usage&quot;: {&quot;ModelCalls&quot;:0,&quot;PromptTokens&quot;:0,&quot;CompletionTokens&quot;:0},
         *     &quot;CreatedAt&quot;: &quot;2026-12-24T11:15:00+08:00&quot;,
         *     &quot;UpdatedAt&quot;: &quot;2026-12-24T11:15:00+08:00&quot;
         *   }</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>1AD222E9-E606-4A42-BF6D-8A4442913CEF</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public SubmitOperatorTaskResponseBody build() {
            return new SubmitOperatorTaskResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SubmitOperatorTaskResponseBody} extends {@link TeaModel}
     *
     * <p>SubmitOperatorTaskResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreatedAt")
        private String createdAt;

        @com.aliyun.core.annotation.NameInMap("Error")
        private Object error;

        @com.aliyun.core.annotation.NameInMap("Items")
        private Object items;

        @com.aliyun.core.annotation.NameInMap("Operator")
        private String operator;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("Success")
        private Boolean success;

        @com.aliyun.core.annotation.NameInMap("Summary")
        private Object summary;

        @com.aliyun.core.annotation.NameInMap("TaskId")
        private String taskId;

        @com.aliyun.core.annotation.NameInMap("TraceId")
        private String traceId;

        @com.aliyun.core.annotation.NameInMap("UpdatedAt")
        private String updatedAt;

        @com.aliyun.core.annotation.NameInMap("Usage")
        private Object usage;

        @com.aliyun.core.annotation.NameInMap("Version")
        private String version;

        private Data(Builder builder) {
            this.createdAt = builder.createdAt;
            this.error = builder.error;
            this.items = builder.items;
            this.operator = builder.operator;
            this.status = builder.status;
            this.success = builder.success;
            this.summary = builder.summary;
            this.taskId = builder.taskId;
            this.traceId = builder.traceId;
            this.updatedAt = builder.updatedAt;
            this.usage = builder.usage;
            this.version = builder.version;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return createdAt
         */
        public String getCreatedAt() {
            return this.createdAt;
        }

        /**
         * @return error
         */
        public Object getError() {
            return this.error;
        }

        /**
         * @return items
         */
        public Object getItems() {
            return this.items;
        }

        /**
         * @return operator
         */
        public String getOperator() {
            return this.operator;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return success
         */
        public Boolean getSuccess() {
            return this.success;
        }

        /**
         * @return summary
         */
        public Object getSummary() {
            return this.summary;
        }

        /**
         * @return taskId
         */
        public String getTaskId() {
            return this.taskId;
        }

        /**
         * @return traceId
         */
        public String getTraceId() {
            return this.traceId;
        }

        /**
         * @return updatedAt
         */
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        /**
         * @return usage
         */
        public Object getUsage() {
            return this.usage;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        public static final class Builder {
            private String createdAt; 
            private Object error; 
            private Object items; 
            private String operator; 
            private String status; 
            private Boolean success; 
            private Object summary; 
            private String taskId; 
            private String traceId; 
            private String updatedAt; 
            private Object usage; 
            private String version; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.createdAt = model.createdAt;
                this.error = model.error;
                this.items = model.items;
                this.operator = model.operator;
                this.status = model.status;
                this.success = model.success;
                this.summary = model.summary;
                this.taskId = model.taskId;
                this.traceId = model.traceId;
                this.updatedAt = model.updatedAt;
                this.usage = model.usage;
                this.version = model.version;
            } 

            /**
             * <p>The time when the task was created. The time is in ISO 8601 format with second precision and in the UTC+8 time zone. It is returned only when the operation is successful.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-22T11:15:00+08:00</p>
             */
            public Builder createdAt(String createdAt) {
                this.createdAt = createdAt;
                return this;
            }

            /**
             * <p>The error message.</p>
             * 
             * <strong>example:</strong>
             * <p>{
             *       &quot;Code&quot;: &quot;OPERATOR_DISABLED&quot;,
             *       &quot;Message&quot;: &quot;operator &quot;render_sensitive_image@v1&quot; is not enabled on the current cluster version&quot;,
             *       &quot;Retryable&quot;: false
             *     }</p>
             */
            public Builder error(Object error) {
                this.error = error;
                return this;
            }

            /**
             * <p>The list data.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;Id&quot;:&quot;item_0&quot;,&quot;Status&quot;:&quot;PENDING&quot;},{&quot;Id&quot;:&quot;item_b&quot;,&quot;Status&quot;:&quot;PENDING&quot;}]</p>
             */
            public Builder items(Object items) {
                this.items = items;
                return this;
            }

            /**
             * <p>The name of the operator accepted for the task. It is returned only when the operation is successful.</p>
             * 
             * <strong>example:</strong>
             * <p>resize_image</p>
             */
            public Builder operator(String operator) {
                this.operator = operator;
                return this;
            }

            /**
             * <p>The aggregated status of the task. PENDING indicates that all items are waiting to be processed. RUNNING indicates that there are still items waiting to be processed or running. SUCCEEDED, FAILED, and CANCELLED indicate that all items are successful, failed, and canceled, respectively. PARTIAL indicates other mixed terminal states. The terminal states are SUCCEEDED, PARTIAL, FAILED, and CANCELLED. The acceptance response is usually PENDING.</p>
             * 
             * <strong>example:</strong>
             * <p>PENDING</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>Indicates whether the business operation is successful. If the value is true, the task snapshot is returned. If the value is false, a business error envelope is returned, and Data only contains Success, TraceId, and Error. The HTTP status code remains 200.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder success(Boolean success) {
                this.success = success;
                return this;
            }

            /**
             * <p>The summary.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;Total&quot;:2,&quot;Pending&quot;:2,&quot;Running&quot;:0,&quot;Succeeded&quot;:0,&quot;Failed&quot;:0,&quot;Cancelled&quot;:0,&quot;Held&quot;:0}</p>
             */
            public Builder summary(Object summary) {
                this.summary = summary;
                return this;
            }

            /**
             * <p>The task ID. The format is an opaque random value of op_ followed by 32 hexadecimal characters (35 characters in total). This ID is used for subsequent progress queries and cancellations. It is returned only when the operation is successful.</p>
             * 
             * <strong>example:</strong>
             * <p>op_9f1c2b3a4d5e6f708192a3b4c5d6e7f8</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            /**
             * <p>The backend Tracing Analysis ID. The format is tr_ followed by 12 hexadecimal characters. It is returned for both successful and failed business operations.</p>
             * 
             * <strong>example:</strong>
             * <p>tr_1a2b3c4d5e6f</p>
             */
            public Builder traceId(String traceId) {
                this.traceId = traceId;
                return this;
            }

            /**
             * <p>The time when the task was last updated. The value is the maximum update time of the task and all items. The time is in ISO 8601 format with second precision and in the UTC+8 time zone. It is returned only when the operation is successful.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-22T11:15:00+08:00</p>
             */
            public Builder updatedAt(String updatedAt) {
                this.updatedAt = updatedAt;
                return this;
            }

            /**
             * <p>The usage statistics.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;ModelCalls&quot;:0,&quot;PromptTokens&quot;:0,&quot;CompletionTokens&quot;:0}</p>
             */
            public Builder usage(Object usage) {
                this.usage = usage;
                return this;
            }

            /**
             * <p>The version of the operator accepted for the task. It is returned only when the operation is successful.</p>
             * 
             * <strong>example:</strong>
             * <p>v1</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
