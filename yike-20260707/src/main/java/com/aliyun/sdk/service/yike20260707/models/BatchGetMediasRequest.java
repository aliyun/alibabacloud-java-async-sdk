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
 * {@link BatchGetMediasRequest} extends {@link RequestModel}
 *
 * <p>BatchGetMediasRequest</p>
 */
public class BatchGetMediasRequest extends Request {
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
    @com.aliyun.core.annotation.NameInMap("IsPublicAsset")
    private Boolean isPublicAsset;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MediaIds")
    private String mediaIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProjectId")
    private String projectId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReferenceIds")
    private String referenceIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReturnDynamicMeta")
    private Boolean returnDynamicMeta;

    private BatchGetMediasRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.authTimeout = builder.authTimeout;
        this.bizConfig = builder.bizConfig;
        this.isPublicAsset = builder.isPublicAsset;
        this.mediaIds = builder.mediaIds;
        this.projectId = builder.projectId;
        this.referenceIds = builder.referenceIds;
        this.returnDynamicMeta = builder.returnDynamicMeta;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BatchGetMediasRequest create() {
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
     * @return isPublicAsset
     */
    public Boolean getIsPublicAsset() {
        return this.isPublicAsset;
    }

    /**
     * @return mediaIds
     */
    public String getMediaIds() {
        return this.mediaIds;
    }

    /**
     * @return projectId
     */
    public String getProjectId() {
        return this.projectId;
    }

    /**
     * @return referenceIds
     */
    public String getReferenceIds() {
        return this.referenceIds;
    }

    /**
     * @return returnDynamicMeta
     */
    public Boolean getReturnDynamicMeta() {
        return this.returnDynamicMeta;
    }

    public static final class Builder extends Request.Builder<BatchGetMediasRequest, Builder> {
        private String regionId; 
        private Long authTimeout; 
        private String bizConfig; 
        private Boolean isPublicAsset; 
        private String mediaIds; 
        private String projectId; 
        private String referenceIds; 
        private Boolean returnDynamicMeta; 

        private Builder() {
            super();
        } 

        private Builder(BatchGetMediasRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.authTimeout = request.authTimeout;
            this.bizConfig = request.bizConfig;
            this.isPublicAsset = request.isPublicAsset;
            this.mediaIds = request.mediaIds;
            this.projectId = request.projectId;
            this.referenceIds = request.referenceIds;
            this.returnDynamicMeta = request.returnDynamicMeta;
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
         * <p>The validity period of the authenticated file access URL. Unit: seconds.</p>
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
         * <p>The business configurations in JSON string format.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;test&quot;:&quot;codex&quot;}</p>
         */
        public Builder bizConfig(String bizConfig) {
            this.putQueryParameter("BizConfig", bizConfig);
            this.bizConfig = bizConfig;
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
         * <p>The IDs of all media assets to be queried, separated by commas.</p>
         * 
         * <strong>example:</strong>
         * <p><strong><strong><strong>b48fb04483915d4f2cd8</strong></strong></strong>,<strong><strong><strong>c48fb37407365d4f2cd8</strong></strong></strong></p>
         */
        public Builder mediaIds(String mediaIds) {
            this.putQueryParameter("MediaIds", mediaIds);
            this.mediaIds = mediaIds;
            return this;
        }

        /**
         * <p>The project ID, used to filter media assets under a specified project. If both ProjectId and ProductionId in BizConfig are specified, ProjectId takes precedence.</p>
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
         * <p>The custom unique identifiers defined by the customer.</p>
         * 
         * <strong>example:</strong>
         * <p>md435<strong><strong>36754,md435</strong></strong>34138</p>
         */
        public Builder referenceIds(String referenceIds) {
            this.putQueryParameter("ReferenceIds", referenceIds);
            this.referenceIds = referenceIds;
            return this;
        }

        /**
         * <p>Specifies whether to return dynamic metadata.</p>
         */
        public Builder returnDynamicMeta(Boolean returnDynamicMeta) {
            this.putQueryParameter("ReturnDynamicMeta", returnDynamicMeta);
            this.returnDynamicMeta = returnDynamicMeta;
            return this;
        }

        @Override
        public BatchGetMediasRequest build() {
            return new BatchGetMediasRequest(this);
        } 

    } 

}
