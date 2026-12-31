// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataphin_public20230630.models;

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
 * {@link HandleApprovalTaskRequest} extends {@link RequestModel}
 *
 * <p>HandleApprovalTaskRequest</p>
 */
public class HandleApprovalTaskRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("HandleCommand")
    @com.aliyun.core.annotation.Validation(required = true)
    private HandleCommand handleCommand;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpTenantId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long opTenantId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpUserId")
    private String opUserId;

    private HandleApprovalTaskRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.handleCommand = builder.handleCommand;
        this.opTenantId = builder.opTenantId;
        this.opUserId = builder.opUserId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static HandleApprovalTaskRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return handleCommand
     */
    public HandleCommand getHandleCommand() {
        return this.handleCommand;
    }

    /**
     * @return opTenantId
     */
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    /**
     * @return opUserId
     */
    public String getOpUserId() {
        return this.opUserId;
    }

    public static final class Builder extends Request.Builder<HandleApprovalTaskRequest, Builder> {
        private String regionId; 
        private HandleCommand handleCommand; 
        private Long opTenantId; 
        private String opUserId; 

        private Builder() {
            super();
        } 

        private Builder(HandleApprovalTaskRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.handleCommand = request.handleCommand;
            this.opTenantId = request.opTenantId;
            this.opUserId = request.opUserId;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The approval task processing request.</p>
         * <p>This parameter is required.</p>
         */
        public Builder handleCommand(HandleCommand handleCommand) {
            String handleCommandShrink = shrink(handleCommand, "HandleCommand", "json");
            this.putBodyParameter("HandleCommand", handleCommandShrink);
            this.handleCommand = handleCommand;
            return this;
        }

        /**
         * <p>The tenant ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        public Builder opTenantId(Long opTenantId) {
            this.putQueryParameter("OpTenantId", opTenantId);
            this.opTenantId = opTenantId;
            return this;
        }

        /**
         * <p>The ID of the operator.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        public Builder opUserId(String opUserId) {
            this.putQueryParameter("OpUserId", opUserId);
            this.opUserId = opUserId;
            return this;
        }

        @Override
        public HandleApprovalTaskRequest build() {
            return new HandleApprovalTaskRequest(this);
        } 

    } 

    /**
     * 
     * {@link HandleApprovalTaskRequest} extends {@link TeaModel}
     *
     * <p>HandleApprovalTaskRequest</p>
     */
    public static class HandleCommand extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Comment")
        @com.aliyun.core.annotation.Validation(required = true)
        private String comment;

        @com.aliyun.core.annotation.NameInMap("FlowId")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long flowId;

        @com.aliyun.core.annotation.NameInMap("Operation")
        @com.aliyun.core.annotation.Validation(required = true)
        private String operation;

        private HandleCommand(Builder builder) {
            this.comment = builder.comment;
            this.flowId = builder.flowId;
            this.operation = builder.operation;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static HandleCommand create() {
            return builder().build();
        }

        /**
         * @return comment
         */
        public String getComment() {
            return this.comment;
        }

        /**
         * @return flowId
         */
        public Long getFlowId() {
            return this.flowId;
        }

        /**
         * @return operation
         */
        public String getOperation() {
            return this.operation;
        }

        public static final class Builder {
            private String comment; 
            private Long flowId; 
            private String operation; 

            private Builder() {
            } 

            private Builder(HandleCommand model) {
                this.comment = model.comment;
                this.flowId = model.flowId;
                this.operation = model.operation;
            } 

            /**
             * <p>The approval comment.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>Approved</p>
             */
            public Builder comment(String comment) {
                this.comment = comment;
                return this;
            }

            /**
             * <p>The ID of the approval flow. This value must be the same as the FlowId returned by GetApprovalTaskDetail.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder flowId(Long flowId) {
                this.flowId = flowId;
                return this;
            }

            /**
             * <p>The processing operation. Valid values: APPROVE and REJECT.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>APPROVE</p>
             */
            public Builder operation(String operation) {
                this.operation = operation;
                return this;
            }

            public HandleCommand build() {
                return new HandleCommand(this);
            } 

        } 

    }
}
