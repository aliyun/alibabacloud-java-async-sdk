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
 * {@link CreateDistributionRequest} extends {@link RequestModel}
 *
 * <p>CreateDistributionRequest</p>
 */
public class CreateDistributionRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ArticleId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String articleId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Channels")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<String> channels;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExpectedWebsiteDraftVersion")
    private Long expectedWebsiteDraftVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TakeOverWebsite")
    private Boolean takeOverWebsite;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WebsiteId")
    private String websiteId;

    private CreateDistributionRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.articleId = builder.articleId;
        this.channels = builder.channels;
        this.clientToken = builder.clientToken;
        this.expectedWebsiteDraftVersion = builder.expectedWebsiteDraftVersion;
        this.takeOverWebsite = builder.takeOverWebsite;
        this.websiteId = builder.websiteId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateDistributionRequest create() {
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
     * @return articleId
     */
    public String getArticleId() {
        return this.articleId;
    }

    /**
     * @return channels
     */
    public java.util.List<String> getChannels() {
        return this.channels;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return expectedWebsiteDraftVersion
     */
    public Long getExpectedWebsiteDraftVersion() {
        return this.expectedWebsiteDraftVersion;
    }

    /**
     * @return takeOverWebsite
     */
    public Boolean getTakeOverWebsite() {
        return this.takeOverWebsite;
    }

    /**
     * @return websiteId
     */
    public String getWebsiteId() {
        return this.websiteId;
    }

    public static final class Builder extends Request.Builder<CreateDistributionRequest, Builder> {
        private String regionId; 
        private String articleId; 
        private java.util.List<String> channels; 
        private String clientToken; 
        private Long expectedWebsiteDraftVersion; 
        private Boolean takeOverWebsite; 
        private String websiteId; 

        private Builder() {
            super();
        } 

        private Builder(CreateDistributionRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.articleId = request.articleId;
            this.channels = request.channels;
            this.clientToken = request.clientToken;
            this.expectedWebsiteDraftVersion = request.expectedWebsiteDraftVersion;
            this.takeOverWebsite = request.takeOverWebsite;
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
         * <p>The article ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>28733</p>
         */
        public Builder articleId(String articleId) {
            this.putQueryParameter("ArticleId", articleId);
            this.articleId = articleId;
            return this;
        }

        /**
         * <p>The list of selected channels.</p>
         * <p>This parameter is required.</p>
         */
        public Builder channels(java.util.List<String> channels) {
            String channelsShrink = shrink(channels, "Channels", "json");
            this.putQueryParameter("Channels", channelsShrink);
            this.channels = channels;
            return this;
        }

        /**
         * <p>The website selection request token. Keep this value unchanged for retries of the same request. The length must be 1 to 128 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>selection-01-f86b72f5</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The expected website draft version. Set this parameter to 0 for the first request, and use the most recently retrieved value for subsequent requests.</p>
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
         * <p>Specifies whether to explicitly take over the automatic delivery of this website, which requires manual submission.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder takeOverWebsite(Boolean takeOverWebsite) {
            this.putQueryParameter("TakeOverWebsite", takeOverWebsite);
            this.takeOverWebsite = takeOverWebsite;
            return this;
        }

        /**
         * <p>The target website ID for the current official website distribution. This does not change the ownership of the main draft, session, or plan.</p>
         * 
         * <strong>example:</strong>
         * <p>WS123456</p>
         */
        public Builder websiteId(String websiteId) {
            this.putQueryParameter("WebsiteId", websiteId);
            this.websiteId = websiteId;
            return this;
        }

        @Override
        public CreateDistributionRequest build() {
            return new CreateDistributionRequest(this);
        } 

    } 

}
