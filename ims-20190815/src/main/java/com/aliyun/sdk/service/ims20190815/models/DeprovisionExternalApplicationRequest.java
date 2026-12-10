// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ims20190815.models;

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
 * {@link DeprovisionExternalApplicationRequest} extends {@link RequestModel}
 *
 * <p>DeprovisionExternalApplicationRequest</p>
 */
public class DeprovisionExternalApplicationRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String appId;

    private DeprovisionExternalApplicationRequest(Builder builder) {
        super(builder);
        this.appId = builder.appId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeprovisionExternalApplicationRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appId
     */
    public String getAppId() {
        return this.appId;
    }

    public static final class Builder extends Request.Builder<DeprovisionExternalApplicationRequest, Builder> {
        private String appId; 

        private Builder() {
            super();
        } 

        private Builder(DeprovisionExternalApplicationRequest request) {
            super(request);
            this.appId = request.appId;
        } 

        /**
         * <p>The ID of the external application installed for the current account. You can obtain the ID by calling <code>ListExternalApplications</code> or <code>ListApplicationProvisionInfos</code> (<code>SourceType=external</code>). If the application is not installed, you must call <code>ProvisionExternalApplication</code> to install it before you can call this operation to uninstall it.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>417273362044613****</p>
         */
        public Builder appId(String appId) {
            this.putQueryParameter("AppId", appId);
            this.appId = appId;
            return this;
        }

        @Override
        public DeprovisionExternalApplicationRequest build() {
            return new DeprovisionExternalApplicationRequest(this);
        } 

    } 

}
