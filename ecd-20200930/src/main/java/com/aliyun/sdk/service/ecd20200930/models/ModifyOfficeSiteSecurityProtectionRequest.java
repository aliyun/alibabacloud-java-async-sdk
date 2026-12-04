// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ecd20200930.models;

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
 * {@link ModifyOfficeSiteSecurityProtectionRequest} extends {@link RequestModel}
 *
 * <p>ModifyOfficeSiteSecurityProtectionRequest</p>
 */
public class ModifyOfficeSiteSecurityProtectionRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OfficeSiteIds")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<String> officeSiteIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityProtection")
    @com.aliyun.core.annotation.Validation(required = true)
    private String securityProtection;

    private ModifyOfficeSiteSecurityProtectionRequest(Builder builder) {
        super(builder);
        this.officeSiteIds = builder.officeSiteIds;
        this.securityProtection = builder.securityProtection;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyOfficeSiteSecurityProtectionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return officeSiteIds
     */
    public java.util.List<String> getOfficeSiteIds() {
        return this.officeSiteIds;
    }

    /**
     * @return securityProtection
     */
    public String getSecurityProtection() {
        return this.securityProtection;
    }

    public static final class Builder extends Request.Builder<ModifyOfficeSiteSecurityProtectionRequest, Builder> {
        private java.util.List<String> officeSiteIds; 
        private String securityProtection; 

        private Builder() {
            super();
        } 

        private Builder(ModifyOfficeSiteSecurityProtectionRequest request) {
            super(request);
            this.officeSiteIds = request.officeSiteIds;
            this.securityProtection = request.securityProtection;
        } 

        /**
         * <p>The list of office network IDs.</p>
         * <p>This parameter is required.</p>
         */
        public Builder officeSiteIds(java.util.List<String> officeSiteIds) {
            this.putQueryParameter("OfficeSiteIds", officeSiteIds);
            this.officeSiteIds = officeSiteIds;
            return this;
        }

        /**
         * <p>The Network Security Protection Settings for the office network.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>SASE</p>
         */
        public Builder securityProtection(String securityProtection) {
            this.putQueryParameter("SecurityProtection", securityProtection);
            this.securityProtection = securityProtection;
            return this;
        }

        @Override
        public ModifyOfficeSiteSecurityProtectionRequest build() {
            return new ModifyOfficeSiteSecurityProtectionRequest(this);
        } 

    } 

}
