// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.nis20211216.models;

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
 * {@link ListNisTrafficAnalyzerDataMappingsRequest} extends {@link RequestModel}
 *
 * <p>ListNisTrafficAnalyzerDataMappingsRequest</p>
 */
public class ListNisTrafficAnalyzerDataMappingsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DataSourceId")
    private String dataSourceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DataSourceRegionId")
    private String dataSourceRegionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DataSourceType")
    private String dataSourceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MappingId")
    private String mappingId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MappingName")
    private String mappingName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TrafficAnalyzerId")
    private String trafficAnalyzerId;

    private ListNisTrafficAnalyzerDataMappingsRequest(Builder builder) {
        super(builder);
        this.dataSourceId = builder.dataSourceId;
        this.dataSourceRegionId = builder.dataSourceRegionId;
        this.dataSourceType = builder.dataSourceType;
        this.mappingId = builder.mappingId;
        this.mappingName = builder.mappingName;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.status = builder.status;
        this.trafficAnalyzerId = builder.trafficAnalyzerId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListNisTrafficAnalyzerDataMappingsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dataSourceId
     */
    public String getDataSourceId() {
        return this.dataSourceId;
    }

    /**
     * @return dataSourceRegionId
     */
    public String getDataSourceRegionId() {
        return this.dataSourceRegionId;
    }

    /**
     * @return dataSourceType
     */
    public String getDataSourceType() {
        return this.dataSourceType;
    }

    /**
     * @return mappingId
     */
    public String getMappingId() {
        return this.mappingId;
    }

    /**
     * @return mappingName
     */
    public String getMappingName() {
        return this.mappingName;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return trafficAnalyzerId
     */
    public String getTrafficAnalyzerId() {
        return this.trafficAnalyzerId;
    }

    public static final class Builder extends Request.Builder<ListNisTrafficAnalyzerDataMappingsRequest, Builder> {
        private String dataSourceId; 
        private String dataSourceRegionId; 
        private String dataSourceType; 
        private String mappingId; 
        private String mappingName; 
        private Integer maxResults; 
        private String nextToken; 
        private String status; 
        private String trafficAnalyzerId; 

        private Builder() {
            super();
        } 

        private Builder(ListNisTrafficAnalyzerDataMappingsRequest request) {
            super(request);
            this.dataSourceId = request.dataSourceId;
            this.dataSourceRegionId = request.dataSourceRegionId;
            this.dataSourceType = request.dataSourceType;
            this.mappingId = request.mappingId;
            this.mappingName = request.mappingName;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.status = request.status;
            this.trafficAnalyzerId = request.trafficAnalyzerId;
        } 

        /**
         * DataSourceId.
         */
        public Builder dataSourceId(String dataSourceId) {
            this.putQueryParameter("DataSourceId", dataSourceId);
            this.dataSourceId = dataSourceId;
            return this;
        }

        /**
         * DataSourceRegionId.
         */
        public Builder dataSourceRegionId(String dataSourceRegionId) {
            this.putQueryParameter("DataSourceRegionId", dataSourceRegionId);
            this.dataSourceRegionId = dataSourceRegionId;
            return this;
        }

        /**
         * DataSourceType.
         */
        public Builder dataSourceType(String dataSourceType) {
            this.putQueryParameter("DataSourceType", dataSourceType);
            this.dataSourceType = dataSourceType;
            return this;
        }

        /**
         * MappingId.
         */
        public Builder mappingId(String mappingId) {
            this.putQueryParameter("MappingId", mappingId);
            this.mappingId = mappingId;
            return this;
        }

        /**
         * MappingName.
         */
        public Builder mappingName(String mappingName) {
            this.putQueryParameter("MappingName", mappingName);
            this.mappingName = mappingName;
            return this;
        }

        /**
         * MaxResults.
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("MaxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * NextToken.
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * Status.
         */
        public Builder status(String status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        /**
         * TrafficAnalyzerId.
         */
        public Builder trafficAnalyzerId(String trafficAnalyzerId) {
            this.putQueryParameter("TrafficAnalyzerId", trafficAnalyzerId);
            this.trafficAnalyzerId = trafficAnalyzerId;
            return this;
        }

        @Override
        public ListNisTrafficAnalyzerDataMappingsRequest build() {
            return new ListNisTrafficAnalyzerDataMappingsRequest(this);
        } 

    } 

}
