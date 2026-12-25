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
 * {@link SetGatewayADInfoRequest} extends {@link RequestModel}
 *
 * <p>SetGatewayADInfoRequest</p>
 */
public class SetGatewayADInfoRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GatewayId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gatewayId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IsEnabled")
    private Boolean isEnabled;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Password")
    private String password;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServerIp")
    private String serverIp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Username")
    private String username;

    private SetGatewayADInfoRequest(Builder builder) {
        super(builder);
        this.gatewayId = builder.gatewayId;
        this.isEnabled = builder.isEnabled;
        this.password = builder.password;
        this.securityToken = builder.securityToken;
        this.serverIp = builder.serverIp;
        this.username = builder.username;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SetGatewayADInfoRequest create() {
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
     * @return isEnabled
     */
    public Boolean getIsEnabled() {
        return this.isEnabled;
    }

    /**
     * @return password
     */
    public String getPassword() {
        return this.password;
    }

    /**
     * @return securityToken
     */
    public String getSecurityToken() {
        return this.securityToken;
    }

    /**
     * @return serverIp
     */
    public String getServerIp() {
        return this.serverIp;
    }

    /**
     * @return username
     */
    public String getUsername() {
        return this.username;
    }

    public static final class Builder extends Request.Builder<SetGatewayADInfoRequest, Builder> {
        private String gatewayId; 
        private Boolean isEnabled; 
        private String password; 
        private String securityToken; 
        private String serverIp; 
        private String username; 

        private Builder() {
            super();
        } 

        private Builder(SetGatewayADInfoRequest request) {
            super(request);
            this.gatewayId = request.gatewayId;
            this.isEnabled = request.isEnabled;
            this.password = request.password;
            this.securityToken = request.securityToken;
            this.serverIp = request.serverIp;
            this.username = request.username;
        } 

        /**
         * <p>The ID of the gateway.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-000eg44nmxbsfwbv****</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.putQueryParameter("GatewayId", gatewayId);
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>Specifies whether to enable the AD server. Valid values:</p>
         * <ul>
         * <li>true: enables the AD server.</li>
         * <li>false (default): purges the AD server information.</li>
         * </ul>
         * <blockquote>
         * <p>Notice: </p>
         * </blockquote>
         * <ul>
         * <li>If you want to enable the AD server, all parameters are required.</li>
         * <li>If you want to disable the AD server, you only need to set IsEnabled to false.</li>
         * </ul>
         * </notice>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder isEnabled(Boolean isEnabled) {
            this.putQueryParameter("IsEnabled", isEnabled);
            this.isEnabled = isEnabled;
            return this;
        }

        /**
         * <p>The password that is used to connect to the AD server. Valid values:</p>
         * <ul>
         * <li>If IsEnabled is set to false, you can leave this parameter empty.</li>
         * <li>If IsEnabled is set to true, this parameter is required.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>12****</p>
         */
        public Builder password(String password) {
            this.putQueryParameter("Password", password);
            this.password = password;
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
         * <p>The IP address of the AD server. Valid values:</p>
         * <ul>
         * <li>If IsEnabled is set to false, you can leave this parameter empty.</li>
         * <li>If IsEnabled is set to true, this parameter is required. You must enter a valid IP address that consists of digits and periods (.).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>12.12.x.x</p>
         */
        public Builder serverIp(String serverIp) {
            this.putQueryParameter("ServerIp", serverIp);
            this.serverIp = serverIp;
            return this;
        }

        /**
         * <p>The username that is used to connect to the AD server. Valid values:</p>
         * <ul>
         * <li>If IsEnabled is set to false, you can leave this parameter empty.</li>
         * <li>If IsEnabled is set to true, this parameter is required.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ale****</p>
         */
        public Builder username(String username) {
            this.putQueryParameter("Username", username);
            this.username = username;
            return this;
        }

        @Override
        public SetGatewayADInfoRequest build() {
            return new SetGatewayADInfoRequest(this);
        } 

    } 

}
