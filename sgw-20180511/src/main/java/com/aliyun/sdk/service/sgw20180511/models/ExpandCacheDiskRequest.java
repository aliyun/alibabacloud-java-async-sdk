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
 * {@link ExpandCacheDiskRequest} extends {@link RequestModel}
 *
 * <p>ExpandCacheDiskRequest</p>
 */
public class ExpandCacheDiskRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GatewayId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gatewayId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LocalFilePath")
    @com.aliyun.core.annotation.Validation(required = true)
    private String localFilePath;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NewSizeInGB")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer newSizeInGB;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    private ExpandCacheDiskRequest(Builder builder) {
        super(builder);
        this.gatewayId = builder.gatewayId;
        this.localFilePath = builder.localFilePath;
        this.newSizeInGB = builder.newSizeInGB;
        this.securityToken = builder.securityToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ExpandCacheDiskRequest create() {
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
     * @return localFilePath
     */
    public String getLocalFilePath() {
        return this.localFilePath;
    }

    /**
     * @return newSizeInGB
     */
    public Integer getNewSizeInGB() {
        return this.newSizeInGB;
    }

    /**
     * @return securityToken
     */
    public String getSecurityToken() {
        return this.securityToken;
    }

    public static final class Builder extends Request.Builder<ExpandCacheDiskRequest, Builder> {
        private String gatewayId; 
        private String localFilePath; 
        private Integer newSizeInGB; 
        private String securityToken; 

        private Builder() {
            super();
        } 

        private Builder(ExpandCacheDiskRequest request) {
            super(request);
            this.gatewayId = request.gatewayId;
            this.localFilePath = request.localFilePath;
            this.newSizeInGB = request.newSizeInGB;
            this.securityToken = request.securityToken;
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
         * <p>The internal device name of the cache disk. You can call the DescribeGatewayCaches operation to query the internal device name of the cache disk.</p>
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
         * <p>The capacity of the cache disk after it is scaled out. Unit: GB. The following requirements must be met:</p>
         * <ul>
         * <li>The capacity of the cache disk after it is scaled out cannot be smaller than the original capacity. You cannot scale in a cache disk.</li>
         * <li>The maximum capacity of a cache disk for a Basic gateway is 4 TB. The maximum capacity of a cache disk for a Medium gateway is 8 TB. The maximum capacity of a cache disk for an Enhanced or Performance gateway is 32 TB.</li>
         * <li>The minimum capacity of a cache disk for a file gateway is 40 GB. The minimum capacity of a cache disk for an iSCSI gateway is 20 GB.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>101</p>
         */
        public Builder newSizeInGB(Integer newSizeInGB) {
            this.putQueryParameter("NewSizeInGB", newSizeInGB);
            this.newSizeInGB = newSizeInGB;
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
        public ExpandCacheDiskRequest build() {
            return new ExpandCacheDiskRequest(this);
        } 

    } 

}
