// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cloud_siem20241212.models;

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
 * {@link ListDataIngestionsRequest} extends {@link RequestModel}
 *
 * <p>ListDataIngestionsRequest</p>
 */
public class ListDataIngestionsRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DataIngestionIds")
    private java.util.List<String> dataIngestionIds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DataIngestionStatus")
    private String dataIngestionStatus;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DataIngestionTemplateIds")
    private java.util.List<String> dataIngestionTemplateIds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("NormalizationSchemaIds")
    private java.util.List<String> normalizationSchemaIds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ProductId")
    private String productId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RoleFor")
    private Long roleFor;

    private ListDataIngestionsRequest(Builder builder) {
        super(builder);
        this.dataIngestionIds = builder.dataIngestionIds;
        this.dataIngestionStatus = builder.dataIngestionStatus;
        this.dataIngestionTemplateIds = builder.dataIngestionTemplateIds;
        this.lang = builder.lang;
        this.normalizationSchemaIds = builder.normalizationSchemaIds;
        this.productId = builder.productId;
        this.regionId = builder.regionId;
        this.roleFor = builder.roleFor;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListDataIngestionsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dataIngestionIds
     */
    public java.util.List<String> getDataIngestionIds() {
        return this.dataIngestionIds;
    }

    /**
     * @return dataIngestionStatus
     */
    public String getDataIngestionStatus() {
        return this.dataIngestionStatus;
    }

    /**
     * @return dataIngestionTemplateIds
     */
    public java.util.List<String> getDataIngestionTemplateIds() {
        return this.dataIngestionTemplateIds;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return normalizationSchemaIds
     */
    public java.util.List<String> getNormalizationSchemaIds() {
        return this.normalizationSchemaIds;
    }

    /**
     * @return productId
     */
    public String getProductId() {
        return this.productId;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return roleFor
     */
    public Long getRoleFor() {
        return this.roleFor;
    }

    public static final class Builder extends Request.Builder<ListDataIngestionsRequest, Builder> {
        private java.util.List<String> dataIngestionIds; 
        private String dataIngestionStatus; 
        private java.util.List<String> dataIngestionTemplateIds; 
        private String lang; 
        private java.util.List<String> normalizationSchemaIds; 
        private String productId; 
        private String regionId; 
        private Long roleFor; 

        private Builder() {
            super();
        } 

        private Builder(ListDataIngestionsRequest request) {
            super(request);
            this.dataIngestionIds = request.dataIngestionIds;
            this.dataIngestionStatus = request.dataIngestionStatus;
            this.dataIngestionTemplateIds = request.dataIngestionTemplateIds;
            this.lang = request.lang;
            this.normalizationSchemaIds = request.normalizationSchemaIds;
            this.productId = request.productId;
            this.regionId = request.regionId;
            this.roleFor = request.roleFor;
        } 

        /**
         * <p>The list of data ingestion policy IDs.</p>
         */
        public Builder dataIngestionIds(java.util.List<String> dataIngestionIds) {
            String dataIngestionIdsShrink = shrink(dataIngestionIds, "DataIngestionIds", "simple");
            this.putBodyParameter("DataIngestionIds", dataIngestionIdsShrink);
            this.dataIngestionIds = dataIngestionIds;
            return this;
        }

        /**
         * <p>The data accessed state. Valid values:</p>
         * <ul>
         * <li>enabled: Enabled.</li>
         * <li>disabled: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>enabled</p>
         */
        public Builder dataIngestionStatus(String dataIngestionStatus) {
            this.putBodyParameter("DataIngestionStatus", dataIngestionStatus);
            this.dataIngestionStatus = dataIngestionStatus;
            return this;
        }

        /**
         * <p>The list of data ingestion template IDs.</p>
         */
        public Builder dataIngestionTemplateIds(java.util.List<String> dataIngestionTemplateIds) {
            String dataIngestionTemplateIdsShrink = shrink(dataIngestionTemplateIds, "DataIngestionTemplateIds", "simple");
            this.putBodyParameter("DataIngestionTemplateIds", dataIngestionTemplateIdsShrink);
            this.dataIngestionTemplateIds = dataIngestionTemplateIds;
            return this;
        }

        /**
         * <p>The language of the response message. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong> (default): Chinese.</li>
         * <li><strong>en</strong>: English.
         * Note: This parameter is actually required. If it is not provided, the API returns a 400 error: &quot;The specified Lang can not be empty.&quot;.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putBodyParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The list of normalization schema IDs.</p>
         */
        public Builder normalizationSchemaIds(java.util.List<String> normalizationSchemaIds) {
            String normalizationSchemaIdsShrink = shrink(normalizationSchemaIds, "NormalizationSchemaIds", "simple");
            this.putBodyParameter("NormalizationSchemaIds", normalizationSchemaIdsShrink);
            this.normalizationSchemaIds = normalizationSchemaIds;
            return this;
        }

        /**
         * <p>The product ID.</p>
         * 
         * <strong>example:</strong>
         * <p>alibaba_cloud_sas</p>
         */
        public Builder productId(String productId) {
            this.putBodyParameter("ProductId", productId);
            this.productId = productId;
            return this;
        }

        /**
         * <p>The region where the data management center for threat analysis is located. You must select the region of the management center based on the region where your assets are located. Valid values:</p>
         * <ul>
         * <li>cn-hangzhou: The assets are located in the Chinese mainland.</li>
         * <li>ap-southeast-1: The assets are located outside the Chinese mainland.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putBodyParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The ID of the user whose perspective the administrator switches to.</p>
         * 
         * <strong>example:</strong>
         * <p>173326*******</p>
         */
        public Builder roleFor(Long roleFor) {
            this.putBodyParameter("RoleFor", roleFor);
            this.roleFor = roleFor;
            return this;
        }

        @Override
        public ListDataIngestionsRequest build() {
            return new ListDataIngestionsRequest(this);
        } 

    } 

}
