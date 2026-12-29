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
 * {@link GetMediaRequest} extends {@link RequestModel}
 *
 * <p>GetMediaRequest</p>
 */
public class GetMediaRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AuthTimeout")
    private Long authTimeout;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizConfig")
    private String bizConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InputURL")
    private String inputURL;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IsPublicAsset")
    private Boolean isPublicAsset;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MediaId")
    private String mediaId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProjectId")
    private String projectId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReferenceId")
    private String referenceId;

    private GetMediaRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.authTimeout = builder.authTimeout;
        this.bizConfig = builder.bizConfig;
        this.inputURL = builder.inputURL;
        this.isPublicAsset = builder.isPublicAsset;
        this.mediaId = builder.mediaId;
        this.projectId = builder.projectId;
        this.referenceId = builder.referenceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetMediaRequest create() {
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
     * @return authTimeout
     */
    public Long getAuthTimeout() {
        return this.authTimeout;
    }

    /**
     * @return bizConfig
     */
    public String getBizConfig() {
        return this.bizConfig;
    }

    /**
     * @return inputURL
     */
    public String getInputURL() {
        return this.inputURL;
    }

    /**
     * @return isPublicAsset
     */
    public Boolean getIsPublicAsset() {
        return this.isPublicAsset;
    }

    /**
     * @return mediaId
     */
    public String getMediaId() {
        return this.mediaId;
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

    public static final class Builder extends Request.Builder<GetMediaRequest, Builder> {
        private String regionId; 
        private Long authTimeout; 
        private String bizConfig; 
        private String inputURL; 
        private Boolean isPublicAsset; 
        private String mediaId; 
        private String projectId; 
        private String referenceId; 

        private Builder() {
            super();
        } 

        private Builder(GetMediaRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.authTimeout = request.authTimeout;
            this.bizConfig = request.bizConfig;
            this.inputURL = request.inputURL;
            this.isPublicAsset = request.isPublicAsset;
            this.mediaId = request.mediaId;
            this.projectId = request.projectId;
            this.referenceId = request.referenceId;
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
         * <p>Specifies the validity period, in seconds, of the file URL that requires authentication for access.</p>
         * 
         * <strong>example:</strong>
         * <p>3600</p>
         */
        public Builder authTimeout(Long authTimeout) {
            this.putQueryParameter("AuthTimeout", authTimeout);
            this.authTimeout = authTimeout;
            return this;
        }

        /**
         * <p>The business configuration, which is a JSON string.</p>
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
         * <p>This parameter is currently unavailable.</p>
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
         * <p>Specifies whether to query public media assets.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder isPublicAsset(Boolean isPublicAsset) {
            this.putQueryParameter("IsPublicAsset", isPublicAsset);
            this.isPublicAsset = isPublicAsset;
            return this;
        }

        /**
         * <p>The media asset ID. If specified, the system queries based on this ID and verifies whether it is a valid MediaId.</p>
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
         * <p>The project ID, used to filter media assets under a specified project. If both this parameter and ProductionId in BizConfig are specified, ProjectId takes precedence.</p>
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
         * <p>The custom unique identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>md435****36754</p>
         */
        public Builder referenceId(String referenceId) {
            this.putQueryParameter("ReferenceId", referenceId);
            this.referenceId = referenceId;
            return this;
        }

        @Override
        public GetMediaRequest build() {
            return new GetMediaRequest(this);
        } 

    } 

}
