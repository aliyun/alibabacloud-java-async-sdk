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
 * {@link SddpGetTaskResponseBody} extends {@link TeaModel}
 *
 * <p>SddpGetTaskResponseBody</p>
 */
public class SddpGetTaskResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TaskDetail")
    private TaskDetail taskDetail;

    private SddpGetTaskResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.taskDetail = builder.taskDetail;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SddpGetTaskResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return taskDetail
     */
    public TaskDetail getTaskDetail() {
        return this.taskDetail;
    }

    public static final class Builder {
        private String requestId; 
        private TaskDetail taskDetail; 

        private Builder() {
        } 

        private Builder(SddpGetTaskResponseBody model) {
            this.requestId = model.requestId;
            this.taskDetail = model.taskDetail;
        } 

        /**
         * <p>The unique identifier of the request. You can use the ID to query call records.</p>
         * 
         * <strong>example:</strong>
         * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The task details, including the scheduling configuration, scan scope, enabling status, and run time.</p>
         */
        public Builder taskDetail(TaskDetail taskDetail) {
            this.taskDetail = taskDetail;
            return this;
        }

        public SddpGetTaskResponseBody build() {
            return new SddpGetTaskResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SddpGetTaskResponseBody} extends {@link TeaModel}
     *
     * <p>SddpGetTaskResponseBody</p>
     */
    public static class TaskDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Concurrency")
        private Integer concurrency;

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

        private TaskDetail(Builder builder) {
            this.concurrency = builder.concurrency;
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

        public static TaskDetail create() {
            return builder().build();
        }

        /**
         * @return concurrency
         */
        public Integer getConcurrency() {
            return this.concurrency;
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
            private Integer concurrency; 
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

            private Builder(TaskDetail model) {
                this.concurrency = model.concurrency;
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
             * <p>The number of concurrent scans configured for the task.</p>
             * 
             * <strong>example:</strong>
             * <p>4</p>
             */
            public Builder concurrency(Integer concurrency) {
                this.concurrency = concurrency;
                return this;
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
             * <p>The ID of the recognition task.</p>
             * 
             * <strong>example:</strong>
             * <p>452801</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>Specifies whether incremental scanning is enabled for the task. Valid values:</p>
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
             * <p>The name of the recognition task, which uses the bucket name.</p>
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
             * <p>The saved periodic scheduling configuration, returned as a JSON object string. After parsing, intervalType is a string and can be <code>EveryDay</code> (daily), <code>EveryWeek</code> (weekly), or <code>EveryMonth</code> (monthly). runHour and runMinute are integers. intervalDate is the day value within the period, ranging from 1 to 7 for weekly and 1 to 28 for monthly. For complete rules, see ScanPeriodConfig in SddpCreateTask.</p>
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
             * <p>The scheduling switch of the recognition task. Valid values:</p>
             * <ul>
             * <li><code>1</code>: Enabled. Periodic scheduling is allowed.</li>
             * <li><code>2</code>: Paused. Subsequent periodic tasks are not generated during the pause period.
             * You can modify the value by calling SddpUpdateTaskStatus.</li>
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
             * <p>The saved scan scope, returned as a JSON object string. After parsing, type is an integer. Valid values: <code>0</code> (the entire bucket) and <code>1</code> (filtered by conditions). bucketList is a string array. include and exclude are optional objects that contain the string keys path, prefix, and fileType. sampleRate and depth are optional integers. instantlyScan and incrementScan are booleans, which record the immediate scan and incremental scan settings saved when the task is created or updated. For complete rules, see UnStructIdentifyRange in SddpCreateTask.</p>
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

            public TaskDetail build() {
                return new TaskDetail(this);
            } 

        } 

    }
}
