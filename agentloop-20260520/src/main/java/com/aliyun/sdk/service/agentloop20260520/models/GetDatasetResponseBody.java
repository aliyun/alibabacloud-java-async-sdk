// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentloop20260520.models;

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
 * {@link GetDatasetResponseBody} extends {@link TeaModel}
 *
 * <p>GetDatasetResponseBody</p>
 */
public class GetDatasetResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("agentSpace")
    private String agentSpace;

    @com.aliyun.core.annotation.NameInMap("attribution")
    private Attribution attribution;

    @com.aliyun.core.annotation.NameInMap("createTime")
    private String createTime;

    @com.aliyun.core.annotation.NameInMap("datasetName")
    private String datasetName;

    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("isFavorite")
    private Boolean isFavorite;

    @com.aliyun.core.annotation.NameInMap("labels")
    private java.util.Map<String, java.util.List<String>> labels;

    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("schema")
    private java.util.Map<String, IndexKey> schema;

    @com.aliyun.core.annotation.NameInMap("ttlDays")
    private Integer ttlDays;

    @com.aliyun.core.annotation.NameInMap("updateTime")
    private String updateTime;

    private GetDatasetResponseBody(Builder builder) {
        this.agentSpace = builder.agentSpace;
        this.attribution = builder.attribution;
        this.createTime = builder.createTime;
        this.datasetName = builder.datasetName;
        this.description = builder.description;
        this.isFavorite = builder.isFavorite;
        this.labels = builder.labels;
        this.regionId = builder.regionId;
        this.requestId = builder.requestId;
        this.schema = builder.schema;
        this.ttlDays = builder.ttlDays;
        this.updateTime = builder.updateTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetDatasetResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentSpace
     */
    public String getAgentSpace() {
        return this.agentSpace;
    }

    /**
     * @return attribution
     */
    public Attribution getAttribution() {
        return this.attribution;
    }

    /**
     * @return createTime
     */
    public String getCreateTime() {
        return this.createTime;
    }

    /**
     * @return datasetName
     */
    public String getDatasetName() {
        return this.datasetName;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return isFavorite
     */
    public Boolean getIsFavorite() {
        return this.isFavorite;
    }

    /**
     * @return labels
     */
    public java.util.Map<String, java.util.List<String>> getLabels() {
        return this.labels;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return schema
     */
    public java.util.Map<String, IndexKey> getSchema() {
        return this.schema;
    }

    /**
     * @return ttlDays
     */
    public Integer getTtlDays() {
        return this.ttlDays;
    }

    /**
     * @return updateTime
     */
    public String getUpdateTime() {
        return this.updateTime;
    }

    public static final class Builder {
        private String agentSpace; 
        private Attribution attribution; 
        private String createTime; 
        private String datasetName; 
        private String description; 
        private Boolean isFavorite; 
        private java.util.Map<String, java.util.List<String>> labels; 
        private String regionId; 
        private String requestId; 
        private java.util.Map<String, IndexKey> schema; 
        private Integer ttlDays; 
        private String updateTime; 

        private Builder() {
        } 

        private Builder(GetDatasetResponseBody model) {
            this.agentSpace = model.agentSpace;
            this.attribution = model.attribution;
            this.createTime = model.createTime;
            this.datasetName = model.datasetName;
            this.description = model.description;
            this.isFavorite = model.isFavorite;
            this.labels = model.labels;
            this.regionId = model.regionId;
            this.requestId = model.requestId;
            this.schema = model.schema;
            this.ttlDays = model.ttlDays;
            this.updateTime = model.updateTime;
        } 

        /**
         * <p>The name of the agent space.</p>
         * 
         * <strong>example:</strong>
         * <p>sop-agent</p>
         */
        public Builder agentSpace(String agentSpace) {
            this.agentSpace = agentSpace;
            return this;
        }

        /**
         * <p>The snapshot information of the open-source license and source attribution when copied from the data marketplace.</p>
         */
        public Builder attribution(Attribution attribution) {
            this.attribution = attribution;
            return this;
        }

        /**
         * <p>The time when the resource was created, in RFC 3339 format.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mm:ssZ</p>
         * 
         * <strong>example:</strong>
         * <p>2026-06-15T10:30:00Z</p>
         */
        public Builder createTime(String createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The name of the dataset.</p>
         * 
         * <strong>example:</strong>
         * <p>product_faq_dataset</p>
         */
        public Builder datasetName(String datasetName) {
            this.datasetName = datasetName;
            return this;
        }

        /**
         * <p>The description of the dataset.</p>
         * 
         * <strong>example:</strong>
         * <p>Product FAQ dataset for semantic search</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>Indicates whether the dataset is added to favorites.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder isFavorite(Boolean isFavorite) {
            this.isFavorite = isFavorite;
            return this;
        }

        /**
         * <p>The labels of the dataset.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;Agent&quot;: [&quot;Member Marketing&quot;]
         * }</p>
         */
        public Builder labels(java.util.Map<String, java.util.List<String>> labels) {
            this.labels = labels;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        public Builder regionId(String regionId) {
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>D17DE39E-6C62-50E3-9EB7-FDE41BB0D43D</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The table schema of the dataset.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;field1&quot;: {
         *         &quot;chn&quot;: false,
         *         &quot;embedding&quot;: null,
         *         &quot;jsonKeys&quot;: {
         *             &quot;test&quot;: {
         *                 &quot;chn&quot;: true,
         *                 &quot;type&quot;: &quot;text&quot;
         *             }
         *         },
         *         &quot;type&quot;: &quot;json&quot;
         *     }
         * }</p>
         */
        public Builder schema(java.util.Map<String, IndexKey> schema) {
            this.schema = schema;
            return this;
        }

        /**
         * <p>The data retention period in days.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        public Builder ttlDays(Integer ttlDays) {
            this.ttlDays = ttlDays;
            return this;
        }

        /**
         * <p>The time when the resource was last updated, in RFC 3339 format.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mm:ssZ</p>
         * 
         * <strong>example:</strong>
         * <p>2026-06-15T11:20:00Z</p>
         */
        public Builder updateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }

        public GetDatasetResponseBody build() {
            return new GetDatasetResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetDatasetResponseBody} extends {@link TeaModel}
     *
     * <p>GetDatasetResponseBody</p>
     */
    public static class Attribution extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("author")
        private String author;

        @com.aliyun.core.annotation.NameInMap("catalogId")
        private String catalogId;

        @com.aliyun.core.annotation.NameInMap("license")
        private String license;

        @com.aliyun.core.annotation.NameInMap("licenseText")
        private String licenseText;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("notice")
        private String notice;

        @com.aliyun.core.annotation.NameInMap("releaseId")
        private String releaseId;

        @com.aliyun.core.annotation.NameInMap("sha256")
        private String sha256;

        @com.aliyun.core.annotation.NameInMap("sourceUrl")
        private String sourceUrl;

        @com.aliyun.core.annotation.NameInMap("variantId")
        private String variantId;

        private Attribution(Builder builder) {
            this.author = builder.author;
            this.catalogId = builder.catalogId;
            this.license = builder.license;
            this.licenseText = builder.licenseText;
            this.name = builder.name;
            this.notice = builder.notice;
            this.releaseId = builder.releaseId;
            this.sha256 = builder.sha256;
            this.sourceUrl = builder.sourceUrl;
            this.variantId = builder.variantId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Attribution create() {
            return builder().build();
        }

        /**
         * @return author
         */
        public String getAuthor() {
            return this.author;
        }

        /**
         * @return catalogId
         */
        public String getCatalogId() {
            return this.catalogId;
        }

        /**
         * @return license
         */
        public String getLicense() {
            return this.license;
        }

        /**
         * @return licenseText
         */
        public String getLicenseText() {
            return this.licenseText;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return notice
         */
        public String getNotice() {
            return this.notice;
        }

        /**
         * @return releaseId
         */
        public String getReleaseId() {
            return this.releaseId;
        }

        /**
         * @return sha256
         */
        public String getSha256() {
            return this.sha256;
        }

        /**
         * @return sourceUrl
         */
        public String getSourceUrl() {
            return this.sourceUrl;
        }

        /**
         * @return variantId
         */
        public String getVariantId() {
            return this.variantId;
        }

        public static final class Builder {
            private String author; 
            private String catalogId; 
            private String license; 
            private String licenseText; 
            private String name; 
            private String notice; 
            private String releaseId; 
            private String sha256; 
            private String sourceUrl; 
            private String variantId; 

            private Builder() {
            } 

            private Builder(Attribution model) {
                this.author = model.author;
                this.catalogId = model.catalogId;
                this.license = model.license;
                this.licenseText = model.licenseText;
                this.name = model.name;
                this.notice = model.notice;
                this.releaseId = model.releaseId;
                this.sha256 = model.sha256;
                this.sourceUrl = model.sourceUrl;
                this.variantId = model.variantId;
            } 

            /**
             * <p>The author or publisher of the dataset.</p>
             * 
             * <strong>example:</strong>
             * <p>Datacurve AI</p>
             */
            public Builder author(String author) {
                this.author = author;
                return this;
            }

            /**
             * <p>The ID of the source entry in the data marketplace.</p>
             * 
             * <strong>example:</strong>
             * <p>deepswe</p>
             */
            public Builder catalogId(String catalogId) {
                this.catalogId = catalogId;
                return this;
            }

            /**
             * <p>The SPDX identifier of the open-source license.</p>
             * 
             * <strong>example:</strong>
             * <p>Apache-2.0</p>
             */
            public Builder license(String license) {
                this.license = license;
                return this;
            }

            /**
             * <p>The full text of the open-source license.</p>
             * 
             * <strong>example:</strong>
             * <p>Apache License, Version 2.0</p>
             */
            public Builder licenseText(String licenseText) {
                this.licenseText = licenseText;
                return this;
            }

            /**
             * <p>The name of the source dataset.</p>
             * 
             * <strong>example:</strong>
             * <p>DeepSWE</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The content of the open-source attribution notice.</p>
             * 
             * <strong>example:</strong>
             * <p>DeepSWE by Datacurve AI, licensed under Apache-2.0</p>
             */
            public Builder notice(String notice) {
                this.notice = notice;
                return this;
            }

            /**
             * <p>The version identifier of the source dataset.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-21</p>
             */
            public Builder releaseId(String releaseId) {
                this.releaseId = releaseId;
                return this;
            }

            /**
             * <p>The SHA-256 checksum of the source data package.</p>
             * 
             * <strong>example:</strong>
             * <p>0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
             */
            public Builder sha256(String sha256) {
                this.sha256 = sha256;
                return this;
            }

            /**
             * <p>The URL of the upstream open-source repository.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://github.com/datacurve-ai/deep-swe">https://github.com/datacurve-ai/deep-swe</a></p>
             */
            public Builder sourceUrl(String sourceUrl) {
                this.sourceUrl = sourceUrl;
                return this;
            }

            /**
             * <p>The variant identifier of the source dataset.</p>
             * 
             * <strong>example:</strong>
             * <p>sample-20</p>
             */
            public Builder variantId(String variantId) {
                this.variantId = variantId;
                return this;
            }

            public Attribution build() {
                return new Attribution(this);
            } 

        } 

    }
}
