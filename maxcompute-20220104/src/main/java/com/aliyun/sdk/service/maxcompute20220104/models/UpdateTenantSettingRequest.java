// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link UpdateTenantSettingRequest} extends {@link RequestModel}
 *
 * <p>UpdateTenantSettingRequest</p>
 */
public class UpdateTenantSettingRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("key")
    @com.aliyun.core.annotation.Validation(required = true)
    private String key;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("isOpen")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean isOpen;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("region")
    private String region;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tenantId")
    private String tenantId;

    private UpdateTenantSettingRequest(Builder builder) {
        super(builder);
        this.key = builder.key;
        this.isOpen = builder.isOpen;
        this.region = builder.region;
        this.tenantId = builder.tenantId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateTenantSettingRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return key
     */
    public String getKey() {
        return this.key;
    }

    /**
     * @return isOpen
     */
    public Boolean getIsOpen() {
        return this.isOpen;
    }

    /**
     * @return region
     */
    public String getRegion() {
        return this.region;
    }

    /**
     * @return tenantId
     */
    public String getTenantId() {
        return this.tenantId;
    }

    public static final class Builder extends Request.Builder<UpdateTenantSettingRequest, Builder> {
        private String key; 
        private Boolean isOpen; 
        private String region; 
        private String tenantId; 

        private Builder() {
            super();
        } 

        private Builder(UpdateTenantSettingRequest request) {
            super(request);
            this.key = request.key;
            this.isOpen = request.isOpen;
            this.region = request.region;
            this.tenantId = request.tenantId;
        } 

        /**
         * <p>The name of the setting. Valid values: namespaceSchema, openStorage, httpAccess, internetEndpointAccess, isKpAccess, xcopyEnable, searchCheckPermissions, and storageTierPrivilege.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>namespaceSchema</p>
         */
        public Builder key(String key) {
            this.putPathParameter("key", key);
            this.key = key;
            return this;
        }

        /**
         * <p>Specifies whether to enable the setting. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.</li>
         * </ul>
         * <p>This parameter is required.</p>
         */
        public Builder isOpen(Boolean isOpen) {
            this.putQueryParameter("isOpen", isOpen);
            this.isOpen = isOpen;
            return this;
        }

        /**
         * <p>The region ID. If omitted, the region of the current request is used.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder region(String region) {
            this.putQueryParameter("region", region);
            this.region = region;
            return this;
        }

        /**
         * <p>The MaxCompute tenant ID. If omitted, the tenant of the current caller is used.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        public Builder tenantId(String tenantId) {
            this.putQueryParameter("tenantId", tenantId);
            this.tenantId = tenantId;
            return this;
        }

        @Override
        public UpdateTenantSettingRequest build() {
            return new UpdateTenantSettingRequest(this);
        } 

    } 

}
