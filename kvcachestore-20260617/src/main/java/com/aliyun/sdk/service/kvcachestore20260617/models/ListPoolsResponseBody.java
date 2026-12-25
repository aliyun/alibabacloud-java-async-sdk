// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.kvcachestore20260617.models;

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
 * {@link ListPoolsResponseBody} extends {@link TeaModel}
 *
 * <p>ListPoolsResponseBody</p>
 */
public class ListPoolsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("PageTotal")
    private Integer pageTotal;

    @com.aliyun.core.annotation.NameInMap("Pools")
    private java.util.List<Pools> pools;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private ListPoolsResponseBody(Builder builder) {
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.pageTotal = builder.pageTotal;
        this.pools = builder.pools;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListPoolsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return pageTotal
     */
    public Integer getPageTotal() {
        return this.pageTotal;
    }

    /**
     * @return pools
     */
    public java.util.List<Pools> getPools() {
        return this.pools;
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
        private Integer maxResults; 
        private String nextToken; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private Integer pageTotal; 
        private java.util.List<Pools> pools; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListPoolsResponseBody model) {
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.pageTotal = model.pageTotal;
            this.pools = model.pools;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The maximum number of entries returned for a single pagination request.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The cursor for the next page. This parameter is empty when no more data is available. This parameter is returned for cursor-based and default pagination, but is not returned when PageNumber and PageSize are explicitly specified.</p>
         * 
         * <strong>example:</strong>
         * <p>caeba0bbb2be03f84eb48b699f0a4883</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The current page number. This parameter is valid only when page number-based pagination is used.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page. This parameter is valid only when page number-based pagination is used.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The total number of pages. This parameter is returned only when page number-based pagination is used.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageTotal(Integer pageTotal) {
            this.pageTotal = pageTotal;
            return this;
        }

        /**
         * <p>The list of pools.</p>
         */
        public Builder pools(java.util.List<Pools> pools) {
            this.pools = pools;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>request-id-xxx</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of pools. This parameter is returned only when page number-based pagination is used or no pagination parameters are specified. The value is -1 when cursor-based pagination is used.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListPoolsResponseBody build() {
            return new ListPoolsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListPoolsResponseBody} extends {@link TeaModel}
     *
     * <p>ListPoolsResponseBody</p>
     */
    public static class Pools extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccessEndpoint")
        private String accessEndpoint;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("PoolId")
        private String poolId;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("ZoneId")
        private String zoneId;

        private Pools(Builder builder) {
            this.accessEndpoint = builder.accessEndpoint;
            this.createTime = builder.createTime;
            this.description = builder.description;
            this.name = builder.name;
            this.poolId = builder.poolId;
            this.regionId = builder.regionId;
            this.status = builder.status;
            this.zoneId = builder.zoneId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Pools create() {
            return builder().build();
        }

        /**
         * @return accessEndpoint
         */
        public String getAccessEndpoint() {
            return this.accessEndpoint;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return poolId
         */
        public String getPoolId() {
            return this.poolId;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return zoneId
         */
        public String getZoneId() {
            return this.zoneId;
        }

        public static final class Builder {
            private String accessEndpoint; 
            private String createTime; 
            private String description; 
            private String name; 
            private String poolId; 
            private String regionId; 
            private String status; 
            private String zoneId; 

            private Builder() {
            } 

            private Builder(Pools model) {
                this.accessEndpoint = model.accessEndpoint;
                this.createTime = model.createTime;
                this.description = model.description;
                this.name = model.name;
                this.poolId = model.poolId;
                this.regionId = model.regionId;
                this.status = model.status;
                this.zoneId = model.zoneId;
            } 

            /**
             * <p>The access endpoint, which is the user-side endpoint domain name. This parameter is returned only when the access link is active.</p>
             * 
             * <strong>example:</strong>
             * <p>ep-xxxxx.epsrv-xxxxx.cn-hangzhou.privatelink.aliyuncs.com</p>
             */
            public Builder accessEndpoint(String accessEndpoint) {
                this.accessEndpoint = accessEndpoint;
                return this;
            }

            /**
             * <p>The creation time in ISO 8601 format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-06-18T10:00:00Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The pool description.</p>
             * 
             * <strong>example:</strong>
             * <p>production g3 pool</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The pool name.</p>
             * 
             * <strong>example:</strong>
             * <p>production-pool</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>Pool ID</p>
             * 
             * <strong>example:</strong>
             * <p>g3p-xxxxx</p>
             */
            public Builder poolId(String poolId) {
                this.poolId = poolId;
                return this;
            }

            /**
             * <p>The region ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The pool status. Valid values: Creating, Created, Stopping, Stopped, Resuming, and Deleting.</p>
             * 
             * <strong>example:</strong>
             * <p>Created</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The zone ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-a</p>
             */
            public Builder zoneId(String zoneId) {
                this.zoneId = zoneId;
                return this;
            }

            public Pools build() {
                return new Pools(this);
            } 

        } 

    }
}
