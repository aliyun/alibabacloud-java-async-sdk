// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sgw20180511.models;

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
 * {@link CreateGatewayCacheDiskRequest} extends {@link RequestModel}
 *
 * <p>CreateGatewayCacheDiskRequest</p>
 */
public class CreateGatewayCacheDiskRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CacheDiskCategory")
    private String cacheDiskCategory;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CacheDiskSizeInGB")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long cacheDiskSizeInGB;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GatewayId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gatewayId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PerformanceLevel")
    private String performanceLevel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    private CreateGatewayCacheDiskRequest(Builder builder) {
        super(builder);
        this.cacheDiskCategory = builder.cacheDiskCategory;
        this.cacheDiskSizeInGB = builder.cacheDiskSizeInGB;
        this.gatewayId = builder.gatewayId;
        this.performanceLevel = builder.performanceLevel;
        this.securityToken = builder.securityToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateGatewayCacheDiskRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return cacheDiskCategory
     */
    public String getCacheDiskCategory() {
        return this.cacheDiskCategory;
    }

    /**
     * @return cacheDiskSizeInGB
     */
    public Long getCacheDiskSizeInGB() {
        return this.cacheDiskSizeInGB;
    }

    /**
     * @return gatewayId
     */
    public String getGatewayId() {
        return this.gatewayId;
    }

    /**
     * @return performanceLevel
     */
    public String getPerformanceLevel() {
        return this.performanceLevel;
    }

    /**
     * @return securityToken
     */
    public String getSecurityToken() {
        return this.securityToken;
    }

    public static final class Builder extends Request.Builder<CreateGatewayCacheDiskRequest, Builder> {
        private String cacheDiskCategory; 
        private Long cacheDiskSizeInGB; 
        private String gatewayId; 
        private String performanceLevel; 
        private String securityToken; 

        private Builder() {
            super();
        } 

        private Builder(CreateGatewayCacheDiskRequest request) {
            super(request);
            this.cacheDiskCategory = request.cacheDiskCategory;
            this.cacheDiskSizeInGB = request.cacheDiskSizeInGB;
            this.gatewayId = request.gatewayId;
            this.performanceLevel = request.performanceLevel;
            this.securityToken = request.securityToken;
        } 

        /**
         * <p>The type of the cache disk. Only ESSDs are supported. Set the value to cloud_essd.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud_essd</p>
         */
        public Builder cacheDiskCategory(String cacheDiskCategory) {
            this.putQueryParameter("CacheDiskCategory", cacheDiskCategory);
            this.cacheDiskCategory = cacheDiskCategory;
            return this;
        }

        /**
         * <p>The capacity of the cache disk. Unit: GB. The capacity requirements for the cache disk are as follows:</p>
         * <ul>
         * <li>For a Basic Edition gateway, the cache disk capacity ranges from 40 GB to 4,096 GB.</li>
         * <li>For a Standard Edition gateway, the cache disk capacity ranges from 40 GB to 8,192 GB.</li>
         * <li>For an Enhanced Edition or Performance Edition gateway, the cache disk capacity ranges from 40 GB to 32,768 GB.</li>
         * <li>If CacheDiskCategory is set to cloud_essd and PerformanceLevel is set to PL2, the minimum cache disk capacity is 461 GB.</li>
         * <li>If CacheDiskCategory is set to cloud_essd and PerformanceLevel is set to PL3, the minimum cache disk capacity is 1,261 GB.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder cacheDiskSizeInGB(Long cacheDiskSizeInGB) {
            this.putQueryParameter("CacheDiskSizeInGB", cacheDiskSizeInGB);
            this.cacheDiskSizeInGB = cacheDiskSizeInGB;
            return this;
        }

        /**
         * <p>The ID of the gateway.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-000eg44nmxbsfwbvq***</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.putQueryParameter("GatewayId", gatewayId);
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>The performance level of the ESSD. This parameter is required when CacheDiskCategory is set to cloud_essd. Valid values:</p>
         * <ul>
         * <li>PL1</li>
         * <li>PL2</li>
         * <li>PL3</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PL1</p>
         */
        public Builder performanceLevel(String performanceLevel) {
            this.putQueryParameter("PerformanceLevel", performanceLevel);
            this.performanceLevel = performanceLevel;
            return this;
        }

        /**
         * SecurityToken.
         */
        public Builder securityToken(String securityToken) {
            this.putQueryParameter("SecurityToken", securityToken);
            this.securityToken = securityToken;
            return this;
        }

        @Override
        public CreateGatewayCacheDiskRequest build() {
            return new CreateGatewayCacheDiskRequest(this);
        } 

    } 

}
