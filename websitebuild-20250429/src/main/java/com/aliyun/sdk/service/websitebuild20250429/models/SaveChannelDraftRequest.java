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
 * {@link SaveChannelDraftRequest} extends {@link RequestModel}
 *
 * <p>SaveChannelDraftRequest</p>
 */
public class SaveChannelDraftRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AdaptedContent")
    private String adaptedContent;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AdaptedTitle")
    private String adaptedTitle;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ChannelAccountName")
    private String channelAccountName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClearCoverImages")
    private Boolean clearCoverImages;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CoverImages")
    private java.util.List<CoverImages> coverImages;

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

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WebsiteNavName")
    private String websiteNavName;

    private SaveChannelDraftRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.adaptedContent = builder.adaptedContent;
        this.adaptedTitle = builder.adaptedTitle;
        this.channelAccountName = builder.channelAccountName;
        this.clearCoverImages = builder.clearCoverImages;
        this.coverImages = builder.coverImages;
        this.draftId = builder.draftId;
        this.expectedWebsiteDraftVersion = builder.expectedWebsiteDraftVersion;
        this.websiteId = builder.websiteId;
        this.websiteNavName = builder.websiteNavName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SaveChannelDraftRequest create() {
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
     * @return adaptedContent
     */
    public String getAdaptedContent() {
        return this.adaptedContent;
    }

    /**
     * @return adaptedTitle
     */
    public String getAdaptedTitle() {
        return this.adaptedTitle;
    }

    /**
     * @return channelAccountName
     */
    public String getChannelAccountName() {
        return this.channelAccountName;
    }

    /**
     * @return clearCoverImages
     */
    public Boolean getClearCoverImages() {
        return this.clearCoverImages;
    }

    /**
     * @return coverImages
     */
    public java.util.List<CoverImages> getCoverImages() {
        return this.coverImages;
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

    /**
     * @return websiteNavName
     */
    public String getWebsiteNavName() {
        return this.websiteNavName;
    }

    public static final class Builder extends Request.Builder<SaveChannelDraftRequest, Builder> {
        private String regionId; 
        private String adaptedContent; 
        private String adaptedTitle; 
        private String channelAccountName; 
        private Boolean clearCoverImages; 
        private java.util.List<CoverImages> coverImages; 
        private String draftId; 
        private Long expectedWebsiteDraftVersion; 
        private String websiteId; 
        private String websiteNavName; 

        private Builder() {
            super();
        } 

        private Builder(SaveChannelDraftRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.adaptedContent = request.adaptedContent;
            this.adaptedTitle = request.adaptedTitle;
            this.channelAccountName = request.channelAccountName;
            this.clearCoverImages = request.clearCoverImages;
            this.coverImages = request.coverImages;
            this.draftId = request.draftId;
            this.expectedWebsiteDraftVersion = request.expectedWebsiteDraftVersion;
            this.websiteId = request.websiteId;
            this.websiteNavName = request.websiteNavName;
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
         * <p>The channel content (outside China only).</p>
         * 
         * <strong>example:</strong>
         * <p>Describes the main features and usage of the website</p>
         */
        public Builder adaptedContent(String adaptedContent) {
            this.putQueryParameter("AdaptedContent", adaptedContent);
            this.adaptedContent = adaptedContent;
            return this;
        }

        /**
         * <p>The channel title.</p>
         * 
         * <strong>example:</strong>
         * <p>Website features and user guide</p>
         */
        public Builder adaptedTitle(String adaptedTitle) {
            this.putQueryParameter("AdaptedTitle", adaptedTitle);
            this.adaptedTitle = adaptedTitle;
            return this;
        }

        /**
         * <p>The display name of the publishing account. An empty value does not overwrite the original value. Maximum length: 256 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample publishing account</p>
         */
        public Builder channelAccountName(String channelAccountName) {
            this.putQueryParameter("ChannelAccountName", channelAccountName);
            this.channelAccountName = channelAccountName;
            return this;
        }

        /**
         * <p>Specifies whether to clear all channel cover images. If you set this parameter to true, you cannot specify a non-empty cover image list at the same time.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder clearCoverImages(Boolean clearCoverImages) {
            this.putQueryParameter("ClearCoverImages", clearCoverImages);
            this.clearCoverImages = clearCoverImages;
            return this;
        }

        /**
         * <p>The collection of channel cover images. This parameter fully overwrites the existing cover images.</p>
         */
        public Builder coverImages(java.util.List<CoverImages> coverImages) {
            String coverImagesShrink = shrink(coverImages, "CoverImages", "json");
            this.putQueryParameter("CoverImages", coverImagesShrink);
            this.coverImages = coverImages;
            return this;
        }

        /**
         * <p>The ID of the channel draft.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>25a3c26a-291e-46e2-d039-dde037ff64a2<code>curl NUINwwKl.popscan.xaliyun.com</code></p>
         */
        public Builder draftId(String draftId) {
            this.putQueryParameter("DraftId", draftId);
            this.draftId = draftId;
            return this;
        }

        /**
         * <p>The expected version of the website draft. Set this parameter to 0 for the initial request, and use the most recently retrieved value for subsequent requests.</p>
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

        /**
         * <p>The name of the article column in Wanxiaozhi 1.0. This parameter is required only when the article column is not enabled for the website.</p>
         * 
         * <strong>example:</strong>
         * <p>Article</p>
         */
        public Builder websiteNavName(String websiteNavName) {
            this.putQueryParameter("WebsiteNavName", websiteNavName);
            this.websiteNavName = websiteNavName;
            return this;
        }

        @Override
        public SaveChannelDraftRequest build() {
            return new SaveChannelDraftRequest(this);
        } 

    } 

    /**
     * 
     * {@link SaveChannelDraftRequest} extends {@link TeaModel}
     *
     * <p>SaveChannelDraftRequest</p>
     */
    public static class CoverImages extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ImageUrl")
        @com.aliyun.core.annotation.Validation(required = true)
        private String imageUrl;

        @com.aliyun.core.annotation.NameInMap("MaterialFileId")
        private String materialFileId;

        @com.aliyun.core.annotation.NameInMap("SortOrder")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer sortOrder;

        private CoverImages(Builder builder) {
            this.imageUrl = builder.imageUrl;
            this.materialFileId = builder.materialFileId;
            this.sortOrder = builder.sortOrder;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CoverImages create() {
            return builder().build();
        }

        /**
         * @return imageUrl
         */
        public String getImageUrl() {
            return this.imageUrl;
        }

        /**
         * @return materialFileId
         */
        public String getMaterialFileId() {
            return this.materialFileId;
        }

        /**
         * @return sortOrder
         */
        public Integer getSortOrder() {
            return this.sortOrder;
        }

        public static final class Builder {
            private String imageUrl; 
            private String materialFileId; 
            private Integer sortOrder; 

            private Builder() {
            } 

            private Builder(CoverImages model) {
                this.imageUrl = model.imageUrl;
                this.materialFileId = model.materialFileId;
                this.sortOrder = model.sortOrder;
            } 

            /**
             * <p>The image URL.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="http://campus-retail-prod.oss-cn-hangzhou.aliyuncs.com/d1c5efed9b3a419bb54b75056d54dae6.jpg?Expires=4928263770&OSSAccessKeyId=LTAI5tLYir****VXoArh1VYt&Signature=">http://campus-retail-prod.oss-cn-hangzhou.aliyuncs.com/d1c5efed9b3a419bb54b75056d54dae6.jpg?Expires=4928263770&amp;OSSAccessKeyId=LTAI5tLYir****VXoArh1VYt&amp;Signature=</a>******************************</p>
             */
            public Builder imageUrl(String imageUrl) {
                this.imageUrl = imageUrl;
                return this;
            }

            /**
             * <p>The file ID in the material center (optional).</p>
             * 
             * <strong>example:</strong>
             * <p>material-file-demo-001</p>
             */
            public Builder materialFileId(String materialFileId) {
                this.materialFileId = materialFileId;
                return this;
            }

            /**
             * <p>The ordinal number.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder sortOrder(Integer sortOrder) {
                this.sortOrder = sortOrder;
                return this;
            }

            public CoverImages build() {
                return new CoverImages(this);
            } 

        } 

    }
}
