// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.polardb20170801.models;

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
 * {@link CreateBatchConsumerRequest} extends {@link RequestModel}
 *
 * <p>CreateBatchConsumerRequest</p>
 */
public class CreateBatchConsumerRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ConsumerGroupId")
    private String consumerGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Count")
    private Integer count;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CreditToken")
    private String creditToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GwClusterId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gwClusterId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    private CreateBatchConsumerRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.consumerGroupId = builder.consumerGroupId;
        this.count = builder.count;
        this.creditToken = builder.creditToken;
        this.description = builder.description;
        this.gwClusterId = builder.gwClusterId;
        this.regionId = builder.regionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateBatchConsumerRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return consumerGroupId
     */
    public String getConsumerGroupId() {
        return this.consumerGroupId;
    }

    /**
     * @return count
     */
    public Integer getCount() {
        return this.count;
    }

    /**
     * @return creditToken
     */
    public String getCreditToken() {
        return this.creditToken;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return gwClusterId
     */
    public String getGwClusterId() {
        return this.gwClusterId;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    public static final class Builder extends Request.Builder<CreateBatchConsumerRequest, Builder> {
        private String clientToken; 
        private String consumerGroupId; 
        private Integer count; 
        private String creditToken; 
        private String description; 
        private String gwClusterId; 
        private String regionId; 

        private Builder() {
            super();
        } 

        private Builder(CreateBatchConsumerRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.consumerGroupId = request.consumerGroupId;
            this.count = request.count;
            this.creditToken = request.creditToken;
            this.description = request.description;
            this.gwClusterId = request.gwClusterId;
            this.regionId = request.regionId;
        } 

        /**
         * <p>The client token that is used to ensure the idempotence of the request and prevent duplicate submissions. You can generate the value on the client side. The value must be unique across different requests, case-sensitive, and up to 64 ASCII characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>6000170000591aed949d0f5********************</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The ID of the consumer group. The default auto-selection logic is currently inactive. You must call DescribeConsumerGroups by specifying GwClusterId and RegionId to obtain the ID and explicitly pass it in the request.</p>
         * 
         * <strong>example:</strong>
         * <p>cg-xxxxxx</p>
         */
        public Builder consumerGroupId(String consumerGroupId) {
            this.putQueryParameter("ConsumerGroupId", consumerGroupId);
            this.consumerGroupId = consumerGroupId;
            return this;
        }

        /**
         * <p>The number of user API keys.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder count(Integer count) {
            this.putQueryParameter("Count", count);
            this.count = count;
            return this;
        }

        /**
         * <p>The redemption credential. The standard path does not support omitting this parameter. You must first call CreateGwConsumerOrder to obtain a CreditToken and then pass it in the request.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;9&quot;</p>
         */
        public Builder creditToken(String creditToken) {
            this.putQueryParameter("CreditToken", creditToken);
            this.creditToken = creditToken;
            return this;
        }

        /**
         * <p>The description prefix of the consumer.</p>
         * 
         * <strong>example:</strong>
         * <p>myapp</p>
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The gateway instance ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>pg-xxxxxxxx</p>
         */
        public Builder gwClusterId(String gwClusterId) {
            this.putQueryParameter("GwClusterId", gwClusterId);
            this.gwClusterId = gwClusterId;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        @Override
        public CreateBatchConsumerRequest build() {
            return new CreateBatchConsumerRequest(this);
        } 

    } 

}
