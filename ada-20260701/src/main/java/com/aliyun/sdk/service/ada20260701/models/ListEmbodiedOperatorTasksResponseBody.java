// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ada20260701.models;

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
 * {@link ListEmbodiedOperatorTasksResponseBody} extends {@link TeaModel}
 *
 * <p>ListEmbodiedOperatorTasksResponseBody</p>
 */
public class ListEmbodiedOperatorTasksResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Items")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean success;

    private ListEmbodiedOperatorTasksResponseBody(Builder builder) {
        this.items = builder.items;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListEmbodiedOperatorTasksResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return items
     */
    public java.util.List<Items> getItems() {
        return this.items;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private java.util.List<Items> items; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(ListEmbodiedOperatorTasksResponseBody model) {
            this.items = model.items;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The list of task summaries that match the filter conditions for the current tenant. For specific fields, refer to the additional response parameter descriptions.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;TaskId&quot;:&quot;opt_0123456789abcdef0123456789abcdef&quot;,&quot;Name&quot;:&quot;qc-demo-task&quot;,&quot;OperatorId&quot;:&quot;embodied_precheck_mc&quot;,&quot;ResolvedVersion&quot;:&quot;v1.0.0&quot;,&quot;State&quot;:&quot;succeeded&quot;,&quot;CancelRequested&quot;:false,&quot;CreatedAt&quot;:1797590000000,&quot;UpdatedAt&quot;:1797590120000,&quot;ResultStatus&quot;:&quot;available&quot;,&quot;ErrorCode&quot;:null}]</p>
         */
        public Builder items(java.util.List<Items> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>The actual page size used for the current page. Valid values: <code>1</code> to <code>100</code>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token for the next page. The value is <code>null</code> if the current page is the last page.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJvZmZzZXQiOjIwfQ==</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID, which is used for Tracing Analysis and troubleshooting.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Specifies whether the operation is successful. A value of <code>true</code> indicates success. If the operation fails, an error response is returned.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public ListEmbodiedOperatorTasksResponseBody build() {
            return new ListEmbodiedOperatorTasksResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListEmbodiedOperatorTasksResponseBody} extends {@link TeaModel}
     *
     * <p>ListEmbodiedOperatorTasksResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CancelRequested")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean cancelRequested;

        @com.aliyun.core.annotation.NameInMap("CreatedAt")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long createdAt;

        @com.aliyun.core.annotation.NameInMap("ErrorCode")
        private String errorCode;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("OperatorId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String operatorId;

        @com.aliyun.core.annotation.NameInMap("ResolvedVersion")
        @com.aliyun.core.annotation.Validation(required = true)
        private String resolvedVersion;

        @com.aliyun.core.annotation.NameInMap("ResultStatus")
        @com.aliyun.core.annotation.Validation(required = true)
        private String resultStatus;

        @com.aliyun.core.annotation.NameInMap("State")
        @com.aliyun.core.annotation.Validation(required = true)
        private String state;

        @com.aliyun.core.annotation.NameInMap("TaskId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String taskId;

        @com.aliyun.core.annotation.NameInMap("UpdatedAt")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long updatedAt;

        private Items(Builder builder) {
            this.cancelRequested = builder.cancelRequested;
            this.createdAt = builder.createdAt;
            this.errorCode = builder.errorCode;
            this.name = builder.name;
            this.operatorId = builder.operatorId;
            this.resolvedVersion = builder.resolvedVersion;
            this.resultStatus = builder.resultStatus;
            this.state = builder.state;
            this.taskId = builder.taskId;
            this.updatedAt = builder.updatedAt;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return cancelRequested
         */
        public Boolean getCancelRequested() {
            return this.cancelRequested;
        }

        /**
         * @return createdAt
         */
        public Long getCreatedAt() {
            return this.createdAt;
        }

        /**
         * @return errorCode
         */
        public String getErrorCode() {
            return this.errorCode;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return operatorId
         */
        public String getOperatorId() {
            return this.operatorId;
        }

        /**
         * @return resolvedVersion
         */
        public String getResolvedVersion() {
            return this.resolvedVersion;
        }

        /**
         * @return resultStatus
         */
        public String getResultStatus() {
            return this.resultStatus;
        }

        /**
         * @return state
         */
        public String getState() {
            return this.state;
        }

        /**
         * @return taskId
         */
        public String getTaskId() {
            return this.taskId;
        }

        /**
         * @return updatedAt
         */
        public Long getUpdatedAt() {
            return this.updatedAt;
        }

        public static final class Builder {
            private Boolean cancelRequested; 
            private Long createdAt; 
            private String errorCode; 
            private String name; 
            private String operatorId; 
            private String resolvedVersion; 
            private String resultStatus; 
            private String state; 
            private String taskId; 
            private Long updatedAt; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.cancelRequested = model.cancelRequested;
                this.createdAt = model.createdAt;
                this.errorCode = model.errorCode;
                this.name = model.name;
                this.operatorId = model.operatorId;
                this.resolvedVersion = model.resolvedVersion;
                this.resultStatus = model.resultStatus;
                this.state = model.state;
                this.taskId = model.taskId;
                this.updatedAt = model.updatedAt;
            } 

            /**
             * <p>Indicates whether a cancellation request has been accepted. A value of <code>true</code> does not mean that the remote execution has stopped.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder cancelRequested(Boolean cancelRequested) {
                this.cancelRequested = cancelRequested;
                return this;
            }

            /**
             * <p>The acceptance time of the task. The value is a UNIX timestamp in milliseconds.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1797590000000</p>
             */
            public Builder createdAt(Long createdAt) {
                this.createdAt = createdAt;
                return this;
            }

            /**
             * <p>The public error code for the task failure reason. The value is <code>null</code> if no task error occurs.</p>
             * 
             * <strong>example:</strong>
             * <p>TaskTimeout</p>
             */
            public Builder errorCode(String errorCode) {
                this.errorCode = errorCode;
                return this;
            }

            /**
             * <p>The display name of the task. If Name is not specified during creation, TaskId is returned.</p>
             * 
             * <strong>example:</strong>
             * <p>qc-demo-task</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The unique identifier of the operator used by the task.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>embodied_precheck_mc</p>
             */
            public Builder operatorId(String operatorId) {
                this.operatorId = operatorId;
                return this;
            }

            /**
             * <p>The operator version fixed at the time of acceptance.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>v1.0.0</p>
             */
            public Builder resolvedVersion(String resolvedVersion) {
                this.resolvedVersion = resolvedVersion;
                return this;
            }

            /**
             * <p>The readiness status of the artifact, which is independent of the execution status. Valid values: <code>pending</code> (waiting for results), <code>available</code> (readable), <code>unavailable</code> (no available artifacts), and <code>failed</code> (archiving failed).</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>available</p>
             */
            public Builder resultStatus(String resultStatus) {
                this.resultStatus = resultStatus;
                return this;
            }

            /**
             * <p>The execution status of the task. Valid values: <code>accepted</code>, <code>submitting</code>, <code>queued</code>, <code>running</code>, <code>cancelling</code>, <code>succeeded</code>, <code>failed</code>, <code>cancelled</code>, and <code>unknown</code>.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>succeeded</p>
             */
            public Builder state(String state) {
                this.state = state;
                return this;
            }

            /**
             * <p>The unique identifier of the task. The format is <code>opt_</code> followed by 32 lowercase hexadecimal characters.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>opt_0123456789abcdef0123456789abcdef</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            /**
             * <p>The last update time of the task status. The value is a UNIX timestamp in milliseconds.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1797590120000</p>
             */
            public Builder updatedAt(Long updatedAt) {
                this.updatedAt = updatedAt;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
}
