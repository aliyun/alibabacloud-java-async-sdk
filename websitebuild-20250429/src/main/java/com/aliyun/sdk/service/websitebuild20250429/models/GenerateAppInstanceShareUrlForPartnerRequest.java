// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.websitebuild20250429.models;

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
 * {@link GenerateAppInstanceShareUrlForPartnerRequest} extends {@link RequestModel}
 *
 * <p>GenerateAppInstanceShareUrlForPartnerRequest</p>
 */
public class GenerateAppInstanceShareUrlForPartnerRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String bizId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PublishOrderId")
    private Long publishOrderId;

    private GenerateAppInstanceShareUrlForPartnerRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.bizId = builder.bizId;
        this.publishOrderId = builder.publishOrderId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GenerateAppInstanceShareUrlForPartnerRequest create() {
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
     * @return bizId
     */
    public String getBizId() {
        return this.bizId;
    }

    /**
     * @return publishOrderId
     */
    public Long getPublishOrderId() {
        return this.publishOrderId;
    }

    public static final class Builder extends Request.Builder<GenerateAppInstanceShareUrlForPartnerRequest, Builder> {
        private String regionId; 
        private String bizId; 
        private Long publishOrderId; 

        private Builder() {
            super();
        } 

        private Builder(GenerateAppInstanceShareUrlForPartnerRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.bizId = request.bizId;
            this.publishOrderId = request.publishOrderId;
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
         * <p>Required. The business ID of the customer website instance, which starts with WS. Pass this parameter as an RPC query parameter. Use the same website ID for subsequent queries as the one used in the initial request.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>WS20261216000000000001</p>
         */
        public Builder bizId(String bizId) {
            this.putQueryParameter("BizId", bizId);
            this.bizId = bizId;
            return this;
        }

        /**
         * <p>Optional. Omit this parameter for the initial build. For subsequent queries, pass the Module.PublishOrderId returned in the initial response. This is the PC preview publish order ID for the same website and is a 64-bit integer.</p>
         * 
         * <strong>example:</strong>
         * <p>801234567890123456</p>
         */
        public Builder publishOrderId(Long publishOrderId) {
            this.putQueryParameter("PublishOrderId", publishOrderId);
            this.publishOrderId = publishOrderId;
            return this;
        }

        @Override
        public GenerateAppInstanceShareUrlForPartnerRequest build() {
            return new GenerateAppInstanceShareUrlForPartnerRequest(this);
        } 

    } 

}
