// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ecs20140526.models;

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
 * {@link DescribeSnapshotWarmupsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeSnapshotWarmupsResponseBody</p>
 */
public class DescribeSnapshotWarmupsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SnapshotWarmups")
    private java.util.List<SnapshotWarmups> snapshotWarmups;

    private DescribeSnapshotWarmupsResponseBody(Builder builder) {
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.snapshotWarmups = builder.snapshotWarmups;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSnapshotWarmupsResponseBody create() {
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
     * @return snapshotWarmups
     */
    public java.util.List<SnapshotWarmups> getSnapshotWarmups() {
        return this.snapshotWarmups;
    }

    public static final class Builder {
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private java.util.List<SnapshotWarmups> snapshotWarmups; 

        private Builder() {
        } 

        private Builder(DescribeSnapshotWarmupsResponseBody model) {
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.snapshotWarmups = model.snapshotWarmups;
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
         * SnapshotWarmups.
         */
        public Builder snapshotWarmups(java.util.List<SnapshotWarmups> snapshotWarmups) {
            this.snapshotWarmups = snapshotWarmups;
            return this;
        }

        public DescribeSnapshotWarmupsResponseBody build() {
            return new DescribeSnapshotWarmupsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeSnapshotWarmupsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSnapshotWarmupsResponseBody</p>
     */
    public static class SnapshotWarmups extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AvailablePerformancePreservedCount")
        private Integer availablePerformancePreservedCount;

        @com.aliyun.core.annotation.NameInMap("DisabledTime")
        private String disabledTime;

        @com.aliyun.core.annotation.NameInMap("DisablingTime")
        private String disablingTime;

        @com.aliyun.core.annotation.NameInMap("EnabledTime")
        private String enabledTime;

        @com.aliyun.core.annotation.NameInMap("EnablingTime")
        private String enablingTime;

        @com.aliyun.core.annotation.NameInMap("MaxConcurrencyCreateDiskCount")
        private Integer maxConcurrencyCreateDiskCount;

        @com.aliyun.core.annotation.NameInMap("RetentionHours")
        private Integer retentionHours;

        @com.aliyun.core.annotation.NameInMap("SnapshotId")
        private String snapshotId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("ZoneId")
        private String zoneId;

        private SnapshotWarmups(Builder builder) {
            this.availablePerformancePreservedCount = builder.availablePerformancePreservedCount;
            this.disabledTime = builder.disabledTime;
            this.disablingTime = builder.disablingTime;
            this.enabledTime = builder.enabledTime;
            this.enablingTime = builder.enablingTime;
            this.maxConcurrencyCreateDiskCount = builder.maxConcurrencyCreateDiskCount;
            this.retentionHours = builder.retentionHours;
            this.snapshotId = builder.snapshotId;
            this.status = builder.status;
            this.zoneId = builder.zoneId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SnapshotWarmups create() {
            return builder().build();
        }

        /**
         * @return availablePerformancePreservedCount
         */
        public Integer getAvailablePerformancePreservedCount() {
            return this.availablePerformancePreservedCount;
        }

        /**
         * @return disabledTime
         */
        public String getDisabledTime() {
            return this.disabledTime;
        }

        /**
         * @return disablingTime
         */
        public String getDisablingTime() {
            return this.disablingTime;
        }

        /**
         * @return enabledTime
         */
        public String getEnabledTime() {
            return this.enabledTime;
        }

        /**
         * @return enablingTime
         */
        public String getEnablingTime() {
            return this.enablingTime;
        }

        /**
         * @return maxConcurrencyCreateDiskCount
         */
        public Integer getMaxConcurrencyCreateDiskCount() {
            return this.maxConcurrencyCreateDiskCount;
        }

        /**
         * @return retentionHours
         */
        public Integer getRetentionHours() {
            return this.retentionHours;
        }

        /**
         * @return snapshotId
         */
        public String getSnapshotId() {
            return this.snapshotId;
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
            private Integer availablePerformancePreservedCount; 
            private String disabledTime; 
            private String disablingTime; 
            private String enabledTime; 
            private String enablingTime; 
            private Integer maxConcurrencyCreateDiskCount; 
            private Integer retentionHours; 
            private String snapshotId; 
            private String status; 
            private String zoneId; 

            private Builder() {
            } 

            private Builder(SnapshotWarmups model) {
                this.availablePerformancePreservedCount = model.availablePerformancePreservedCount;
                this.disabledTime = model.disabledTime;
                this.disablingTime = model.disablingTime;
                this.enabledTime = model.enabledTime;
                this.enablingTime = model.enablingTime;
                this.maxConcurrencyCreateDiskCount = model.maxConcurrencyCreateDiskCount;
                this.retentionHours = model.retentionHours;
                this.snapshotId = model.snapshotId;
                this.status = model.status;
                this.zoneId = model.zoneId;
            } 

            /**
             * AvailablePerformancePreservedCount.
             */
            public Builder availablePerformancePreservedCount(Integer availablePerformancePreservedCount) {
                this.availablePerformancePreservedCount = availablePerformancePreservedCount;
                return this;
            }

            /**
             * DisabledTime.
             */
            public Builder disabledTime(String disabledTime) {
                this.disabledTime = disabledTime;
                return this;
            }

            /**
             * DisablingTime.
             */
            public Builder disablingTime(String disablingTime) {
                this.disablingTime = disablingTime;
                return this;
            }

            /**
             * EnabledTime.
             */
            public Builder enabledTime(String enabledTime) {
                this.enabledTime = enabledTime;
                return this;
            }

            /**
             * EnablingTime.
             */
            public Builder enablingTime(String enablingTime) {
                this.enablingTime = enablingTime;
                return this;
            }

            /**
             * MaxConcurrencyCreateDiskCount.
             */
            public Builder maxConcurrencyCreateDiskCount(Integer maxConcurrencyCreateDiskCount) {
                this.maxConcurrencyCreateDiskCount = maxConcurrencyCreateDiskCount;
                return this;
            }

            /**
             * RetentionHours.
             */
            public Builder retentionHours(Integer retentionHours) {
                this.retentionHours = retentionHours;
                return this;
            }

            /**
             * SnapshotId.
             */
            public Builder snapshotId(String snapshotId) {
                this.snapshotId = snapshotId;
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
             * ZoneId.
             */
            public Builder zoneId(String zoneId) {
                this.zoneId = zoneId;
                return this;
            }

            public SnapshotWarmups build() {
                return new SnapshotWarmups(this);
            } 

        } 

    }
}
