// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataworks_public20240518.models;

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
 * {@link ListAlertRulesResponseBody} extends {@link TeaModel}
 *
 * <p>ListAlertRulesResponseBody</p>
 */
public class ListAlertRulesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("PagingInfo")
    private PagingInfo pagingInfo;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListAlertRulesResponseBody(Builder builder) {
        this.pagingInfo = builder.pagingInfo;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAlertRulesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return pagingInfo
     */
    public PagingInfo getPagingInfo() {
        return this.pagingInfo;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private PagingInfo pagingInfo; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListAlertRulesResponseBody model) {
            this.pagingInfo = model.pagingInfo;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The pagination information.</p>
         */
        public Builder pagingInfo(PagingInfo pagingInfo) {
            this.pagingInfo = pagingInfo;
            return this;
        }

        /**
         * <p>The request ID. You can use this ID to locate logs and troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>A6C6B486-E3A2-5D52-9E76-D938048****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListAlertRulesResponseBody build() {
            return new ListAlertRulesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAlertRulesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAlertRulesResponseBody</p>
     */
    public static class CycleAndTime extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CycleId")
        private Integer cycleId;

        @com.aliyun.core.annotation.NameInMap("Time")
        private String time;

        private CycleAndTime(Builder builder) {
            this.cycleId = builder.cycleId;
            this.time = builder.time;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CycleAndTime create() {
            return builder().build();
        }

        /**
         * @return cycleId
         */
        public Integer getCycleId() {
            return this.cycleId;
        }

        /**
         * @return time
         */
        public String getTime() {
            return this.time;
        }

        public static final class Builder {
            private Integer cycleId; 
            private String time; 

            private Builder() {
            } 

            private Builder(CycleAndTime model) {
                this.cycleId = model.cycleId;
                this.time = model.time;
            } 

            /**
             * <p>The cycle ID. Valid values: 1 to 288.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder cycleId(Integer cycleId) {
                this.cycleId = cycleId;
                return this;
            }

            /**
             * <p>The deadline for completion, in <code>hh:mm</code> format. Valid values for <code>hh</code>: 0 to 47. Valid values for <code>mm</code>: 0 to 59.</p>
             * 
             * <strong>example:</strong>
             * <p>01:00</p>
             */
            public Builder time(String time) {
                this.time = time;
                return this;
            }

            public CycleAndTime build() {
                return new CycleAndTime(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAlertRulesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAlertRulesResponseBody</p>
     */
    public static class CycleUnfinished extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CycleAndTime")
        private java.util.List<CycleAndTime> cycleAndTime;

        private CycleUnfinished(Builder builder) {
            this.cycleAndTime = builder.cycleAndTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CycleUnfinished create() {
            return builder().build();
        }

        /**
         * @return cycleAndTime
         */
        public java.util.List<CycleAndTime> getCycleAndTime() {
            return this.cycleAndTime;
        }

        public static final class Builder {
            private java.util.List<CycleAndTime> cycleAndTime; 

            private Builder() {
            } 

            private Builder(CycleUnfinished model) {
                this.cycleAndTime = model.cycleAndTime;
            } 

            /**
             * <p>The list of cycle and time configurations.</p>
             */
            public Builder cycleAndTime(java.util.List<CycleAndTime> cycleAndTime) {
                this.cycleAndTime = cycleAndTime;
                return this;
            }

            public CycleUnfinished build() {
                return new CycleUnfinished(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAlertRulesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAlertRulesResponseBody</p>
     */
    public static class Error extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AutoRerunAlertEnabled")
        private Boolean autoRerunAlertEnabled;

        @com.aliyun.core.annotation.NameInMap("StreamTaskIds")
        private java.util.List<Long> streamTaskIds;

        private Error(Builder builder) {
            this.autoRerunAlertEnabled = builder.autoRerunAlertEnabled;
            this.streamTaskIds = builder.streamTaskIds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Error create() {
            return builder().build();
        }

        /**
         * @return autoRerunAlertEnabled
         */
        public Boolean getAutoRerunAlertEnabled() {
            return this.autoRerunAlertEnabled;
        }

        /**
         * @return streamTaskIds
         */
        public java.util.List<Long> getStreamTaskIds() {
            return this.streamTaskIds;
        }

        public static final class Builder {
            private Boolean autoRerunAlertEnabled; 
            private java.util.List<Long> streamTaskIds; 

            private Builder() {
            } 

            private Builder(Error model) {
                this.autoRerunAlertEnabled = model.autoRerunAlertEnabled;
                this.streamTaskIds = model.streamTaskIds;
            } 

            /**
             * <p>Specifies whether to generate an alert when an offline task is automatically rerun due to a failure.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder autoRerunAlertEnabled(Boolean autoRerunAlertEnabled) {
                this.autoRerunAlertEnabled = autoRerunAlertEnabled;
                return this;
            }

            /**
             * <p>The IDs of the real-time computing tasks to be monitored.</p>
             */
            public Builder streamTaskIds(java.util.List<Long> streamTaskIds) {
                this.streamTaskIds = streamTaskIds;
                return this;
            }

            public Error build() {
                return new Error(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAlertRulesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAlertRulesResponseBody</p>
     */
    public static class InstanceErrorCount extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Count")
        private Integer count;

        private InstanceErrorCount(Builder builder) {
            this.count = builder.count;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InstanceErrorCount create() {
            return builder().build();
        }

        /**
         * @return count
         */
        public Integer getCount() {
            return this.count;
        }

        public static final class Builder {
            private Integer count; 

            private Builder() {
            } 

            private Builder(InstanceErrorCount model) {
                this.count = model.count;
            } 

            /**
             * <p>The number of error task instances. Valid values: 1 to 10000.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder count(Integer count) {
                this.count = count;
                return this;
            }

            public InstanceErrorCount build() {
                return new InstanceErrorCount(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAlertRulesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAlertRulesResponseBody</p>
     */
    public static class InstanceErrorPercentage extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Percentage")
        private Integer percentage;

        private InstanceErrorPercentage(Builder builder) {
            this.percentage = builder.percentage;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InstanceErrorPercentage create() {
            return builder().build();
        }

        /**
         * @return percentage
         */
        public Integer getPercentage() {
            return this.percentage;
        }

        public static final class Builder {
            private Integer percentage; 

            private Builder() {
            } 

            private Builder(InstanceErrorPercentage model) {
                this.percentage = model.percentage;
            } 

            /**
             * <p>The proportion of error instances. Valid values: 1 to 100.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder percentage(Integer percentage) {
                this.percentage = percentage;
                return this;
            }

            public InstanceErrorPercentage build() {
                return new InstanceErrorPercentage(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAlertRulesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAlertRulesResponseBody</p>
     */
    public static class InstanceTransferFluctuate extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Percentage")
        private Integer percentage;

        @com.aliyun.core.annotation.NameInMap("Trend")
        private String trend;

        private InstanceTransferFluctuate(Builder builder) {
            this.percentage = builder.percentage;
            this.trend = builder.trend;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InstanceTransferFluctuate create() {
            return builder().build();
        }

        /**
         * @return percentage
         */
        public Integer getPercentage() {
            return this.percentage;
        }

        /**
         * @return trend
         */
        public String getTrend() {
            return this.trend;
        }

        public static final class Builder {
            private Integer percentage; 
            private String trend; 

            private Builder() {
            } 

            private Builder(InstanceTransferFluctuate model) {
                this.percentage = model.percentage;
                this.trend = model.trend;
            } 

            /**
             * <p>The percentage of fluctuation in task-to-instance transfers. Valid values: 1 to 100.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder percentage(Integer percentage) {
                this.percentage = percentage;
                return this;
            }

            /**
             * <p>The type of fluctuation in task-to-instance transfers. Valid values:</p>
             * <ul>
             * <li>abs: Absolute value.</li>
             * <li>increase: Increase.</li>
             * <li>decrease: Decrease.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>abs</p>
             */
            public Builder trend(String trend) {
                this.trend = trend;
                return this;
            }

            public InstanceTransferFluctuate build() {
                return new InstanceTransferFluctuate(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAlertRulesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAlertRulesResponseBody</p>
     */
    public static class Timeout extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TimeoutInMinutes")
        private Integer timeoutInMinutes;

        private Timeout(Builder builder) {
            this.timeoutInMinutes = builder.timeoutInMinutes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Timeout create() {
            return builder().build();
        }

        /**
         * @return timeoutInMinutes
         */
        public Integer getTimeoutInMinutes() {
            return this.timeoutInMinutes;
        }

        public static final class Builder {
            private Integer timeoutInMinutes; 

            private Builder() {
            } 

            private Builder(Timeout model) {
                this.timeoutInMinutes = model.timeoutInMinutes;
            } 

            /**
             * <p>The timeout period. Unit: minutes.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder timeoutInMinutes(Integer timeoutInMinutes) {
                this.timeoutInMinutes = timeoutInMinutes;
                return this;
            }

            public Timeout build() {
                return new Timeout(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAlertRulesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAlertRulesResponseBody</p>
     */
    public static class UnFinished extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("UnFinishedTime")
        private String unFinishedTime;

        private UnFinished(Builder builder) {
            this.unFinishedTime = builder.unFinishedTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UnFinished create() {
            return builder().build();
        }

        /**
         * @return unFinishedTime
         */
        public String getUnFinishedTime() {
            return this.unFinishedTime;
        }

        public static final class Builder {
            private String unFinishedTime; 

            private Builder() {
            } 

            private Builder(UnFinished model) {
                this.unFinishedTime = model.unFinishedTime;
            } 

            /**
             * <p>The deadline for completion, in <code>hh:mm</code> format. Valid values for <code>hh</code>: 0 to 47. Valid values for <code>mm</code>: 0 to 59.</p>
             * 
             * <strong>example:</strong>
             * <p>12:00</p>
             */
            public Builder unFinishedTime(String unFinishedTime) {
                this.unFinishedTime = unFinishedTime;
                return this;
            }

            public UnFinished build() {
                return new UnFinished(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAlertRulesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAlertRulesResponseBody</p>
     */
    public static class Extension extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CycleUnfinished")
        private CycleUnfinished cycleUnfinished;

        @com.aliyun.core.annotation.NameInMap("Error")
        private Error error;

        @com.aliyun.core.annotation.NameInMap("InstanceErrorCount")
        private InstanceErrorCount instanceErrorCount;

        @com.aliyun.core.annotation.NameInMap("InstanceErrorPercentage")
        private InstanceErrorPercentage instanceErrorPercentage;

        @com.aliyun.core.annotation.NameInMap("InstanceTransferFluctuate")
        private InstanceTransferFluctuate instanceTransferFluctuate;

        @com.aliyun.core.annotation.NameInMap("Timeout")
        private Timeout timeout;

        @com.aliyun.core.annotation.NameInMap("UnFinished")
        private UnFinished unFinished;

        private Extension(Builder builder) {
            this.cycleUnfinished = builder.cycleUnfinished;
            this.error = builder.error;
            this.instanceErrorCount = builder.instanceErrorCount;
            this.instanceErrorPercentage = builder.instanceErrorPercentage;
            this.instanceTransferFluctuate = builder.instanceTransferFluctuate;
            this.timeout = builder.timeout;
            this.unFinished = builder.unFinished;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Extension create() {
            return builder().build();
        }

        /**
         * @return cycleUnfinished
         */
        public CycleUnfinished getCycleUnfinished() {
            return this.cycleUnfinished;
        }

        /**
         * @return error
         */
        public Error getError() {
            return this.error;
        }

        /**
         * @return instanceErrorCount
         */
        public InstanceErrorCount getInstanceErrorCount() {
            return this.instanceErrorCount;
        }

        /**
         * @return instanceErrorPercentage
         */
        public InstanceErrorPercentage getInstanceErrorPercentage() {
            return this.instanceErrorPercentage;
        }

        /**
         * @return instanceTransferFluctuate
         */
        public InstanceTransferFluctuate getInstanceTransferFluctuate() {
            return this.instanceTransferFluctuate;
        }

        /**
         * @return timeout
         */
        public Timeout getTimeout() {
            return this.timeout;
        }

        /**
         * @return unFinished
         */
        public UnFinished getUnFinished() {
            return this.unFinished;
        }

        public static final class Builder {
            private CycleUnfinished cycleUnfinished; 
            private Error error; 
            private InstanceErrorCount instanceErrorCount; 
            private InstanceErrorPercentage instanceErrorPercentage; 
            private InstanceTransferFluctuate instanceTransferFluctuate; 
            private Timeout timeout; 
            private UnFinished unFinished; 

            private Builder() {
            } 

            private Builder(Extension model) {
                this.cycleUnfinished = model.cycleUnfinished;
                this.error = model.error;
                this.instanceErrorCount = model.instanceErrorCount;
                this.instanceErrorPercentage = model.instanceErrorPercentage;
                this.instanceTransferFluctuate = model.instanceTransferFluctuate;
                this.timeout = model.timeout;
                this.unFinished = model.unFinished;
            } 

            /**
             * <p>The settings for alerts when a cycle has not finished.</p>
             */
            public Builder cycleUnfinished(CycleUnfinished cycleUnfinished) {
                this.cycleUnfinished = cycleUnfinished;
                return this;
            }

            /**
             * <p>The error alert configuration.</p>
             */
            public Builder error(Error error) {
                this.error = error;
                return this;
            }

            /**
             * <p>The alert configuration for the number of error task instances.</p>
             */
            public Builder instanceErrorCount(InstanceErrorCount instanceErrorCount) {
                this.instanceErrorCount = instanceErrorCount;
                return this;
            }

            /**
             * <p>The alert configuration for the proportion of error task instances.</p>
             */
            public Builder instanceErrorPercentage(InstanceErrorPercentage instanceErrorPercentage) {
                this.instanceErrorPercentage = instanceErrorPercentage;
                return this;
            }

            /**
             * <p>The alert configuration for the fluctuation in the number of task-to-instance transfers.</p>
             */
            public Builder instanceTransferFluctuate(InstanceTransferFluctuate instanceTransferFluctuate) {
                this.instanceTransferFluctuate = instanceTransferFluctuate;
                return this;
            }

            /**
             * <p>The timeout alert configuration.</p>
             */
            public Builder timeout(Timeout timeout) {
                this.timeout = timeout;
                return this;
            }

            /**
             * <p>The settings for alerts when an instance has not finished.</p>
             */
            public Builder unFinished(UnFinished unFinished) {
                this.unFinished = unFinished;
                return this;
            }

            public Extension build() {
                return new Extension(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAlertRulesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAlertRulesResponseBody</p>
     */
    public static class Target extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AllowTasks")
        private java.util.List<Long> allowTasks;

        @com.aliyun.core.annotation.NameInMap("Ids")
        private java.util.List<Long> ids;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private Target(Builder builder) {
            this.allowTasks = builder.allowTasks;
            this.ids = builder.ids;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Target create() {
            return builder().build();
        }

        /**
         * @return allowTasks
         */
        public java.util.List<Long> getAllowTasks() {
            return this.allowTasks;
        }

        /**
         * @return ids
         */
        public java.util.List<Long> getIds() {
            return this.ids;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private java.util.List<Long> allowTasks; 
            private java.util.List<Long> ids; 
            private String type; 

            private Builder() {
            } 

            private Builder(Target model) {
                this.allowTasks = model.allowTasks;
                this.ids = model.ids;
                this.type = model.type;
            } 

            /**
             * <p>The whitelist of monitored nodes.</p>
             */
            public Builder allowTasks(java.util.List<Long> allowTasks) {
                this.allowTasks = allowTasks;
                return this;
            }

            /**
             * <p>The IDs of the monitored objects.</p>
             */
            public Builder ids(java.util.List<Long> ids) {
                this.ids = ids;
                return this;
            }

            /**
             * <p>The monitored object type. Valid values:</p>
             * <ul>
             * <li>Task: Node.</li>
             * <li>Baseline: Baseline.</li>
             * <li>Project: Workspace.</li>
             * <li>BizProcess: Business flow.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Task</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Target build() {
                return new Target(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAlertRulesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAlertRulesResponseBody</p>
     */
    public static class TriggerCondition extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Extension")
        private Extension extension;

        @com.aliyun.core.annotation.NameInMap("Target")
        private Target target;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private TriggerCondition(Builder builder) {
            this.extension = builder.extension;
            this.target = builder.target;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TriggerCondition create() {
            return builder().build();
        }

        /**
         * @return extension
         */
        public Extension getExtension() {
            return this.extension;
        }

        /**
         * @return target
         */
        public Target getTarget() {
            return this.target;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Extension extension; 
            private Target target; 
            private String type; 

            private Builder() {
            } 

            private Builder(TriggerCondition model) {
                this.extension = model.extension;
                this.target = model.target;
                this.type = model.type;
            } 

            /**
             * <p>The extension information. Some trigger conditions require configuration.</p>
             */
            public Builder extension(Extension extension) {
                this.extension = extension;
                return this;
            }

            /**
             * <p>The monitored object.</p>
             */
            public Builder target(Target target) {
                this.target = target;
                return this;
            }

            /**
             * <p>The type of the alert trigger. Valid values:</p>
             * <ul>
             * <li>Finished: The instance is completed.</li>
             * <li>UnFinished: The instance is not completed.</li>
             * <li>Error: An error occurs on the instance.</li>
             * <li>CycleUnfinished: The instance cycle is not completed.</li>
             * <li>Timeout: The instance times out.</li>
             * <li>InstanceTransferComplete: The task-to-instance transfer is completed.</li>
             * <li>InstanceTransferFluctuate: The number of instances fluctuates.</li>
             * <li>ExhaustedError: An error still occurs after automatic reruns.</li>
             * <li>InstanceKeyword: The error instance contains a keyword.</li>
             * <li>InstanceErrorCount: The number of error instances.</li>
             * <li>InstanceErrorPercentage: The proportion of error instances. </li>
             * <li>ResourceGroupPercentage: The resource group utilization rate.</li>
             * <li>ResourceGroupWaitCount: The number of instances waiting for resources in the resource group.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Error</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public TriggerCondition build() {
                return new TriggerCondition(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAlertRulesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAlertRulesResponseBody</p>
     */
    public static class AlertRules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("TriggerCondition")
        private TriggerCondition triggerCondition;

        private AlertRules(Builder builder) {
            this.enabled = builder.enabled;
            this.id = builder.id;
            this.name = builder.name;
            this.owner = builder.owner;
            this.triggerCondition = builder.triggerCondition;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AlertRules create() {
            return builder().build();
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return owner
         */
        public String getOwner() {
            return this.owner;
        }

        /**
         * @return triggerCondition
         */
        public TriggerCondition getTriggerCondition() {
            return this.triggerCondition;
        }

        public static final class Builder {
            private Boolean enabled; 
            private Long id; 
            private String name; 
            private String owner; 
            private TriggerCondition triggerCondition; 

            private Builder() {
            } 

            private Builder(AlertRules model) {
                this.enabled = model.enabled;
                this.id = model.id;
                this.name = model.name;
                this.owner = model.owner;
                this.triggerCondition = model.triggerCondition;
            } 

            /**
             * <p>Indicates whether the alert rule is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The ID of the custom rule.</p>
             * 
             * <strong>example:</strong>
             * <p>22125</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The name of the custom rule.</p>
             * 
             * <strong>example:</strong>
             * <p>error_test</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The Alibaba Cloud UID of the owner of the custom rule.</p>
             * 
             * <strong>example:</strong>
             * <p>1933790683****</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * <p>The condition that triggers the alert.</p>
             */
            public Builder triggerCondition(TriggerCondition triggerCondition) {
                this.triggerCondition = triggerCondition;
                return this;
            }

            public AlertRules build() {
                return new AlertRules(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAlertRulesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAlertRulesResponseBody</p>
     */
    public static class PagingInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AlertRules")
        private java.util.List<AlertRules> alertRules;

        @com.aliyun.core.annotation.NameInMap("PageNumber")
        private Integer pageNumber;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Integer totalCount;

        private PagingInfo(Builder builder) {
            this.alertRules = builder.alertRules;
            this.pageNumber = builder.pageNumber;
            this.pageSize = builder.pageSize;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PagingInfo create() {
            return builder().build();
        }

        /**
         * @return alertRules
         */
        public java.util.List<AlertRules> getAlertRules() {
            return this.alertRules;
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
         * @return totalCount
         */
        public Integer getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private java.util.List<AlertRules> alertRules; 
            private Integer pageNumber; 
            private Integer pageSize; 
            private Integer totalCount; 

            private Builder() {
            } 

            private Builder(PagingInfo model) {
                this.alertRules = model.alertRules;
                this.pageNumber = model.pageNumber;
                this.pageSize = model.pageSize;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The list of alert rules that meet the query conditions. You can pass the <code>Id</code> of a list item to <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/GetAlertRule">GetAlertRule</a> to query details such as notification configurations.</p>
             */
            public Builder alertRules(java.util.List<AlertRules> alertRules) {
                this.alertRules = alertRules;
                return this;
            }

            /**
             * <p>The page number.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder pageNumber(Integer pageNumber) {
                this.pageNumber = pageNumber;
                return this;
            }

            /**
             * <p>The number of entries per page.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of alert rules that meet the query conditions.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder totalCount(Integer totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public PagingInfo build() {
                return new PagingInfo(this);
            } 

        } 

    }
}
