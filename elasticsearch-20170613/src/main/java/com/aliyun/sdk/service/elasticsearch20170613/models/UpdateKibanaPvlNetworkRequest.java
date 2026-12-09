// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.elasticsearch20170613.models;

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
 * {@link UpdateKibanaPvlNetworkRequest} extends {@link RequestModel}
 *
 * <p>UpdateKibanaPvlNetworkRequest</p>
 */
public class UpdateKibanaPvlNetworkRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("endpointName")
    private String endpointName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("securityGroups")
    private java.util.List<String> securityGroups;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("clientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("pvlId")
    private String pvlId;

    private UpdateKibanaPvlNetworkRequest(Builder builder) {
        super(builder);
        this.instanceId = builder.instanceId;
        this.endpointName = builder.endpointName;
        this.securityGroups = builder.securityGroups;
        this.clientToken = builder.clientToken;
        this.pvlId = builder.pvlId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateKibanaPvlNetworkRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return endpointName
     */
    public String getEndpointName() {
        return this.endpointName;
    }

    /**
     * @return securityGroups
     */
    public java.util.List<String> getSecurityGroups() {
        return this.securityGroups;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return pvlId
     */
    public String getPvlId() {
        return this.pvlId;
    }

    public static final class Builder extends Request.Builder<UpdateKibanaPvlNetworkRequest, Builder> {
        private String instanceId; 
        private String endpointName; 
        private java.util.List<String> securityGroups; 
        private String clientToken; 
        private String pvlId; 

        private Builder() {
            super();
        } 

        private Builder(UpdateKibanaPvlNetworkRequest request) {
            super(request);
            this.instanceId = request.instanceId;
            this.endpointName = request.endpointName;
            this.securityGroups = request.securityGroups;
            this.clientToken = request.clientToken;
            this.pvlId = request.pvlId;
        } 

        /**
         * <p>The instance ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>es-cn-vo93ngti8000a****</p>
         */
        public Builder instanceId(String instanceId) {
            this.putPathParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The endpoint name.</p>
         * 
         * <strong>example:</strong>
         * <p>es-cn-text-kibana</p>
         */
        public Builder endpointName(String endpointName) {
            this.putBodyParameter("endpointName", endpointName);
            this.endpointName = endpointName;
            return this;
        }

        /**
         * <p>The list of security groups.</p>
         */
        public Builder securityGroups(java.util.List<String> securityGroups) {
            this.putBodyParameter("securityGroups", securityGroups);
            this.securityGroups = securityGroups;
            return this;
        }

        /**
         * <p>The client token that is used to ensure the idempotence of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>12345678-1234-4321-8765-123456789abc</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("clientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The Kibana private link ID.</p>
         * 
         * <strong>example:</strong>
         * <p>es-cn-vo93ngti8000a****-kibana-internal-internal</p>
         */
        public Builder pvlId(String pvlId) {
            this.putQueryParameter("pvlId", pvlId);
            this.pvlId = pvlId;
            return this;
        }

        @Override
        public UpdateKibanaPvlNetworkRequest build() {
            return new UpdateKibanaPvlNetworkRequest(this);
        } 

    } 

}
