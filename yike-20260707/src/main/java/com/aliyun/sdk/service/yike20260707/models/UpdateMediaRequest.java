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
 * {@link UpdateMediaRequest} extends {@link RequestModel}
 *
 * <p>UpdateMediaRequest</p>
 */
public class UpdateMediaRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppendTags")
    private Boolean appendTags;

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
    @com.aliyun.core.annotation.NameInMap("InputURL")
    private String inputURL;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MediaId")
    private String mediaId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MediaTags")
    private String mediaTags;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Title")
    private String title;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserData")
    private String userData;

    private UpdateMediaRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.appendTags = builder.appendTags;
        this.bizConfig = builder.bizConfig;
        this.categoryId = builder.categoryId;
        this.coverURL = builder.coverURL;
        this.description = builder.description;
        this.dynamicMetaData = builder.dynamicMetaData;
        this.inputURL = builder.inputURL;
        this.mediaId = builder.mediaId;
        this.mediaTags = builder.mediaTags;
        this.title = builder.title;
        this.userData = builder.userData;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateMediaRequest create() {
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
     * @return appendTags
     */
    public Boolean getAppendTags() {
        return this.appendTags;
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
     * @return inputURL
     */
    public String getInputURL() {
        return this.inputURL;
    }

    /**
     * @return mediaId
     */
    public String getMediaId() {
        return this.mediaId;
    }

    /**
     * @return mediaTags
     */
    public String getMediaTags() {
        return this.mediaTags;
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

    public static final class Builder extends Request.Builder<UpdateMediaRequest, Builder> {
        private String regionId; 
        private Boolean appendTags; 
        private String bizConfig; 
        private Long categoryId; 
        private String coverURL; 
        private String description; 
        private String dynamicMetaData; 
        private String inputURL; 
        private String mediaId; 
        private String mediaTags; 
        private String title; 
        private String userData; 

        private Builder() {
            super();
        } 

        private Builder(UpdateMediaRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.appendTags = request.appendTags;
            this.bizConfig = request.bizConfig;
            this.categoryId = request.categoryId;
            this.coverURL = request.coverURL;
            this.description = request.description;
            this.dynamicMetaData = request.dynamicMetaData;
            this.inputURL = request.inputURL;
            this.mediaId = request.mediaId;
            this.mediaTags = request.mediaTags;
            this.title = request.title;
            this.userData = request.userData;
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
         * <p>Specifies whether to update the Tags field in append mode.</p>
         */
        public Builder appendTags(Boolean appendTags) {
            this.putQueryParameter("AppendTags", appendTags);
            this.appendTags = appendTags;
            return this;
        }

        /**
         * <p>The business configuration, as a JSON string.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;UrlType&quot;:&quot;raw&quot;}</p>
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
         * <p>The cover image. Valid only for video media assets.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://bullet-time-20240910.oss-cn-shanghai.aliyuncs.com/ice-generated/a97255309a7c71f093d3e7f6d75a6302/snapshots/normal/2a4030b1950443048f3e3f81489d57eb-00001.jpg">https://bullet-time-20240910.oss-cn-shanghai.aliyuncs.com/ice-generated/a97255309a7c71f093d3e7f6d75a6302/snapshots/normal/2a4030b1950443048f3e3f81489d57eb-00001.jpg</a></p>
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
         * <p>The media type of the media asset.</p>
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
         * <p>The media asset ID.</p>
         * 
         * <strong>example:</strong>
         * <p><strong><strong>20b48fb04483915d4f2cd8ac</strong></strong></p>
         */
        public Builder mediaId(String mediaId) {
            this.putQueryParameter("MediaId", mediaId);
            this.mediaId = mediaId;
            return this;
        }

        /**
         * <p>The tags. Separate multiple tags with commas.</p>
         * 
         * <strong>example:</strong>
         * <p>CapCut animation</p>
         */
        public Builder mediaTags(String mediaTags) {
            this.putQueryParameter("MediaTags", mediaTags);
            this.mediaTags = mediaTags;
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
         * <p>The user data. Maximum size: 1024 bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder userData(String userData) {
            this.putQueryParameter("UserData", userData);
            this.userData = userData;
            return this;
        }

        @Override
        public UpdateMediaRequest build() {
            return new UpdateMediaRequest(this);
        } 

    } 

}
