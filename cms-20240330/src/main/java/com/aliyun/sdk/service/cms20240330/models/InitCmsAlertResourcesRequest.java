// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link InitCmsAlertResourcesRequest} extends {@link RequestModel}
 *
 * <p>InitCmsAlertResourcesRequest</p>
 */
public class InitCmsAlertResourcesRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private InitCmsAlertResourcesRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static InitCmsAlertResourcesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<InitCmsAlertResourcesRequest, Builder> {
        private String regionId; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(InitCmsAlertResourcesRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.workspace = request.workspace;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The name of the workspace for which to initialize alert resources. Only English letters, digits, periods (<code>.</code>), underscores (<code>_</code>), and hyphens (<code>-</code>) are supported. If this parameter is omitted, the service searches for an existing default workspace within the scope of the requested region.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-1</p>
         */
        public Builder workspace(String workspace) {
            this.putQueryParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public InitCmsAlertResourcesRequest build() {
            return new InitCmsAlertResourcesRequest(this);
        } 

    } 

}
