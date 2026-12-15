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
 * {@link UpdateAccessControlSettingsRequest} extends {@link RequestModel}
 *
 * <p>UpdateAccessControlSettingsRequest</p>
 */
public class UpdateAccessControlSettingsRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("catalogVisibilityEnabled")
    private Boolean catalogVisibilityEnabled;

    private UpdateAccessControlSettingsRequest(Builder builder) {
        super(builder);
        this.catalogVisibilityEnabled = builder.catalogVisibilityEnabled;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateAccessControlSettingsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return catalogVisibilityEnabled
     */
    public Boolean getCatalogVisibilityEnabled() {
        return this.catalogVisibilityEnabled;
    }

    public static final class Builder extends Request.Builder<UpdateAccessControlSettingsRequest, Builder> {
        private Boolean catalogVisibilityEnabled; 

        private Builder() {
            super();
        } 

        private Builder(UpdateAccessControlSettingsRequest request) {
            super(request);
            this.catalogVisibilityEnabled = request.catalogVisibilityEnabled;
        } 

        /**
         * <p>Specifies whether Catalog visibility control is enabled. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.</li>
         * </ul>
         */
        public Builder catalogVisibilityEnabled(Boolean catalogVisibilityEnabled) {
            this.putBodyParameter("catalogVisibilityEnabled", catalogVisibilityEnabled);
            this.catalogVisibilityEnabled = catalogVisibilityEnabled;
            return this;
        }

        @Override
        public UpdateAccessControlSettingsRequest build() {
            return new UpdateAccessControlSettingsRequest(this);
        } 

    } 

}
