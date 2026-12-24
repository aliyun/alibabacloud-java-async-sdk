// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.clickhouse20230522.models;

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
 * {@link ModifyLangfuseLoginSettingsRequest} extends {@link RequestModel}
 *
 * <p>ModifyLangfuseLoginSettingsRequest</p>
 */
public class ModifyLangfuseLoginSettingsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBInstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String DBInstanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DisableSignup")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean disableSignup;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DisableUsernamePassword")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean disableUsernamePassword;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LoginEndpointType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String loginEndpointType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    private ModifyLangfuseLoginSettingsRequest(Builder builder) {
        super(builder);
        this.DBInstanceId = builder.DBInstanceId;
        this.disableSignup = builder.disableSignup;
        this.disableUsernamePassword = builder.disableUsernamePassword;
        this.loginEndpointType = builder.loginEndpointType;
        this.regionId = builder.regionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyLangfuseLoginSettingsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return DBInstanceId
     */
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    /**
     * @return disableSignup
     */
    public Boolean getDisableSignup() {
        return this.disableSignup;
    }

    /**
     * @return disableUsernamePassword
     */
    public Boolean getDisableUsernamePassword() {
        return this.disableUsernamePassword;
    }

    /**
     * @return loginEndpointType
     */
    public String getLoginEndpointType() {
        return this.loginEndpointType;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    public static final class Builder extends Request.Builder<ModifyLangfuseLoginSettingsRequest, Builder> {
        private String DBInstanceId; 
        private Boolean disableSignup; 
        private Boolean disableUsernamePassword; 
        private String loginEndpointType; 
        private String regionId; 

        private Builder() {
            super();
        } 

        private Builder(ModifyLangfuseLoginSettingsRequest request) {
            super(request);
            this.DBInstanceId = request.DBInstanceId;
            this.disableSignup = request.disableSignup;
            this.disableUsernamePassword = request.disableUsernamePassword;
            this.loginEndpointType = request.loginEndpointType;
            this.regionId = request.regionId;
        } 

        /**
         * <p>The Langfuse instance ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>lfs-bp1*****</p>
         */
        public Builder DBInstanceId(String DBInstanceId) {
            this.putQueryParameter("DBInstanceId", DBInstanceId);
            this.DBInstanceId = DBInstanceId;
            return this;
        }

        /**
         * <p>Specifies whether to disable registration through the Langfuse UI. Valid values:</p>
         * <ul>
         * <li>true: Registration is disabled.</li>
         * <li>false: Registration is allowed.</li>
         * </ul>
         * <p>This parameter is required.</p>
         */
        public Builder disableSignup(Boolean disableSignup) {
            this.putQueryParameter("DisableSignup", disableSignup);
            this.disableSignup = disableSignup;
            return this;
        }

        /**
         * <p>Specifies whether to disable username and password logon. Valid values:</p>
         * <ul>
         * <li>true: Username and password logon is disabled.</li>
         * <li>false: Username and password logon is allowed.
         * If username and password logon is disabled, users can log on only through SSO.</li>
         * </ul>
         * <p>This parameter is required.</p>
         */
        public Builder disableUsernamePassword(Boolean disableUsernamePassword) {
            this.putQueryParameter("DisableUsernamePassword", disableUsernamePassword);
            this.disableUsernamePassword = disableUsernamePassword;
            return this;
        }

        /**
         * <p>The type of the logon endpoint. This parameter determines whether the SSO callback base URL uses a public endpoint or a VPC internal endpoint. Valid values:</p>
         * <ul>
         * <li>public: public network.</li>
         * <li>vpc: VPC internal network.
         * The value is case-insensitive.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>public</p>
         */
        public Builder loginEndpointType(String loginEndpointType) {
            this.putQueryParameter("LoginEndpointType", loginEndpointType);
            this.loginEndpointType = loginEndpointType;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        @Override
        public ModifyLangfuseLoginSettingsRequest build() {
            return new ModifyLangfuseLoginSettingsRequest(this);
        } 

    } 

}
