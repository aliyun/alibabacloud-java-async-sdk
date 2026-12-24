// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dlfnext20250310.models;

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
 * {@link GetAccessControlSettingsResponseBody} extends {@link TeaModel}
 *
 * <p>GetAccessControlSettingsResponseBody</p>
 */
public class GetAccessControlSettingsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("canManage")
    private Boolean canManage;

    @com.aliyun.core.annotation.NameInMap("catalogVisibilityEnabled")
    private Boolean catalogVisibilityEnabled;

    private GetAccessControlSettingsResponseBody(Builder builder) {
        this.canManage = builder.canManage;
        this.catalogVisibilityEnabled = builder.catalogVisibilityEnabled;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAccessControlSettingsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return canManage
     */
    public Boolean getCanManage() {
        return this.canManage;
    }

    /**
     * @return catalogVisibilityEnabled
     */
    public Boolean getCatalogVisibilityEnabled() {
        return this.catalogVisibilityEnabled;
    }

    public static final class Builder {
        private Boolean canManage; 
        private Boolean catalogVisibilityEnabled; 

        private Builder() {
        } 

        private Builder(GetAccessControlSettingsResponseBody model) {
            this.canManage = model.canManage;
            this.catalogVisibilityEnabled = model.catalogVisibilityEnabled;
        } 

        /**
         * <p>Indicates whether the current caller has permissions to update the tenant access control settings. A value of true indicates that the caller has the permissions, and a value of false indicates that the caller does not.</p>
         */
        public Builder canManage(Boolean canManage) {
            this.canManage = canManage;
            return this;
        }

        /**
         * <p>Indicates whether catalog visibility control is enabled. A value of true indicates that it is enabled, and a value of false indicates that it is disabled.</p>
         */
        public Builder catalogVisibilityEnabled(Boolean catalogVisibilityEnabled) {
            this.catalogVisibilityEnabled = catalogVisibilityEnabled;
            return this;
        }

        public GetAccessControlSettingsResponseBody build() {
            return new GetAccessControlSettingsResponseBody(this);
        } 

    } 

}
