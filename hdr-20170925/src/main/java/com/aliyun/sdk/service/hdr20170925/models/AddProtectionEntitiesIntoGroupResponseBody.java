// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hdr20170925.models;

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
 * {@link AddProtectionEntitiesIntoGroupResponseBody} extends {@link TeaModel}
 *
 * <p>AddProtectionEntitiesIntoGroupResponseBody</p>
 */
public class AddProtectionEntitiesIntoGroupResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("EntityIds")
    private String entityIds;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TaskId")
    private String taskId;

    @com.aliyun.core.annotation.NameInMap("TaskType")
    private String taskType;

    private AddProtectionEntitiesIntoGroupResponseBody(Builder builder) {
        this.code = builder.code;
        this.entityIds = builder.entityIds;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.taskId = builder.taskId;
        this.taskType = builder.taskType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AddProtectionEntitiesIntoGroupResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return entityIds
     */
    public String getEntityIds() {
        return this.entityIds;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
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

    /**
     * @return taskId
     */
    public String getTaskId() {
        return this.taskId;
    }

    /**
     * @return taskType
     */
    public String getTaskType() {
        return this.taskType;
    }

    public static final class Builder {
        private String code; 
        private String entityIds; 
        private String message; 
        private String requestId; 
        private Boolean success; 
        private String taskId; 
        private String taskType; 

        private Builder() {
        } 

        private Builder(AddProtectionEntitiesIntoGroupResponseBody model) {
            this.code = model.code;
            this.entityIds = model.entityIds;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
            this.taskId = model.taskId;
            this.taskType = model.taskType;
        } 

        /**
         * <p>The return code. The value is 200 if the call is successful, or a numeric string corresponding to the error code if the call fails.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>Instance IDs of the created protected instances. Separate multiple IDs with commas. The order of instance IDs is the same as that of the InstanceIds request parameter. The protected instances are in the preparing state. You can call the DescribeProtectionEntities operation to query the status convergence.</p>
         * 
         * <strong>example:</strong>
         * <p>pi-0000000000000000001,pi-0000000000000000002</p>
         */
        public Builder entityIds(String entityIds) {
            this.entityIds = entityIds;
            return this;
        }

        /**
         * <p>The return message. The value is successful if the call is successful, or the error description if the call fails.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID. It is generated and passed through by the POP gateway for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>01A20C92-85F8-8883-9741-74FFCEA51C9B</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the call was successful. If the value is false, the gateway maps the error to an API error based on the Code and Message parameters.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The ID of the asynchronous task created by this operation. Adding protected instances is an asynchronous process. You can call the DescribeDrTasks operation to query the task progress.</p>
         * 
         * <strong>example:</strong>
         * <p>t-000kyewg2qg82ywwy28g</p>
         */
        public Builder taskId(String taskId) {
            this.taskId = taskId;
            return this;
        }

        /**
         * <p>The task type, which is consistent with the asynchronous task created by this operation. Examples: BatchAddInstancesIntoEbsGroupTask (asynchronous replication for cloud disks) and BatchAddInstancesIntoCdrGroupTask (continuous replication).</p>
         * 
         * <strong>example:</strong>
         * <p>BatchAddInstancesIntoEbsGroupTask</p>
         */
        public Builder taskType(String taskType) {
            this.taskType = taskType;
            return this;
        }

        public AddProtectionEntitiesIntoGroupResponseBody build() {
            return new AddProtectionEntitiesIntoGroupResponseBody(this);
        } 

    } 

}
