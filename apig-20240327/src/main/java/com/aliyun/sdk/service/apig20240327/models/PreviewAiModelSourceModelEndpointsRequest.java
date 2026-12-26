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
 * {@link PreviewAiModelSourceModelEndpointsRequest} extends {@link RequestModel}
 *
 * <p>PreviewAiModelSourceModelEndpointsRequest</p>
 */
public class PreviewAiModelSourceModelEndpointsRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("address")
    private String address;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("gatewayId")
    private String gatewayId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("modelCardIds")
    private java.util.List<String> modelCardIds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("modelNames")
    private java.util.List<String> modelNames;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("modelSourceId")
    private String modelSourceId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("provider")
    private String provider;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("serviceId")
    private String serviceId;

    private PreviewAiModelSourceModelEndpointsRequest(Builder builder) {
        super(builder);
        this.address = builder.address;
        this.gatewayId = builder.gatewayId;
        this.modelCardIds = builder.modelCardIds;
        this.modelNames = builder.modelNames;
        this.modelSourceId = builder.modelSourceId;
        this.provider = builder.provider;
        this.serviceId = builder.serviceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static PreviewAiModelSourceModelEndpointsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return address
     */
    public String getAddress() {
        return this.address;
    }

    /**
     * @return gatewayId
     */
    public String getGatewayId() {
        return this.gatewayId;
    }

    /**
     * @return modelCardIds
     */
    public java.util.List<String> getModelCardIds() {
        return this.modelCardIds;
    }

    /**
     * @return modelNames
     */
    public java.util.List<String> getModelNames() {
        return this.modelNames;
    }

    /**
     * @return modelSourceId
     */
    public String getModelSourceId() {
        return this.modelSourceId;
    }

    /**
     * @return provider
     */
    public String getProvider() {
        return this.provider;
    }

    /**
     * @return serviceId
     */
    public String getServiceId() {
        return this.serviceId;
    }

    public static final class Builder extends Request.Builder<PreviewAiModelSourceModelEndpointsRequest, Builder> {
        private String address; 
        private String gatewayId; 
        private java.util.List<String> modelCardIds; 
        private java.util.List<String> modelNames; 
        private String modelSourceId; 
        private String provider; 
        private String serviceId; 

        private Builder() {
            super();
        } 

        private Builder(PreviewAiModelSourceModelEndpointsRequest request) {
            super(request);
            this.address = request.address;
            this.gatewayId = request.gatewayId;
            this.modelCardIds = request.modelCardIds;
            this.modelNames = request.modelNames;
            this.modelSourceId = request.modelSourceId;
            this.provider = request.provider;
            this.serviceId = request.serviceId;
        } 

        /**
         * <p>The service address in the draft, excluding credentials.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://ark.cn-beijing.volces.com/api/v3">https://ark.cn-beijing.volces.com/api/v3</a></p>
         */
        public Builder address(String address) {
            this.putBodyParameter("address", address);
            this.address = address;
            return this;
        }

        /**
         * <p>The ID of the gateway used by the wizard.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-d00000000000000000000</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.putBodyParameter("gatewayId", gatewayId);
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>The model card IDs for proactive synchronization. Specify either this parameter or model names.</p>
         */
        public Builder modelCardIds(java.util.List<String> modelCardIds) {
            this.putBodyParameter("modelCardIds", modelCardIds);
            this.modelCardIds = modelCardIds;
            return this;
        }

        /**
         * <p>The model names used when creating or appending models. Specify either this parameter or model card IDs.</p>
         */
        public Builder modelNames(java.util.List<String> modelNames) {
            this.putBodyParameter("modelNames", modelNames);
            this.modelNames = modelNames;
            return this;
        }

        /**
         * <p>The ID of the bound model source.</p>
         * 
         * <strong>example:</strong>
         * <p>ms-d00000000000000000000</p>
         */
        public Builder modelSourceId(String modelSourceId) {
            this.putBodyParameter("modelSourceId", modelSourceId);
            this.modelSourceId = modelSourceId;
            return this;
        }

        /**
         * <p>The provider in the draft.</p>
         * 
         * <strong>example:</strong>
         * <p>doubao</p>
         */
        public Builder provider(String provider) {
            this.putBodyParameter("provider", provider);
            this.provider = provider;
            return this;
        }

        /**
         * <p>The ID of the existing service.</p>
         * 
         * <strong>example:</strong>
         * <p>svc-d00000000000000000000</p>
         */
        public Builder serviceId(String serviceId) {
            this.putBodyParameter("serviceId", serviceId);
            this.serviceId = serviceId;
            return this;
        }

        @Override
        public PreviewAiModelSourceModelEndpointsRequest build() {
            return new PreviewAiModelSourceModelEndpointsRequest(this);
        } 

    } 

}
