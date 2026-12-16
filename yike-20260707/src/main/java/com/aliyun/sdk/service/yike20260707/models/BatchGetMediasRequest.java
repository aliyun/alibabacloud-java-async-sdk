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
    @com.aliyun.core.annotation.NameInMap("MediaIds")
    private String mediaIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReturnDynamicMeta")
    private Boolean returnDynamicMeta;

    private BatchGetMediasRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.authTimeout = builder.authTimeout;
        this.bizConfig = builder.bizConfig;
        this.mediaIds = builder.mediaIds;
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
     * @return mediaIds
     */
    public String getMediaIds() {
        return this.mediaIds;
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
        private String mediaIds; 
        private Boolean returnDynamicMeta; 

        private Builder() {
            super();
        } 

        private Builder(BatchGetMediasRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.authTimeout = request.authTimeout;
            this.bizConfig = request.bizConfig;
            this.mediaIds = request.mediaIds;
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
         * <p>The validity period of the authenticated file access URL, in seconds.</p>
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
         * <p>The business configuration as a JSON string.</p>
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
         * <p>The IDs of all media assets to query, separated by commas.</p>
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
