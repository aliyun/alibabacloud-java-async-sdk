// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.yike20260707.models;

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
 * {@link ImportMediaRequest} extends {@link RequestModel}
 *
 * <p>ImportMediaRequest</p>
 */
public class ImportMediaRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizConfig")
    private String bizConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CategoryId")
    private Long categoryId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CoverURL")
    private String coverURL;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DynamicMetaData")
    private String dynamicMetaData;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EntityId")
    private String entityId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ImportSource")
    private String importSource;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InputURL")
    private String inputURL;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MediaTags")
    private String mediaTags;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MediaType")
    private String mediaType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Overwrite")
    private Boolean overwrite;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProjectId")
    private String projectId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReferenceId")
    private String referenceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegisterConfig")
    private String registerConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Title")
    private String title;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserData")
    private String userData;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("YikeAssetConfig")
    private String yikeAssetConfig;

    private ImportMediaRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.bizConfig = builder.bizConfig;
        this.categoryId = builder.categoryId;
        this.coverURL = builder.coverURL;
        this.description = builder.description;
        this.dynamicMetaData = builder.dynamicMetaData;
        this.entityId = builder.entityId;
        this.importSource = builder.importSource;
        this.inputURL = builder.inputURL;
        this.mediaTags = builder.mediaTags;
        this.mediaType = builder.mediaType;
        this.overwrite = builder.overwrite;
        this.projectId = builder.projectId;
        this.referenceId = builder.referenceId;
        this.registerConfig = builder.registerConfig;
        this.title = builder.title;
        this.userData = builder.userData;
        this.yikeAssetConfig = builder.yikeAssetConfig;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ImportMediaRequest create() {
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
     * @return bizConfig
     */
    public String getBizConfig() {
        return this.bizConfig;
    }

    /**
     * @return categoryId
     */
    public Long getCategoryId() {
        return this.categoryId;
    }

    /**
     * @return coverURL
     */
    public String getCoverURL() {
        return this.coverURL;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return dynamicMetaData
     */
    public String getDynamicMetaData() {
        return this.dynamicMetaData;
    }

    /**
     * @return entityId
     */
    public String getEntityId() {
        return this.entityId;
    }

    /**
     * @return importSource
     */
    public String getImportSource() {
        return this.importSource;
    }

    /**
     * @return inputURL
     */
    public String getInputURL() {
        return this.inputURL;
    }

    /**
     * @return mediaTags
     */
    public String getMediaTags() {
        return this.mediaTags;
    }

    /**
     * @return mediaType
     */
    public String getMediaType() {
        return this.mediaType;
    }

    /**
     * @return overwrite
     */
    public Boolean getOverwrite() {
        return this.overwrite;
    }

    /**
     * @return projectId
     */
    public String getProjectId() {
        return this.projectId;
    }

    /**
     * @return referenceId
     */
    public String getReferenceId() {
        return this.referenceId;
    }

    /**
     * @return registerConfig
     */
    public String getRegisterConfig() {
        return this.registerConfig;
    }

    /**
     * @return title
     */
    public String getTitle() {
        return this.title;
    }

    /**
     * @return userData
     */
    public String getUserData() {
        return this.userData;
    }

    /**
     * @return yikeAssetConfig
     */
    public String getYikeAssetConfig() {
        return this.yikeAssetConfig;
    }

    public static final class Builder extends Request.Builder<ImportMediaRequest, Builder> {
        private String regionId; 
        private String bizConfig; 
        private Long categoryId; 
        private String coverURL; 
        private String description; 
        private String dynamicMetaData; 
        private String entityId; 
        private String importSource; 
        private String inputURL; 
        private String mediaTags; 
        private String mediaType; 
        private Boolean overwrite; 
        private String projectId; 
        private String referenceId; 
        private String registerConfig; 
        private String title; 
        private String userData; 
        private String yikeAssetConfig; 

        private Builder() {
            super();
        } 

        private Builder(ImportMediaRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.bizConfig = request.bizConfig;
            this.categoryId = request.categoryId;
            this.coverURL = request.coverURL;
            this.description = request.description;
            this.dynamicMetaData = request.dynamicMetaData;
            this.entityId = request.entityId;
            this.importSource = request.importSource;
            this.inputURL = request.inputURL;
            this.mediaTags = request.mediaTags;
            this.mediaType = request.mediaType;
            this.overwrite = request.overwrite;
            this.projectId = request.projectId;
            this.referenceId = request.referenceId;
            this.registerConfig = request.registerConfig;
            this.title = request.title;
            this.userData = request.userData;
            this.yikeAssetConfig = request.yikeAssetConfig;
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
         * <p>The archive location of the media asset, in JSON format. You can specify ProductionId (project ID) and FolderId (folder ID). If you do not specify this parameter, the media asset is archived in the default project and default folder.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;ProductionId&quot;:&quot;pd_158518******8001&quot;}</p>
         */
        public Builder bizConfig(String bizConfig) {
            this.putQueryParameter("BizConfig", bizConfig);
            this.bizConfig = bizConfig;
            return this;
        }

        /**
         * <p>The category ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder categoryId(Long categoryId) {
            this.putQueryParameter("CategoryId", categoryId);
            this.categoryId = categoryId;
            return this;
        }

        /**
         * <p>The URL of the cover image. This parameter is valid only for video media assets.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://outin-55c9ab3fb1b911ee817b00163e32b0a3.oss-cn-shanghai.aliyuncs.com/60425a2758a971f181385017f0e90102/covers/ice-generated/d4aee2d6c6f84769ac89f18c667699c6-cover.png">https://outin-55c9ab3fb1b911ee817b00163e32b0a3.oss-cn-shanghai.aliyuncs.com/60425a2758a971f181385017f0e90102/covers/ice-generated/d4aee2d6c6f84769ac89f18c667699c6-cover.png</a></p>
         */
        public Builder coverURL(String coverURL) {
            this.putQueryParameter("CoverURL", coverURL);
            this.coverURL = coverURL;
            return this;
        }

        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The dynamic metadata.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder dynamicMetaData(String dynamicMetaData) {
            this.putQueryParameter("DynamicMetaData", dynamicMetaData);
            this.dynamicMetaData = dynamicMetaData;
            return this;
        }

        /**
         * <p>The entity ID.</p>
         * 
         * <strong>example:</strong>
         * <p>urn:cruise:mock-saml-idp</p>
         */
        public Builder entityId(String entityId) {
            this.putQueryParameter("EntityId", entityId);
            this.entityId = entityId;
            return this;
        }

        /**
         * <p>The source of the media asset. Set the value to url.</p>
         * 
         * <strong>example:</strong>
         * <p>url</p>
         */
        public Builder importSource(String importSource) {
            this.putQueryParameter("ImportSource", importSource);
            this.importSource = importSource;
            return this;
        }

        /**
         * <p>The URL of the media asset.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example-bucket.oss-cn-shanghai.aliyuncs.com/example.mp4">https://example-bucket.oss-cn-shanghai.aliyuncs.com/example.mp4</a></p>
         */
        public Builder inputURL(String inputURL) {
            this.putQueryParameter("InputURL", inputURL);
            this.inputURL = inputURL;
            return this;
        }

        /**
         * <p>The tags. Separate multiple tags with commas.</p>
         * 
         * <strong>example:</strong>
         * <p>Advanced image-to-video, AI-generated</p>
         */
        public Builder mediaTags(String mediaTags) {
            this.putQueryParameter("MediaTags", mediaTags);
            this.mediaTags = mediaTags;
            return this;
        }

        /**
         * <p>The type of the media asset.</p>
         * 
         * <strong>example:</strong>
         * <p>video</p>
         */
        public Builder mediaType(String mediaType) {
            this.putQueryParameter("MediaType", mediaType);
            this.mediaType = mediaType;
            return this;
        }

        /**
         * <p>Specifies whether to overwrite existing media assets.</p>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        public Builder overwrite(Boolean overwrite) {
            this.putQueryParameter("Overwrite", overwrite);
            this.overwrite = overwrite;
            return this;
        }

        /**
         * <p>The project ID.</p>
         * 
         * <strong>example:</strong>
         * <p>pd_123456</p>
         */
        public Builder projectId(String projectId) {
            this.putQueryParameter("ProjectId", projectId);
            this.projectId = projectId;
            return this;
        }

        /**
         * <p>The user-defined unique identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>md435****36754</p>
         */
        public Builder referenceId(String referenceId) {
            this.putQueryParameter("ReferenceId", referenceId);
            this.referenceId = referenceId;
            return this;
        }

        /**
         * <p>The configuration for registering the media asset.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;SearchLibName&quot;:&quot;AiSaasLib_34140718_MA&quot;}</p>
         */
        public Builder registerConfig(String registerConfig) {
            this.putQueryParameter("RegisterConfig", registerConfig);
            this.registerConfig = registerConfig;
            return this;
        }

        /**
         * <p>The title.</p>
         * 
         * <strong>example:</strong>
         * <p>title</p>
         */
        public Builder title(String title) {
            this.putQueryParameter("Title", title);
            this.title = title;
            return this;
        }

        /**
         * <p>The user data. The maximum size is 1,024 bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder userData(String userData) {
            this.putQueryParameter("UserData", userData);
            this.userData = userData;
            return this;
        }

        /**
         * <p>The properties of the media asset, in JSON format. Required properties that are not specified are populated with default values.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;MainUserId&quot;:&quot;158518******8001&quot;,&quot;MediaAssetType&quot;:&quot;HistoricalUpload&quot;}</p>
         */
        public Builder yikeAssetConfig(String yikeAssetConfig) {
            this.putQueryParameter("YikeAssetConfig", yikeAssetConfig);
            this.yikeAssetConfig = yikeAssetConfig;
            return this;
        }

        @Override
        public ImportMediaRequest build() {
            return new ImportMediaRequest(this);
        } 

    } 

}
