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
 * {@link ListNisTrafficAnalyzerDataMappingsResponseBody} extends {@link TeaModel}
 *
 * <p>ListNisTrafficAnalyzerDataMappingsResponseBody</p>
 */
public class ListNisTrafficAnalyzerDataMappingsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Mappings")
    private java.util.List<Mappings> mappings;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private ListNisTrafficAnalyzerDataMappingsResponseBody(Builder builder) {
        this.mappings = builder.mappings;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListNisTrafficAnalyzerDataMappingsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return mappings
     */
    public java.util.List<Mappings> getMappings() {
        return this.mappings;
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
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<Mappings> mappings; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListNisTrafficAnalyzerDataMappingsResponseBody model) {
            this.mappings = model.mappings;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * Mappings.
         */
        public Builder mappings(java.util.List<Mappings> mappings) {
            this.mappings = mappings;
            return this;
        }

        /**
         * MaxResults.
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * NextToken.
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * RequestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * TotalCount.
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListNisTrafficAnalyzerDataMappingsResponseBody build() {
            return new ListNisTrafficAnalyzerDataMappingsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListNisTrafficAnalyzerDataMappingsResponseBody} extends {@link TeaModel}
     *
     * <p>ListNisTrafficAnalyzerDataMappingsResponseBody</p>
     */
    public static class Mappings extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreationTime")
        private String creationTime;

        @com.aliyun.core.annotation.NameInMap("DataSourceId")
        private String dataSourceId;

        @com.aliyun.core.annotation.NameInMap("DataSourceOwnerId")
        private String dataSourceOwnerId;

        @com.aliyun.core.annotation.NameInMap("DataSourceRegionId")
        private String dataSourceRegionId;

        @com.aliyun.core.annotation.NameInMap("DataSourceType")
        private String dataSourceType;

        @com.aliyun.core.annotation.NameInMap("MappingId")
        private String mappingId;

        @com.aliyun.core.annotation.NameInMap("MappingName")
        private String mappingName;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("TrafficAnalyzerId")
        private String trafficAnalyzerId;

        private Mappings(Builder builder) {
            this.creationTime = builder.creationTime;
            this.dataSourceId = builder.dataSourceId;
            this.dataSourceOwnerId = builder.dataSourceOwnerId;
            this.dataSourceRegionId = builder.dataSourceRegionId;
            this.dataSourceType = builder.dataSourceType;
            this.mappingId = builder.mappingId;
            this.mappingName = builder.mappingName;
            this.status = builder.status;
            this.trafficAnalyzerId = builder.trafficAnalyzerId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Mappings create() {
            return builder().build();
        }

        /**
         * @return creationTime
         */
        public String getCreationTime() {
            return this.creationTime;
        }

        /**
         * @return dataSourceId
         */
        public String getDataSourceId() {
            return this.dataSourceId;
        }

        /**
         * @return dataSourceOwnerId
         */
        public String getDataSourceOwnerId() {
            return this.dataSourceOwnerId;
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

        public static final class Builder {
            private String creationTime; 
            private String dataSourceId; 
            private String dataSourceOwnerId; 
            private String dataSourceRegionId; 
            private String dataSourceType; 
            private String mappingId; 
            private String mappingName; 
            private String status; 
            private String trafficAnalyzerId; 

            private Builder() {
            } 

            private Builder(Mappings model) {
                this.creationTime = model.creationTime;
                this.dataSourceId = model.dataSourceId;
                this.dataSourceOwnerId = model.dataSourceOwnerId;
                this.dataSourceRegionId = model.dataSourceRegionId;
                this.dataSourceType = model.dataSourceType;
                this.mappingId = model.mappingId;
                this.mappingName = model.mappingName;
                this.status = model.status;
                this.trafficAnalyzerId = model.trafficAnalyzerId;
            } 

            /**
             * CreationTime.
             */
            public Builder creationTime(String creationTime) {
                this.creationTime = creationTime;
                return this;
            }

            /**
             * DataSourceId.
             */
            public Builder dataSourceId(String dataSourceId) {
                this.dataSourceId = dataSourceId;
                return this;
            }

            /**
             * DataSourceOwnerId.
             */
            public Builder dataSourceOwnerId(String dataSourceOwnerId) {
                this.dataSourceOwnerId = dataSourceOwnerId;
                return this;
            }

            /**
             * DataSourceRegionId.
             */
            public Builder dataSourceRegionId(String dataSourceRegionId) {
                this.dataSourceRegionId = dataSourceRegionId;
                return this;
            }

            /**
             * DataSourceType.
             */
            public Builder dataSourceType(String dataSourceType) {
                this.dataSourceType = dataSourceType;
                return this;
            }

            /**
             * MappingId.
             */
            public Builder mappingId(String mappingId) {
                this.mappingId = mappingId;
                return this;
            }

            /**
             * MappingName.
             */
            public Builder mappingName(String mappingName) {
                this.mappingName = mappingName;
                return this;
            }

            /**
             * Status.
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * TrafficAnalyzerId.
             */
            public Builder trafficAnalyzerId(String trafficAnalyzerId) {
                this.trafficAnalyzerId = trafficAnalyzerId;
                return this;
            }

            public Mappings build() {
                return new Mappings(this);
            } 

        } 

    }
}
