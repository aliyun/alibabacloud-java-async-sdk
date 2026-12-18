// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.apig20240327.models;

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
 * {@link GatewayNetworkAccessOperation} extends {@link TeaModel}
 *
 * <p>GatewayNetworkAccessOperation</p>
 */
public class GatewayNetworkAccessOperation extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("effectiveNetworkAccessType")
    private String effectiveNetworkAccessType;

    @com.aliyun.core.annotation.NameInMap("endpointSecurityGroupId")
    private String endpointSecurityGroupId;

    @com.aliyun.core.annotation.NameInMap("lastErrorCode")
    private String lastErrorCode;

    @com.aliyun.core.annotation.NameInMap("lastErrorMessage")
    private String lastErrorMessage;

    @com.aliyun.core.annotation.NameInMap("observedAt")
    private String observedAt;

    @com.aliyun.core.annotation.NameInMap("operationId")
    private String operationId;

    @com.aliyun.core.annotation.NameInMap("resourceMayBeCharged")
    private Boolean resourceMayBeCharged;

    @com.aliyun.core.annotation.NameInMap("retryable")
    private Boolean retryable;

    @com.aliyun.core.annotation.NameInMap("sourceNetworkAccessType")
    private String sourceNetworkAccessType;

    @com.aliyun.core.annotation.NameInMap("stage")
    private String stage;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("targetNetworkAccessType")
    private String targetNetworkAccessType;

    private GatewayNetworkAccessOperation(Builder builder) {
        this.effectiveNetworkAccessType = builder.effectiveNetworkAccessType;
        this.endpointSecurityGroupId = builder.endpointSecurityGroupId;
        this.lastErrorCode = builder.lastErrorCode;
        this.lastErrorMessage = builder.lastErrorMessage;
        this.observedAt = builder.observedAt;
        this.operationId = builder.operationId;
        this.resourceMayBeCharged = builder.resourceMayBeCharged;
        this.retryable = builder.retryable;
        this.sourceNetworkAccessType = builder.sourceNetworkAccessType;
        this.stage = builder.stage;
        this.status = builder.status;
        this.targetNetworkAccessType = builder.targetNetworkAccessType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GatewayNetworkAccessOperation create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return effectiveNetworkAccessType
     */
    public String getEffectiveNetworkAccessType() {
        return this.effectiveNetworkAccessType;
    }

    /**
     * @return endpointSecurityGroupId
     */
    public String getEndpointSecurityGroupId() {
        return this.endpointSecurityGroupId;
    }

    /**
     * @return lastErrorCode
     */
    public String getLastErrorCode() {
        return this.lastErrorCode;
    }

    /**
     * @return lastErrorMessage
     */
    public String getLastErrorMessage() {
        return this.lastErrorMessage;
    }

    /**
     * @return observedAt
     */
    public String getObservedAt() {
        return this.observedAt;
    }

    /**
     * @return operationId
     */
    public String getOperationId() {
        return this.operationId;
    }

    /**
     * @return resourceMayBeCharged
     */
    public Boolean getResourceMayBeCharged() {
        return this.resourceMayBeCharged;
    }

    /**
     * @return retryable
     */
    public Boolean getRetryable() {
        return this.retryable;
    }

    /**
     * @return sourceNetworkAccessType
     */
    public String getSourceNetworkAccessType() {
        return this.sourceNetworkAccessType;
    }

    /**
     * @return stage
     */
    public String getStage() {
        return this.stage;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return targetNetworkAccessType
     */
    public String getTargetNetworkAccessType() {
        return this.targetNetworkAccessType;
    }

    public static final class Builder {
        private String effectiveNetworkAccessType; 
        private String endpointSecurityGroupId; 
        private String lastErrorCode; 
        private String lastErrorMessage; 
        private String observedAt; 
        private String operationId; 
        private Boolean resourceMayBeCharged; 
        private Boolean retryable; 
        private String sourceNetworkAccessType; 
        private String stage; 
        private String status; 
        private String targetNetworkAccessType; 

        private Builder() {
        } 

        private Builder(GatewayNetworkAccessOperation model) {
            this.effectiveNetworkAccessType = model.effectiveNetworkAccessType;
            this.endpointSecurityGroupId = model.endpointSecurityGroupId;
            this.lastErrorCode = model.lastErrorCode;
            this.lastErrorMessage = model.lastErrorMessage;
            this.observedAt = model.observedAt;
            this.operationId = model.operationId;
            this.resourceMayBeCharged = model.resourceMayBeCharged;
            this.retryable = model.retryable;
            this.sourceNetworkAccessType = model.sourceNetworkAccessType;
            this.stage = model.stage;
            this.status = model.status;
            this.targetNetworkAccessType = model.targetNetworkAccessType;
        } 

        /**
         * <p>The currently effective mode, distinguished from the target mode being implemented.</p>
         * 
         * <strong>example:</strong>
         * <p>Internet</p>
         */
        public Builder effectiveNetworkAccessType(String effectiveNetworkAccessType) {
            this.effectiveNetworkAccessType = effectiveNetworkAccessType;
            return this;
        }

        /**
         * <p>The private network security group ID fixed for this operation. The original value must be used for recovery operations.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp1abc1234567890****</p>
         */
        public Builder endpointSecurityGroupId(String endpointSecurityGroupId) {
            this.endpointSecurityGroupId = endpointSecurityGroupId;
            return this;
        }

        /**
         * <p>The error code of the most recent operation.</p>
         * 
         * <strong>example:</strong>
         * <p>NetworkAccessNotConverged</p>
         */
        public Builder lastErrorCode(String lastErrorCode) {
            this.lastErrorCode = lastErrorCode;
            return this;
        }

        /**
         * <p>The error details of the most recent operation.</p>
         * 
         * <strong>example:</strong>
         * <p>The network endpoint switchover is not complete. Check the dependencies and retry the original operation</p>
         */
        public Builder lastErrorMessage(String lastErrorMessage) {
            this.lastErrorMessage = lastErrorMessage;
            return this;
        }

        /**
         * <p>The most recent observation time in RFC3339 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-17T07:15:30.123Z</p>
         */
        public Builder observedAt(String observedAt) {
            this.observedAt = observedAt;
            return this;
        }

        /**
         * <p>The ID of the network change operation. Explicit retries must include the original ID.</p>
         * 
         * <strong>example:</strong>
         * <p>b6324124-9abd-4166-845a-332e7730a141</p>
         */
        public Builder operationId(String operationId) {
            this.operationId = operationId;
            return this;
        }

        /**
         * <p>Indicates whether uncleared endpoint resources remain, which may continue to incur charges.</p>
         */
        public Builder resourceMayBeCharged(Boolean resourceMayBeCharged) {
            this.resourceMayBeCharged = resourceMayBeCharged;
            return this;
        }

        /**
         * <p>Specifies whether a retry with the original operation ID and parameters is allowed after a failure.</p>
         */
        public Builder retryable(Boolean retryable) {
            this.retryable = retryable;
            return this;
        }

        /**
         * <p>The effective mode at the start of the operation: Internet, Intranet, or InternetAndIntranet.</p>
         * 
         * <strong>example:</strong>
         * <p>Internet</p>
         */
        public Builder sourceNetworkAccessType(String sourceNetworkAccessType) {
            this.sourceNetworkAccessType = sourceNetworkAccessType;
            return this;
        }

        /**
         * <p>The most recently persisted execution stage.</p>
         * 
         * <strong>example:</strong>
         * <p>Pending</p>
         */
        public Builder stage(String stage) {
            this.stage = stage;
            return this;
        }

        /**
         * <p>The operation status: Processing, Failed, or Succeeded. Only Succeeded indicates that the change is complete.</p>
         * 
         * <strong>example:</strong>
         * <p>Failed</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The target mode for this operation: Internet, Intranet, or InternetAndIntranet.</p>
         * 
         * <strong>example:</strong>
         * <p>InternetAndIntranet</p>
         */
        public Builder targetNetworkAccessType(String targetNetworkAccessType) {
            this.targetNetworkAccessType = targetNetworkAccessType;
            return this;
        }

        public GatewayNetworkAccessOperation build() {
            return new GatewayNetworkAccessOperation(this);
        } 

    } 

}
