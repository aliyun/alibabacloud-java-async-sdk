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
 * {@link TranslateChannelDraftRequest} extends {@link RequestModel}
 *
 * <p>TranslateChannelDraftRequest</p>
 */
public class TranslateChannelDraftRequest extends Request {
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
    @com.aliyun.core.annotation.NameInMap("WebsiteId")
    private String websiteId;

    private TranslateChannelDraftRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.draftId = builder.draftId;
        this.expectedWebsiteDraftVersion = builder.expectedWebsiteDraftVersion;
        this.websiteId = builder.websiteId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TranslateChannelDraftRequest create() {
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
     * @return websiteId
     */
    public String getWebsiteId() {
        return this.websiteId;
    }

    public static final class Builder extends Request.Builder<TranslateChannelDraftRequest, Builder> {
        private String regionId; 
        private String draftId; 
        private Long expectedWebsiteDraftVersion; 
        private String websiteId; 

        private Builder() {
            super();
        } 

        private Builder(TranslateChannelDraftRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.draftId = request.draftId;
            this.expectedWebsiteDraftVersion = request.expectedWebsiteDraftVersion;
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
         * <p>The ID of the channel draft.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>draft-789</p>
         */
        public Builder draftId(String draftId) {
            this.putQueryParameter("DraftId", draftId);
            this.draftId = draftId;
            return this;
        }

        /**
         * <p>The expected version of the website draft. Set this parameter to 0 for the first request, and use the most recently retrieved value for subsequent requests.</p>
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
         * <p>The ID of the target website for the current website draft.</p>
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
        public TranslateChannelDraftRequest build() {
            return new TranslateChannelDraftRequest(this);
        } 

    } 

}
