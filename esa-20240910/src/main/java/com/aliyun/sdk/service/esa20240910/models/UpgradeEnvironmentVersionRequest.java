// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.esa20240910.models;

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
 * {@link UpgradeEnvironmentVersionRequest} extends {@link RequestModel}
 *
 * <p>UpgradeEnvironmentVersionRequest</p>
 */
public class UpgradeEnvironmentVersionRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnvironmentName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String environmentName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SiteId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long siteId;

    private UpgradeEnvironmentVersionRequest(Builder builder) {
        super(builder);
        this.environmentName = builder.environmentName;
        this.siteId = builder.siteId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpgradeEnvironmentVersionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return environmentName
     */
    public String getEnvironmentName() {
        return this.environmentName;
    }

    /**
     * @return siteId
     */
    public Long getSiteId() {
        return this.siteId;
    }

    public static final class Builder extends Request.Builder<UpgradeEnvironmentVersionRequest, Builder> {
        private String environmentName; 
        private Long siteId; 

        private Builder() {
            super();
        } 

        private Builder(UpgradeEnvironmentVersionRequest request) {
            super(request);
            this.environmentName = request.environmentName;
            this.siteId = request.siteId;
        } 

        /**
         * <p>The name of the environment. The version of this environment is upgraded and deployed to the environment at the next priority level.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Default environment</p>
         */
        public Builder environmentName(String environmentName) {
            this.putQueryParameter("EnvironmentName", environmentName);
            this.environmentName = environmentName;
            return this;
        }

        /**
         * <p>The site ID. You can obtain the site ID by calling the <a href="~~ListSites~~">ListSites</a> operation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1245678****</p>
         */
        public Builder siteId(Long siteId) {
            this.putQueryParameter("SiteId", siteId);
            this.siteId = siteId;
            return this;
        }

        @Override
        public UpgradeEnvironmentVersionRequest build() {
            return new UpgradeEnvironmentVersionRequest(this);
        } 

    } 

}
