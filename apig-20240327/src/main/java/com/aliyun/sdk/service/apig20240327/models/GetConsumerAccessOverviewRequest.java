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
 * {@link GetConsumerAccessOverviewRequest} extends {@link RequestModel}
 *
 * <p>GetConsumerAccessOverviewRequest</p>
 */
public class GetConsumerAccessOverviewRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("consumerId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String consumerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("gatewayId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gatewayId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("includeModelConcurrency")
    private Boolean includeModelConcurrency;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("includeModelRpm")
    private Boolean includeModelRpm;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("includeModelTpm")
    private Boolean includeModelTpm;

    private GetConsumerAccessOverviewRequest(Builder builder) {
        super(builder);
        this.consumerId = builder.consumerId;
        this.gatewayId = builder.gatewayId;
        this.includeModelConcurrency = builder.includeModelConcurrency;
        this.includeModelRpm = builder.includeModelRpm;
        this.includeModelTpm = builder.includeModelTpm;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetConsumerAccessOverviewRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return consumerId
     */
    public String getConsumerId() {
        return this.consumerId;
    }

    /**
     * @return gatewayId
     */
    public String getGatewayId() {
        return this.gatewayId;
    }

    /**
     * @return includeModelConcurrency
     */
    public Boolean getIncludeModelConcurrency() {
        return this.includeModelConcurrency;
    }

    /**
     * @return includeModelRpm
     */
    public Boolean getIncludeModelRpm() {
        return this.includeModelRpm;
    }

    /**
     * @return includeModelTpm
     */
    public Boolean getIncludeModelTpm() {
        return this.includeModelTpm;
    }

    public static final class Builder extends Request.Builder<GetConsumerAccessOverviewRequest, Builder> {
        private String consumerId; 
        private String gatewayId; 
        private Boolean includeModelConcurrency; 
        private Boolean includeModelRpm; 
        private Boolean includeModelTpm; 

        private Builder() {
            super();
        } 

        private Builder(GetConsumerAccessOverviewRequest request) {
            super(request);
            this.consumerId = request.consumerId;
            this.gatewayId = request.gatewayId;
            this.includeModelConcurrency = request.includeModelConcurrency;
            this.includeModelRpm = request.includeModelRpm;
            this.includeModelTpm = request.includeModelTpm;
        } 

        /**
         * <p>The consumer ID. Use the identifier returned by the API operation for creating or querying a consumer.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cs-d00000000000000000000</p>
         */
        public Builder consumerId(String consumerId) {
            this.putPathParameter("consumerId", consumerId);
            this.consumerId = consumerId;
            return this;
        }

        /**
         * <p>The instance ID of the target AI gateway. Quotas and resources are isolated by instance.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-123456</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.putQueryParameter("gatewayId", gatewayId);
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>Specifies whether to query the model concurrency limits. Default value: false. When set to true, modelConcurrencyLimits is returned for dedicated instances.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder includeModelConcurrency(Boolean includeModelConcurrency) {
            this.putQueryParameter("includeModelConcurrency", includeModelConcurrency);
            this.includeModelConcurrency = includeModelConcurrency;
            return this;
        }

        /**
         * <p>Specifies whether to also query the model RPM limits. Default value: false. If set to true, modelRpmLimits is returned for dedicated instances.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder includeModelRpm(Boolean includeModelRpm) {
            this.putQueryParameter("includeModelRpm", includeModelRpm);
            this.includeModelRpm = includeModelRpm;
            return this;
        }

        /**
         * <p>Specifies whether to also query the model TPM limits. Default value: false. If set to true, modelTpmLimits is returned for dedicated instances.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder includeModelTpm(Boolean includeModelTpm) {
            this.putQueryParameter("includeModelTpm", includeModelTpm);
            this.includeModelTpm = includeModelTpm;
            return this;
        }

        @Override
        public GetConsumerAccessOverviewRequest build() {
            return new GetConsumerAccessOverviewRequest(this);
        } 

    } 

}
