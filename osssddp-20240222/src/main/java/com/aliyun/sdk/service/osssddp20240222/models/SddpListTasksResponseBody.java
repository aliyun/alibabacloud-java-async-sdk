// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.osssddp20240222.models;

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
 * {@link SddpListTasksResponseBody} extends {@link TeaModel}
 *
 * <p>SddpListTasksResponseBody</p>
 */
public class SddpListTasksResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    private Integer currentPage;

    @com.aliyun.core.annotation.NameInMap("Items")
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Long totalCount;

    private SddpListTasksResponseBody(Builder builder) {
        this.currentPage = builder.currentPage;
        this.items = builder.items;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SddpListTasksResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return currentPage
     */
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    /**
     * @return items
     */
    public java.util.List<Items> getItems() {
        return this.items;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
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
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private Integer currentPage; 
        private java.util.List<Items> items; 
        private Integer pageSize; 
        private String requestId; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(SddpListTasksResponseBody model) {
            this.currentPage = model.currentPage;
            this.items = model.items;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder currentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }

        /**
         * <p>The list of OSS identification tasks on the current page.</p>
         */
        public Builder items(java.util.List<Items> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>The number of entries returned per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The unique identifier of the request. You can use this ID to query call records.</p>
         * 
         * <strong>example:</strong>
         * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of entries that meet the query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public SddpListTasksResponseBody build() {
            return new SddpListTasksResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SddpListTasksResponseBody} extends {@link TeaModel}
     *
     * <p>SddpListTasksResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private Long gmtCreate;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("IncrementScan")
        private Boolean incrementScan;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("InstantlyScan")
        private Boolean instantlyScan;

        @com.aliyun.core.annotation.NameInMap("LastEndTime")
        private Long lastEndTime;

        @com.aliyun.core.annotation.NameInMap("LastFinishTime")
        private Long lastFinishTime;

        @com.aliyun.core.annotation.NameInMap("LastStartTime")
        private Long lastStartTime;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("ScanPeriodConfig")
        private String scanPeriodConfig;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        @com.aliyun.core.annotation.NameInMap("UnStructIdentifyRange")
        private String unStructIdentifyRange;

        private Items(Builder builder) {
            this.gmtCreate = builder.gmtCreate;
            this.id = builder.id;
            this.incrementScan = builder.incrementScan;
            this.instanceId = builder.instanceId;
            this.instantlyScan = builder.instantlyScan;
            this.lastEndTime = builder.lastEndTime;
            this.lastFinishTime = builder.lastFinishTime;
            this.lastStartTime = builder.lastStartTime;
            this.name = builder.name;
            this.regionId = builder.regionId;
            this.scanPeriodConfig = builder.scanPeriodConfig;
            this.status = builder.status;
            this.unStructIdentifyRange = builder.unStructIdentifyRange;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return gmtCreate
         */
        public Long getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return incrementScan
         */
        public Boolean getIncrementScan() {
            return this.incrementScan;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return instantlyScan
         */
        public Boolean getInstantlyScan() {
            return this.instantlyScan;
        }

        /**
         * @return lastEndTime
         */
        public Long getLastEndTime() {
            return this.lastEndTime;
        }

        /**
         * @return lastFinishTime
         */
        public Long getLastFinishTime() {
            return this.lastFinishTime;
        }

        /**
         * @return lastStartTime
         */
        public Long getLastStartTime() {
            return this.lastStartTime;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return scanPeriodConfig
         */
        public String getScanPeriodConfig() {
            return this.scanPeriodConfig;
        }

        /**
         * @return status
         */
        public Integer getStatus() {
            return this.status;
        }

        /**
         * @return unStructIdentifyRange
         */
        public String getUnStructIdentifyRange() {
            return this.unStructIdentifyRange;
        }

        public static final class Builder {
            private Long gmtCreate; 
            private Long id; 
            private Boolean incrementScan; 
            private String instanceId; 
            private Boolean instantlyScan; 
            private Long lastEndTime; 
            private Long lastFinishTime; 
            private Long lastStartTime; 
            private String name; 
            private String regionId; 
            private String scanPeriodConfig; 
            private Integer status; 
            private String unStructIdentifyRange; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.gmtCreate = model.gmtCreate;
                this.id = model.id;
                this.incrementScan = model.incrementScan;
                this.instanceId = model.instanceId;
                this.instantlyScan = model.instantlyScan;
                this.lastEndTime = model.lastEndTime;
                this.lastFinishTime = model.lastFinishTime;
                this.lastStartTime = model.lastStartTime;
                this.name = model.name;
                this.regionId = model.regionId;
                this.scanPeriodConfig = model.scanPeriodConfig;
                this.status = model.status;
                this.unStructIdentifyRange = model.unStructIdentifyRange;
            } 

            /**
             * <p>The time when the task was created. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1797552000000</p>
             */
            public Builder gmtCreate(Long gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The ID of the identification task.</p>
             * 
             * <strong>example:</strong>
             * <p>452801</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>Indicates whether incremental scan is enabled for the task. Valid values:</p>
             * <ul>
             * <li>true: Enabled.</li>
             * <li>false: Disabled.</li>
             * </ul>
             */
            public Builder incrementScan(Boolean incrementScan) {
                this.incrementScan = incrementScan;
                return this;
            }

            /**
             * <p>The ID of the data asset instance. This operation returns the name of the bucket that corresponds to the task.</p>
             * 
             * <strong>example:</strong>
             * <p>example-archive</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The saved immediate scan option. A value of true indicates that immediate scheduling is required when the configuration is saved.</p>
             */
            public Builder instantlyScan(Boolean instantlyScan) {
                this.instantlyScan = instantlyScan;
                return this;
            }

            /**
             * <p>The end time of the last run. The value is a UNIX timestamp in milliseconds. This parameter is empty if the end time is not recorded.</p>
             * 
             * <strong>example:</strong>
             * <p>1797555600000</p>
             */
            public Builder lastEndTime(Long lastEndTime) {
                this.lastEndTime = lastEndTime;
                return this;
            }

            /**
             * <p>The completion time of the last run, which corresponds to LastEndTime. The value is a UNIX timestamp in milliseconds. This parameter is empty if the end time is not recorded.</p>
             * 
             * <strong>example:</strong>
             * <p>1797555600000</p>
             */
            public Builder lastFinishTime(Long lastFinishTime) {
                this.lastFinishTime = lastFinishTime;
                return this;
            }

            /**
             * <p>The start time of the last run. The value is a UNIX timestamp in milliseconds. This parameter is empty if no run records exist.</p>
             * 
             * <strong>example:</strong>
             * <p>1797552000000</p>
             */
            public Builder lastStartTime(Long lastStartTime) {
                this.lastStartTime = lastStartTime;
                return this;
            }

            /**
             * <p>The name of the identification task, which is the bucket name.</p>
             * 
             * <strong>example:</strong>
             * <p>example-archive</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The ID of the OSS region.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The saved periodic scheduling configuration, returned as a JSON string. After parsing, intervalType is a string and can be EveryDay (daily), EveryWeek (weekly), or EveryMonth (monthly). runHour and runMinute are integers. intervalDate is the day value within the period, ranging from 1 to 7 for weekly and 1 to 28 for monthly. For complete rules, see ScanPeriodConfig in SddpCreateTask.</p>
             * <pre><code class="language-json">{
             *   &quot;intervalType&quot;: &quot;EveryWeek&quot;,
             *   &quot;intervalDate&quot;: &quot;1&quot;,
             *   &quot;runHour&quot;: 2,
             *   &quot;runMinute&quot;: 0
             * }
             * </code></pre>
             * 
             * <strong>example:</strong>
             * <p>{&quot;intervalType&quot;:&quot;EveryDay&quot;,&quot;runHour&quot;:2,&quot;runMinute&quot;:0}</p>
             */
            public Builder scanPeriodConfig(String scanPeriodConfig) {
                this.scanPeriodConfig = scanPeriodConfig;
                return this;
            }

            /**
             * <p>The scheduling status of the identification task. Valid values:</p>
             * <ul>
             * <li>1: Enabled. Periodic scheduling is allowed.</li>
             * <li>2: Paused. Subsequent periodic tasks are not generated during the pause period.
             * You can modify the status by calling SddpUpdateTaskStatus.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The saved scan scope, returned as a JSON string. After parsing, type is an integer. 0 indicates the entire bucket, and 1 indicates filtering by condition. bucketList is a string array. include and exclude are optional objects that contain the string keys path, prefix, and fileType. sampleRate and depth are optional integers. instantlyScan and incrementScan are booleans that record the immediate scan and incremental scan settings saved when the task is created or updated. For complete rules, see UnStructIdentifyRange in SddpCreateTask.</p>
             * <pre><code class="language-json">{
             *   &quot;type&quot;: 1,
             *   &quot;bucketList&quot;: [
             *     &quot;example-archive&quot;
             *   ],
             *   &quot;include&quot;: {
             *     &quot;path&quot;: &quot;reports&quot;,
             *     &quot;fileType&quot;: &quot;.pdf,.csv&quot;
             *   },
             *   &quot;exclude&quot;: {
             *     &quot;path&quot;: &quot;reports/archive&quot;
             *   },
             *   &quot;sampleRate&quot;: 100,
             *   &quot;depth&quot;: 3,
             *   &quot;instantlyScan&quot;: false,
             *   &quot;incrementScan&quot;: true
             * }
             * </code></pre>
             * 
             * <strong>example:</strong>
             * <p>{&quot;type&quot;:0,&quot;bucketList&quot;:[&quot;example-archive&quot;]}</p>
             */
            public Builder unStructIdentifyRange(String unStructIdentifyRange) {
                this.unStructIdentifyRange = unStructIdentifyRange;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
}
