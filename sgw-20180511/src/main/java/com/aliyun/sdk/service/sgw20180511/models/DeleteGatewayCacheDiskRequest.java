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
 * {@link DeleteGatewayCacheDiskRequest} extends {@link RequestModel}
 *
 * <p>DeleteGatewayCacheDiskRequest</p>
 */
public class DeleteGatewayCacheDiskRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CacheId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String cacheId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GatewayId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gatewayId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LocalFilePath")
    @com.aliyun.core.annotation.Validation(required = true)
    private String localFilePath;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    private DeleteGatewayCacheDiskRequest(Builder builder) {
        super(builder);
        this.cacheId = builder.cacheId;
        this.gatewayId = builder.gatewayId;
        this.localFilePath = builder.localFilePath;
        this.securityToken = builder.securityToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteGatewayCacheDiskRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return cacheId
     */
    public String getCacheId() {
        return this.cacheId;
    }

    /**
     * @return gatewayId
     */
    public String getGatewayId() {
        return this.gatewayId;
    }

    /**
     * @return localFilePath
     */
    public String getLocalFilePath() {
        return this.localFilePath;
    }

    /**
     * @return securityToken
     */
    public String getSecurityToken() {
        return this.securityToken;
    }

    public static final class Builder extends Request.Builder<DeleteGatewayCacheDiskRequest, Builder> {
        private String cacheId; 
        private String gatewayId; 
        private String localFilePath; 
        private String securityToken; 

        private Builder() {
            super();
        } 

        private Builder(DeleteGatewayCacheDiskRequest request) {
            super(request);
            this.cacheId = request.cacheId;
            this.gatewayId = request.gatewayId;
            this.localFilePath = request.localFilePath;
            this.securityToken = request.securityToken;
        } 

        /**
         * <p>The ID of the cache disk. You can obtain the ID by calling the DescribeGatewayCaches operation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>d-bp1dcnq8zldree6ok***</p>
         */
        public Builder cacheId(String cacheId) {
            this.putQueryParameter("CacheId", cacheId);
            this.cacheId = cacheId;
            return this;
        }

        /**
         * <p>The ID of the gateway.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-0001xv7je3580031y***</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.putQueryParameter("GatewayId", gatewayId);
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>The internal device name of the cache disk. You can obtain the name by calling the DescribeGatewayCaches operation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>/dev/vdb</p>
         */
        public Builder localFilePath(String localFilePath) {
            this.putQueryParameter("LocalFilePath", localFilePath);
            this.localFilePath = localFilePath;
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
        public DeleteGatewayCacheDiskRequest build() {
            return new DeleteGatewayCacheDiskRequest(this);
        } 

    } 

}
