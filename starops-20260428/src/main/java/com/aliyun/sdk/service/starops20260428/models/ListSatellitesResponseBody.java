// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.starops20260428.models;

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
 * {@link ListSatellitesResponseBody} extends {@link TeaModel}
 *
 * <p>ListSatellitesResponseBody</p>
 */
public class ListSatellitesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("satellites")
    private java.util.List<Satellites> satellites;

    @com.aliyun.core.annotation.NameInMap("total")
    private Long total;

    private ListSatellitesResponseBody(Builder builder) {
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.satellites = builder.satellites;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListSatellitesResponseBody create() {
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
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return satellites
     */
    public java.util.List<Satellites> getSatellites() {
        return this.satellites;
    }

    /**
     * @return total
     */
    public Long getTotal() {
        return this.total;
    }

    public static final class Builder {
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private java.util.List<Satellites> satellites; 
        private Long total; 

        private Builder() {
        } 

        private Builder(ListSatellitesResponseBody model) {
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.satellites = model.satellites;
            this.total = model.total;
        } 

        /**
         * <p>The maximum number of entries per page used for this query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token for the next page. An empty string indicates that no more results are available.</p>
         * 
         * <strong>example:</strong>
         * <p>example-next-token</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>0E5B3C2A-1D4F-4A6B-8C9D-7E1F2A3B4C5D</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The list of environment agents. Bound tokens are not included.</p>
         */
        public Builder satellites(java.util.List<Satellites> satellites) {
            this.satellites = satellites;
            return this;
        }

        /**
         * <p>The total number of environment agents.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder total(Long total) {
            this.total = total;
            return this;
        }

        public ListSatellitesResponseBody build() {
            return new ListSatellitesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListSatellitesResponseBody} extends {@link TeaModel}
     *
     * <p>ListSatellitesResponseBody</p>
     */
    public static class Satellites extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("createTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("satelliteId")
        private String satelliteId;

        @com.aliyun.core.annotation.NameInMap("satelliteName")
        private String satelliteName;

        @com.aliyun.core.annotation.NameInMap("updateTime")
        private String updateTime;

        private Satellites(Builder builder) {
            this.createTime = builder.createTime;
            this.description = builder.description;
            this.satelliteId = builder.satelliteId;
            this.satelliteName = builder.satelliteName;
            this.updateTime = builder.updateTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Satellites create() {
            return builder().build();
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
         * @return satelliteId
         */
        public String getSatelliteId() {
            return this.satelliteId;
        }

        /**
         * @return satelliteName
         */
        public String getSatelliteName() {
            return this.satelliteName;
        }

        /**
         * @return updateTime
         */
        public String getUpdateTime() {
            return this.updateTime;
        }

        public static final class Builder {
            private String createTime; 
            private String description; 
            private String satelliteId; 
            private String satelliteName; 
            private String updateTime; 

            private Builder() {
            } 

            private Builder(Satellites model) {
                this.createTime = model.createTime;
                this.description = model.description;
                this.satelliteId = model.satelliteId;
                this.satelliteName = model.satelliteName;
                this.updateTime = model.updateTime;
            } 

            /**
             * <p>The creation time in ISO 8601 format (UTC), accurate to seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-10-13T08:00:00Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The description of the environment agent. If not set, the value is an empty string.</p>
             * 
             * <strong>example:</strong>
             * <p>Environment agent in the production network</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The ID of the environment agent.</p>
             * 
             * <strong>example:</strong>
             * <p>sat-0123456789abcdef</p>
             */
            public Builder satelliteId(String satelliteId) {
                this.satelliteId = satelliteId;
                return this;
            }

            /**
             * <p>The name of the environment agent.</p>
             * 
             * <strong>example:</strong>
             * <p>prod-network</p>
             */
            public Builder satelliteName(String satelliteName) {
                this.satelliteName = satelliteName;
                return this;
            }

            /**
             * <p>The last update time in ISO 8601 format (UTC), accurate to seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-10-13T08:00:00Z</p>
             */
            public Builder updateTime(String updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            public Satellites build() {
                return new Satellites(this);
            } 

        } 

    }
}
