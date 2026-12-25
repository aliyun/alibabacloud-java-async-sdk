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
 * {@link UpdateGatewayBlockVolumeRequest} extends {@link RequestModel}
 *
 * <p>UpdateGatewayBlockVolumeRequest</p>
 */
public class UpdateGatewayBlockVolumeRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ChapEnabled")
    private Boolean chapEnabled;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ChapInPassword")
    private String chapInPassword;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ChapInUser")
    private String chapInUser;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GatewayId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gatewayId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IndexId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String indexId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Size")
    private Long size;

    private UpdateGatewayBlockVolumeRequest(Builder builder) {
        super(builder);
        this.chapEnabled = builder.chapEnabled;
        this.chapInPassword = builder.chapInPassword;
        this.chapInUser = builder.chapInUser;
        this.gatewayId = builder.gatewayId;
        this.indexId = builder.indexId;
        this.securityToken = builder.securityToken;
        this.size = builder.size;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateGatewayBlockVolumeRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return chapEnabled
     */
    public Boolean getChapEnabled() {
        return this.chapEnabled;
    }

    /**
     * @return chapInPassword
     */
    public String getChapInPassword() {
        return this.chapInPassword;
    }

    /**
     * @return chapInUser
     */
    public String getChapInUser() {
        return this.chapInUser;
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
     * @return securityToken
     */
    public String getSecurityToken() {
        return this.securityToken;
    }

    /**
     * @return size
     */
    public Long getSize() {
        return this.size;
    }

    public static final class Builder extends Request.Builder<UpdateGatewayBlockVolumeRequest, Builder> {
        private Boolean chapEnabled; 
        private String chapInPassword; 
        private String chapInUser; 
        private String gatewayId; 
        private String indexId; 
        private String securityToken; 
        private Long size; 

        private Builder() {
            super();
        } 

        private Builder(UpdateGatewayBlockVolumeRequest request) {
            super(request);
            this.chapEnabled = request.chapEnabled;
            this.chapInPassword = request.chapInPassword;
            this.chapInUser = request.chapInUser;
            this.gatewayId = request.gatewayId;
            this.indexId = request.indexId;
            this.securityToken = request.securityToken;
            this.size = request.size;
        } 

        /**
         * <p>Specifies whether to enable Challenge-Handshake Authentication Protocol (CHAP) authentication for the iSCSI volume. Inbound CHAP is supported. Valid values:</p>
         * <ul>
         * <li>false (default): CHAP authentication is disabled.</li>
         * <li>true: CHAP authentication is enabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder chapEnabled(Boolean chapEnabled) {
            this.putQueryParameter("ChapEnabled", chapEnabled);
            this.chapEnabled = chapEnabled;
            return this;
        }

        /**
         * <p>The password for inbound CHAP authentication when CHAP authentication is enabled for the iSCSI volume. The password must be 12 to 16 characters in length and can contain letters, digits, and the following special characters: !, @, #, $, %, ^, &amp;, and *.</p>
         * <blockquote>
         * <p>This parameter is invalid when CHAP authentication is disabled.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>ChapInPassword</p>
         */
        public Builder chapInPassword(String chapInPassword) {
            this.putQueryParameter("ChapInPassword", chapInPassword);
            this.chapInPassword = chapInPassword;
            return this;
        }

        /**
         * <p>The username for inbound CHAP authentication when CHAP authentication is enabled for the iSCSI volume. The username must be 1 to 32 characters in length and can contain letters and digits.</p>
         * <blockquote>
         * <p>This parameter is invalid when CHAP authentication is disabled.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>user</p>
         */
        public Builder chapInUser(String chapInUser) {
            this.putQueryParameter("ChapInUser", chapInUser);
            this.chapInUser = chapInUser;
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
         * <p>The index ID. You can call the DescribeGatewayBlockVolumes operation to query the index ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>NFSalex***</p>
         */
        public Builder indexId(String indexId) {
            this.putQueryParameter("IndexId", indexId);
            this.indexId = indexId;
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

        /**
         * <p>The size of the block volume. Unit: GB. Valid values: 1 to 262144. Default value: 100.</p>
         * <blockquote>
         * <p>This parameter is invalid when recovery is enabled.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder size(Long size) {
            this.putQueryParameter("Size", size);
            this.size = size;
            return this;
        }

        @Override
        public UpdateGatewayBlockVolumeRequest build() {
            return new UpdateGatewayBlockVolumeRequest(this);
        } 

    } 

}
