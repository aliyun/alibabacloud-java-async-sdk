// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.websitebuild20250429.models;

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
 * {@link RewriteChannelTitleRequest} extends {@link RequestModel}
 *
 * <p>RewriteChannelTitleRequest</p>
 */
public class RewriteChannelTitleRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DraftId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String draftId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExpectedWebsiteDraftVersion")
    private Long expectedWebsiteDraftVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserRequirement")
    private String userRequirement;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WebsiteId")
    private String websiteId;

    private RewriteChannelTitleRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.draftId = builder.draftId;
        this.expectedWebsiteDraftVersion = builder.expectedWebsiteDraftVersion;
        this.userRequirement = builder.userRequirement;
        this.websiteId = builder.websiteId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RewriteChannelTitleRequest create() {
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
     * @return draftId
     */
    public String getDraftId() {
        return this.draftId;
    }

    /**
     * @return expectedWebsiteDraftVersion
     */
    public Long getExpectedWebsiteDraftVersion() {
        return this.expectedWebsiteDraftVersion;
    }

    /**
     * @return userRequirement
     */
    public String getUserRequirement() {
        return this.userRequirement;
    }

    /**
     * @return websiteId
     */
    public String getWebsiteId() {
        return this.websiteId;
    }

    public static final class Builder extends Request.Builder<RewriteChannelTitleRequest, Builder> {
        private String regionId; 
        private String draftId; 
        private Long expectedWebsiteDraftVersion; 
        private String userRequirement; 
        private String websiteId; 

        private Builder() {
            super();
        } 

        private Builder(RewriteChannelTitleRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.draftId = request.draftId;
            this.expectedWebsiteDraftVersion = request.expectedWebsiteDraftVersion;
            this.userRequirement = request.userRequirement;
            this.websiteId = request.websiteId;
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
         * <p>The channel draft ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>7c80359e-835d-4871-a971-8400d008828b</p>
         */
        public Builder draftId(String draftId) {
            this.putQueryParameter("DraftId", draftId);
            this.draftId = draftId;
            return this;
        }

        /**
         * <p>The expected version of the website draft. Set this parameter to 0 for the first request and use the most recently retrieved value for subsequent requests.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder expectedWebsiteDraftVersion(Long expectedWebsiteDraftVersion) {
            this.putQueryParameter("ExpectedWebsiteDraftVersion", expectedWebsiteDraftVersion);
            this.expectedWebsiteDraftVersion = expectedWebsiteDraftVersion;
            return this;
        }

        /**
         * <p>The custom requirement specified by the user. This parameter is optional and accepts free text.</p>
         * 
         * <strong>example:</strong>
         * <p>Highlight the main features and keep the title concise and clear</p>
         */
        public Builder userRequirement(String userRequirement) {
            this.putQueryParameter("UserRequirement", userRequirement);
            this.userRequirement = userRequirement;
            return this;
        }

        /**
         * <p>The ID of the target website corresponding to the current website draft.</p>
         * 
         * <strong>example:</strong>
         * <p>WS20261126000000000001</p>
         */
        public Builder websiteId(String websiteId) {
            this.putQueryParameter("WebsiteId", websiteId);
            this.websiteId = websiteId;
            return this;
        }

        @Override
        public RewriteChannelTitleRequest build() {
            return new RewriteChannelTitleRequest(this);
        } 

    } 

}
