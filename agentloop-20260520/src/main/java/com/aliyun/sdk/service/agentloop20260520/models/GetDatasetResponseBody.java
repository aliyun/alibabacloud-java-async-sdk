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
         * <p>The time when the resource was created in RFC 3339 format.</p>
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
         * <p>The ID of the request.</p>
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
         * <p>The time when the resource was last updated in RFC 3339 format.</p>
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

}
