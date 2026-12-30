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
         * <p>The maximum number of entries per page in a paging query.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The query token. Set the value to the <code>NextToken</code> value returned from the previous API call.</p>
         * 
         * <strong>example:</strong>
         * <p>caeba0bbb2be03f84eb48b699f0a****</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The snapshot prefetch information.</p>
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
             * <p>The number of performance-preserved disks that can be concurrently created from the prefetched snapshot in a single operation.</p>
             * 
             * <strong>example:</strong>
             * <p>200</p>
             */
            public Builder availablePerformancePreservedCount(Integer availablePerformancePreservedCount) {
                this.availablePerformancePreservedCount = availablePerformancePreservedCount;
                return this;
            }

            /**
             * <p>The time when the prefetch disabling was completed. The time is displayed in the yyyy-MM-ddTHH:mm:ssZ format in accordance with the <a href="https://www.alibabacloud.com/help/en/ecs/developer-reference/iso-8601-time-format">ISO 8601</a> standard. The time is in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-06-20T10:01:00Z</p>
             */
            public Builder disabledTime(String disabledTime) {
                this.disabledTime = disabledTime;
                return this;
            }

            /**
             * <p>The time when the prefetch disabling started. The time is displayed in the yyyy-MM-ddTHH:mm:ssZ format in accordance with the <a href="https://www.alibabacloud.com/help/en/ecs/developer-reference/iso-8601-time-format">ISO 8601</a> standard. The time is in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-06-20T10:00:00Z</p>
             */
            public Builder disablingTime(String disablingTime) {
                this.disablingTime = disablingTime;
                return this;
            }

            /**
             * <p>The time when the prefetch was completed. The time is displayed in the yyyy-MM-ddTHH:mm:ssZ format in accordance with the <a href="https://www.alibabacloud.com/help/en/ecs/developer-reference/iso-8601-time-format">ISO 8601</a> standard. The time is in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-06-20T08:01:00Z</p>
             */
            public Builder enabledTime(String enabledTime) {
                this.enabledTime = enabledTime;
                return this;
            }

            /**
             * <p>The time when the prefetch was enabled. The time is displayed in the yyyy-MM-ddTHH:mm:ssZ format in accordance with the <a href="https://www.alibabacloud.com/help/en/ecs/developer-reference/iso-8601-time-format">ISO 8601</a> standard. The time is in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-06-20T08:00:00Z</p>
             */
            public Builder enablingTime(String enablingTime) {
                this.enablingTime = enablingTime;
                return this;
            }

            /**
             * <p>The maximum number of performance-preserved disks that can be concurrently created from the prefetched snapshot in a single operation.</p>
             * 
             * <strong>example:</strong>
             * <p>200</p>
             */
            public Builder maxConcurrencyCreateDiskCount(Integer maxConcurrencyCreateDiskCount) {
                this.maxConcurrencyCreateDiskCount = maxConcurrencyCreateDiskCount;
                return this;
            }

            /**
             * <p>The retention period of the snapshot prefetch.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder retentionHours(Integer retentionHours) {
                this.retentionHours = retentionHours;
                return this;
            }

            /**
             * <p>The ID of the snapshot.</p>
             * 
             * <strong>example:</strong>
             * <p>s-bp15ed6xe1yxeycg7****</p>
             */
            public Builder snapshotId(String snapshotId) {
                this.snapshotId = snapshotId;
                return this;
            }

            /**
             * <p>The prefetch status.</p>
             * 
             * <strong>example:</strong>
             * <p>Enabled</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The ID of the zone.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-h</p>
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
