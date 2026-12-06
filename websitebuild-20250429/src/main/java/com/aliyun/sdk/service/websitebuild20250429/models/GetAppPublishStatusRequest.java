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
 * {@link GetAppPublishStatusRequest} extends {@link RequestModel}
 *
 * <p>GetAppPublishStatusRequest</p>
 */
public class GetAppPublishStatusRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizId")
    private String bizId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DeployOrderId")
    private Long deployOrderId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PublishOrderId")
    private Long publishOrderId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WebsiteDomain")
    private String websiteDomain;

    private GetAppPublishStatusRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.bizId = builder.bizId;
        this.deployOrderId = builder.deployOrderId;
        this.publishOrderId = builder.publishOrderId;
        this.websiteDomain = builder.websiteDomain;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAppPublishStatusRequest create() {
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
     * @return deployOrderId
     */
    public Long getDeployOrderId() {
        return this.deployOrderId;
    }

    /**
     * @return publishOrderId
     */
    public Long getPublishOrderId() {
        return this.publishOrderId;
    }

    /**
     * @return websiteDomain
     */
    public String getWebsiteDomain() {
        return this.websiteDomain;
    }

    public static final class Builder extends Request.Builder<GetAppPublishStatusRequest, Builder> {
        private String regionId; 
        private String bizId; 
        private Long deployOrderId; 
        private Long publishOrderId; 
        private String websiteDomain; 

        private Builder() {
            super();
        } 

        private Builder(GetAppPublishStatusRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.bizId = request.bizId;
            this.deployOrderId = request.deployOrderId;
            this.publishOrderId = request.publishOrderId;
            this.websiteDomain = request.websiteDomain;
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
         * <p>The business ID.</p>
         * 
         * <strong>example:</strong>
         * <p>WS20250731233102000001</p>
         */
        public Builder bizId(String bizId) {
            this.putQueryParameter("BizId", bizId);
            this.bizId = bizId;
            return this;
        }

        /**
         * <p>The deployment order ID.</p>
         * 
         * <strong>example:</strong>
         * <p>4998717</p>
         */
        public Builder deployOrderId(Long deployOrderId) {
            this.putQueryParameter("DeployOrderId", deployOrderId);
            this.deployOrderId = deployOrderId;
            return this;
        }

        /**
         * <p>The publishing order ID.</p>
         * 
         * <strong>example:</strong>
         * <p>10000001</p>
         */
        public Builder publishOrderId(Long publishOrderId) {
            this.putQueryParameter("PublishOrderId", publishOrderId);
            this.publishOrderId = publishOrderId;
            return this;
        }

        /**
         * <p>The website domain name.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://www.aliyun.com">www.aliyun.com</a></p>
         */
        public Builder websiteDomain(String websiteDomain) {
            this.putQueryParameter("WebsiteDomain", websiteDomain);
            this.websiteDomain = websiteDomain;
            return this;
        }

        @Override
        public GetAppPublishStatusRequest build() {
            return new GetAppPublishStatusRequest(this);
        } 

    } 

}
