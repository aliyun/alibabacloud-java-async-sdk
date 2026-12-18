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
 * {@link UpdateNetworkAccessRequest} extends {@link RequestModel}
 *
 * <p>UpdateNetworkAccessRequest</p>
 */
public class UpdateNetworkAccessRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("gatewayId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gatewayId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("endpointSecurityGroupId")
    private String endpointSecurityGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("expectedOperationId")
    private String expectedOperationId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("networkAccessType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String networkAccessType;

    private UpdateNetworkAccessRequest(Builder builder) {
        super(builder);
        this.gatewayId = builder.gatewayId;
        this.endpointSecurityGroupId = builder.endpointSecurityGroupId;
        this.expectedOperationId = builder.expectedOperationId;
        this.networkAccessType = builder.networkAccessType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateNetworkAccessRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return gatewayId
     */
    public String getGatewayId() {
        return this.gatewayId;
    }

    /**
     * @return endpointSecurityGroupId
     */
    public String getEndpointSecurityGroupId() {
        return this.endpointSecurityGroupId;
    }

    /**
     * @return expectedOperationId
     */
    public String getExpectedOperationId() {
        return this.expectedOperationId;
    }

    /**
     * @return networkAccessType
     */
    public String getNetworkAccessType() {
        return this.networkAccessType;
    }

    public static final class Builder extends Request.Builder<UpdateNetworkAccessRequest, Builder> {
        private String gatewayId; 
        private String endpointSecurityGroupId; 
        private String expectedOperationId; 
        private String networkAccessType; 

        private Builder() {
            super();
        } 

        private Builder(UpdateNetworkAccessRequest request) {
            super(request);
            this.gatewayId = request.gatewayId;
            this.endpointSecurityGroupId = request.endpointSecurityGroupId;
            this.expectedOperationId = request.expectedOperationId;
            this.networkAccessType = request.networkAccessType;
        } 

        /**
         * <p>The ID of the gateway.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-xxxx</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.putPathParameter("gatewayId", gatewayId);
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>The ID of the unmanaged security group required when adding a private network endpoint. The security group must belong to the original user VPC. Security groups are not changed for other directions. For explicit retries, use the original operation parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp1abc1234567890****</p>
         */
        public Builder endpointSecurityGroupId(String endpointSecurityGroupId) {
            this.putQueryParameter("endpointSecurityGroupId", endpointSecurityGroupId);
            this.endpointSecurityGroupId = endpointSecurityGroupId;
            return this;
        }

        /**
         * <p>The ID of the original operation for explicit retries. The ID must match the current incomplete operation or the most recently completed operation that has not been overridden by a subsequent operation. The target and security group parameters must be consistent. An overridden old ID returns a conflict.</p>
         * 
         * <strong>example:</strong>
         * <p>b6324124-9abd-4166-845a-332e7730a141</p>
         */
        public Builder expectedOperationId(String expectedOperationId) {
            this.putQueryParameter("expectedOperationId", expectedOperationId);
            this.expectedOperationId = expectedOperationId;
            return this;
        }

        /**
         * <p>The expected network access type after the change. For example, if public network access is added to a private network gateway, set this parameter to private&amp;pubnet. If private network access is removed from a gateway that supports both public and private network access, set this parameter to pubnet.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>private&amp;pubnet</p>
         */
        public Builder networkAccessType(String networkAccessType) {
            this.putQueryParameter("networkAccessType", networkAccessType);
            this.networkAccessType = networkAccessType;
            return this;
        }

        @Override
        public UpdateNetworkAccessRequest build() {
            return new UpdateNetworkAccessRequest(this);
        } 

    } 

}
