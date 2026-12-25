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
 * {@link DeleteGatewayBlockVolumesRequest} extends {@link RequestModel}
 *
 * <p>DeleteGatewayBlockVolumesRequest</p>
 */
public class DeleteGatewayBlockVolumesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GatewayId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gatewayId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IndexId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String indexId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IsSourceDeletion")
    private Boolean isSourceDeletion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    private DeleteGatewayBlockVolumesRequest(Builder builder) {
        super(builder);
        this.gatewayId = builder.gatewayId;
        this.indexId = builder.indexId;
        this.isSourceDeletion = builder.isSourceDeletion;
        this.securityToken = builder.securityToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteGatewayBlockVolumesRequest create() {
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
     * @return indexId
     */
    public String getIndexId() {
        return this.indexId;
    }

    /**
     * @return isSourceDeletion
     */
    public Boolean getIsSourceDeletion() {
        return this.isSourceDeletion;
    }

    /**
     * @return securityToken
     */
    public String getSecurityToken() {
        return this.securityToken;
    }

    public static final class Builder extends Request.Builder<DeleteGatewayBlockVolumesRequest, Builder> {
        private String gatewayId; 
        private String indexId; 
        private Boolean isSourceDeletion; 
        private String securityToken; 

        private Builder() {
            super();
        } 

        private Builder(DeleteGatewayBlockVolumesRequest request) {
            super(request);
            this.gatewayId = request.gatewayId;
            this.indexId = request.indexId;
            this.isSourceDeletion = request.isSourceDeletion;
            this.securityToken = request.securityToken;
        } 

        /**
         * <p>The gateway ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-000eg44nmxbsfwb***</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.putQueryParameter("GatewayId", gatewayId);
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>The index ID. You can call the DescribeGatewayBlockVolumes operation to obtain the index ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>NFSalex-gx***</p>
         */
        public Builder indexId(String indexId) {
            this.putQueryParameter("IndexId", indexId);
            this.indexId = indexId;
            return this;
        }

        /**
         * <p>Specifies whether to delete the source data. Valid values:</p>
         * <ul>
         * <li><p>true: Deletes the data in the OSS bucket on Alibaba Cloud when the block gateway volume is deleted. Proceed with caution.</p>
         * </li>
         * <li><p>false: Does not delete the data in the OSS bucket on Alibaba Cloud when the block gateway volume is deleted.
         * Default value: false.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder isSourceDeletion(Boolean isSourceDeletion) {
            this.putQueryParameter("IsSourceDeletion", isSourceDeletion);
            this.isSourceDeletion = isSourceDeletion;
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
        public DeleteGatewayBlockVolumesRequest build() {
            return new DeleteGatewayBlockVolumesRequest(this);
        } 

    } 

}
