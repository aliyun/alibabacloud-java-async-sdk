// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ververica20220718.models;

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
 * {@link AutopilotPolicy} extends {@link TeaModel}
 *
 * <p>AutopilotPolicy</p>
 */
public class AutopilotPolicy extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("advancedRules")
    private AdvancedRules advancedRules;

    @com.aliyun.core.annotation.NameInMap("limits")
    private Limits limits;

    @com.aliyun.core.annotation.NameInMap("scaleDownRules")
    private ScaleDownRules scaleDownRules;

    @com.aliyun.core.annotation.NameInMap("scaleUpRules")
    private ScaleUpRules scaleUpRules;

    @com.aliyun.core.annotation.NameInMap("silentPeriodConfig")
    private SilentPeriodConfig silentPeriodConfig;

    private AutopilotPolicy(Builder builder) {
        this.advancedRules = builder.advancedRules;
        this.limits = builder.limits;
        this.scaleDownRules = builder.scaleDownRules;
        this.scaleUpRules = builder.scaleUpRules;
        this.silentPeriodConfig = builder.silentPeriodConfig;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AutopilotPolicy create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return advancedRules
     */
    public AdvancedRules getAdvancedRules() {
        return this.advancedRules;
    }

    /**
     * @return limits
     */
    public Limits getLimits() {
        return this.limits;
    }

    /**
     * @return scaleDownRules
     */
    public ScaleDownRules getScaleDownRules() {
        return this.scaleDownRules;
    }

    /**
     * @return scaleUpRules
     */
    public ScaleUpRules getScaleUpRules() {
        return this.scaleUpRules;
    }

    /**
     * @return silentPeriodConfig
     */
    public SilentPeriodConfig getSilentPeriodConfig() {
        return this.silentPeriodConfig;
    }

    public static final class Builder {
        private AdvancedRules advancedRules; 
        private Limits limits; 
        private ScaleDownRules scaleDownRules; 
        private ScaleUpRules scaleUpRules; 
        private SilentPeriodConfig silentPeriodConfig; 

        private Builder() {
        } 

        private Builder(AutopilotPolicy model) {
            this.advancedRules = model.advancedRules;
            this.limits = model.limits;
            this.scaleDownRules = model.scaleDownRules;
            this.scaleUpRules = model.scaleUpRules;
            this.silentPeriodConfig = model.silentPeriodConfig;
        } 

        /**
         * <p>The advanced rule configuration. This includes advanced parameters such as chain-break optimization, minimum parallelism, and TM CPU scaling. Disabled by default and must be explicitly enabled.</p>
         */
        public Builder advancedRules(AdvancedRules advancedRules) {
            this.advancedRules = advancedRules;
            return this;
        }

        /**
         * <p>The upper and lower limits for tuning resources.</p>
         */
        public Builder limits(Limits limits) {
            this.limits = limits;
            return this;
        }

        /**
         * <p>The scale-down rule configuration.</p>
         */
        public Builder scaleDownRules(ScaleDownRules scaleDownRules) {
            this.scaleDownRules = scaleDownRules;
            return this;
        }

        /**
         * <p>The scale-up rule configuration.</p>
         */
        public Builder scaleUpRules(ScaleUpRules scaleUpRules) {
            this.scaleUpRules = scaleUpRules;
            return this;
        }

        /**
         * <p>The silent period configuration. Automatic tuning operations are not performed during silent periods.</p>
         */
        public Builder silentPeriodConfig(SilentPeriodConfig silentPeriodConfig) {
            this.silentPeriodConfig = silentPeriodConfig;
            return this;
        }

        public AutopilotPolicy build() {
            return new AutopilotPolicy(this);
        } 

    } 

    /**
     * 
     * {@link AutopilotPolicy} extends {@link TeaModel}
     *
     * <p>AutopilotPolicy</p>
     */
    public static class AdvancedRules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("parameters")
        private java.util.Map<String, String> parameters;

        private AdvancedRules(Builder builder) {
            this.enabled = builder.enabled;
            this.parameters = builder.parameters;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AdvancedRules create() {
            return builder().build();
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return parameters
         */
        public java.util.Map<String, String> getParameters() {
            return this.parameters;
        }

        public static final class Builder {
            private Boolean enabled; 
            private java.util.Map<String, String> parameters; 

            private Builder() {
            } 

            private Builder(AdvancedRules model) {
                this.enabled = model.enabled;
                this.parameters = model.parameters;
            } 

            /**
             * <p>Specifies whether to enable advanced rules.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The advanced rule parameters. An empty map indicates that internal default parameters are used. You can override specific internal parameters by using key-value pairs. The entire map is replaced.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;memory-utilization-based.memory-usage.target-utilization&quot;:&quot;0.6&quot;}</p>
             */
            public Builder parameters(java.util.Map<String, String> parameters) {
                this.parameters = parameters;
                return this;
            }

            public AdvancedRules build() {
                return new AdvancedRules(this);
            } 

        } 

    }
    /**
     * 
     * {@link AutopilotPolicy} extends {@link TeaModel}
     *
     * <p>AutopilotPolicy</p>
     */
    public static class Limits extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("coolDownMinutes")
        private Long coolDownMinutes;

        @com.aliyun.core.annotation.NameInMap("jobMaxCpu")
        private Double jobMaxCpu;

        @com.aliyun.core.annotation.NameInMap("jobMaxMemory")
        private String jobMaxMemory;

        @com.aliyun.core.annotation.NameInMap("jobMaxParallelism")
        private Integer jobMaxParallelism;

        @com.aliyun.core.annotation.NameInMap("jobMinParallelism")
        private Integer jobMinParallelism;

        private Limits(Builder builder) {
            this.coolDownMinutes = builder.coolDownMinutes;
            this.jobMaxCpu = builder.jobMaxCpu;
            this.jobMaxMemory = builder.jobMaxMemory;
            this.jobMaxParallelism = builder.jobMaxParallelism;
            this.jobMinParallelism = builder.jobMinParallelism;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Limits create() {
            return builder().build();
        }

        /**
         * @return coolDownMinutes
         */
        public Long getCoolDownMinutes() {
            return this.coolDownMinutes;
        }

        /**
         * @return jobMaxCpu
         */
        public Double getJobMaxCpu() {
            return this.jobMaxCpu;
        }

        /**
         * @return jobMaxMemory
         */
        public String getJobMaxMemory() {
            return this.jobMaxMemory;
        }

        /**
         * @return jobMaxParallelism
         */
        public Integer getJobMaxParallelism() {
            return this.jobMaxParallelism;
        }

        /**
         * @return jobMinParallelism
         */
        public Integer getJobMinParallelism() {
            return this.jobMinParallelism;
        }

        public static final class Builder {
            private Long coolDownMinutes; 
            private Double jobMaxCpu; 
            private String jobMaxMemory; 
            private Integer jobMaxParallelism; 
            private Integer jobMinParallelism; 

            private Builder() {
            } 

            private Builder(Limits model) {
                this.coolDownMinutes = model.coolDownMinutes;
                this.jobMaxCpu = model.jobMaxCpu;
                this.jobMaxMemory = model.jobMaxMemory;
                this.jobMaxParallelism = model.jobMaxParallelism;
                this.jobMinParallelism = model.jobMinParallelism;
            } 

            /**
             * <p>The minimum cool-down time between two tuning operations, in minutes.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder coolDownMinutes(Long coolDownMinutes) {
                this.coolDownMinutes = coolDownMinutes;
                return this;
            }

            /**
             * <p>The maximum CPU.</p>
             * 
             * <strong>example:</strong>
             * <p>16</p>
             */
            public Builder jobMaxCpu(Double jobMaxCpu) {
                this.jobMaxCpu = jobMaxCpu;
                return this;
            }

            /**
             * <p>The maximum memory. Format examples: 4Gi, 256GiB.</p>
             * 
             * <strong>example:</strong>
             * <p>64GiB</p>
             */
            public Builder jobMaxMemory(String jobMaxMemory) {
                this.jobMaxMemory = jobMaxMemory;
                return this;
            }

            /**
             * <p>The maximum parallelism.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder jobMaxParallelism(Integer jobMaxParallelism) {
                this.jobMaxParallelism = jobMaxParallelism;
                return this;
            }

            /**
             * <p>The minimum parallelism.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder jobMinParallelism(Integer jobMinParallelism) {
                this.jobMinParallelism = jobMinParallelism;
                return this;
            }

            public Limits build() {
                return new Limits(this);
            } 

        } 

    }
    /**
     * 
     * {@link AutopilotPolicy} extends {@link TeaModel}
     *
     * <p>AutopilotPolicy</p>
     */
    public static class MemoryScaleDownRule extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("memUsageScaleDownSampleInterval")
        private String memUsageScaleDownSampleInterval;

        @com.aliyun.core.annotation.NameInMap("memUsageScaleDownThreshold")
        private Double memUsageScaleDownThreshold;

        private MemoryScaleDownRule(Builder builder) {
            this.enabled = builder.enabled;
            this.memUsageScaleDownSampleInterval = builder.memUsageScaleDownSampleInterval;
            this.memUsageScaleDownThreshold = builder.memUsageScaleDownThreshold;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MemoryScaleDownRule create() {
            return builder().build();
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return memUsageScaleDownSampleInterval
         */
        public String getMemUsageScaleDownSampleInterval() {
            return this.memUsageScaleDownSampleInterval;
        }

        /**
         * @return memUsageScaleDownThreshold
         */
        public Double getMemUsageScaleDownThreshold() {
            return this.memUsageScaleDownThreshold;
        }

        public static final class Builder {
            private Boolean enabled; 
            private String memUsageScaleDownSampleInterval; 
            private Double memUsageScaleDownThreshold; 

            private Builder() {
            } 

            private Builder(MemoryScaleDownRule model) {
                this.enabled = model.enabled;
                this.memUsageScaleDownSampleInterval = model.memUsageScaleDownSampleInterval;
                this.memUsageScaleDownThreshold = model.memUsageScaleDownThreshold;
            } 

            /**
             * <p>Specifies whether to enable memory scale-down.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The memory scale-down sampling interval. Format examples: 4h, 5m.</p>
             * 
             * <strong>example:</strong>
             * <p>25h</p>
             */
            public Builder memUsageScaleDownSampleInterval(String memUsageScaleDownSampleInterval) {
                this.memUsageScaleDownSampleInterval = memUsageScaleDownSampleInterval;
                return this;
            }

            /**
             * <p>The memory scale-down threshold. Valid values: 0.0 to 1.0. Scale-down is triggered when memory usage falls below this value. This value must be less than the scale-up threshold.</p>
             * 
             * <strong>example:</strong>
             * <p>0.3</p>
             */
            public Builder memUsageScaleDownThreshold(Double memUsageScaleDownThreshold) {
                this.memUsageScaleDownThreshold = memUsageScaleDownThreshold;
                return this;
            }

            public MemoryScaleDownRule build() {
                return new MemoryScaleDownRule(this);
            } 

        } 

    }
    /**
     * 
     * {@link AutopilotPolicy} extends {@link TeaModel}
     *
     * <p>AutopilotPolicy</p>
     */
    public static class SlotBusyScaleDownRule extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("slotBusyScaleDownSampleInterval")
        private String slotBusyScaleDownSampleInterval;

        @com.aliyun.core.annotation.NameInMap("slotBusyScaleDownThreshold")
        private Double slotBusyScaleDownThreshold;

        private SlotBusyScaleDownRule(Builder builder) {
            this.enabled = builder.enabled;
            this.slotBusyScaleDownSampleInterval = builder.slotBusyScaleDownSampleInterval;
            this.slotBusyScaleDownThreshold = builder.slotBusyScaleDownThreshold;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SlotBusyScaleDownRule create() {
            return builder().build();
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return slotBusyScaleDownSampleInterval
         */
        public String getSlotBusyScaleDownSampleInterval() {
            return this.slotBusyScaleDownSampleInterval;
        }

        /**
         * @return slotBusyScaleDownThreshold
         */
        public Double getSlotBusyScaleDownThreshold() {
            return this.slotBusyScaleDownThreshold;
        }

        public static final class Builder {
            private Boolean enabled; 
            private String slotBusyScaleDownSampleInterval; 
            private Double slotBusyScaleDownThreshold; 

            private Builder() {
            } 

            private Builder(SlotBusyScaleDownRule model) {
                this.enabled = model.enabled;
                this.slotBusyScaleDownSampleInterval = model.slotBusyScaleDownSampleInterval;
                this.slotBusyScaleDownThreshold = model.slotBusyScaleDownThreshold;
            } 

            /**
             * <p>Specifies whether to enable slot idle scale-down.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The slot idle sampling interval. Format examples: 4h, 5m.</p>
             * 
             * <strong>example:</strong>
             * <p>24h</p>
             */
            public Builder slotBusyScaleDownSampleInterval(String slotBusyScaleDownSampleInterval) {
                this.slotBusyScaleDownSampleInterval = slotBusyScaleDownSampleInterval;
                return this;
            }

            /**
             * <p>The slot idle scale-down threshold. Valid values: 0.0 to 1.0. Scale-down is triggered when the slot busy ratio falls below this value. This value must be less than the scale-up threshold.</p>
             * 
             * <strong>example:</strong>
             * <p>0.2</p>
             */
            public Builder slotBusyScaleDownThreshold(Double slotBusyScaleDownThreshold) {
                this.slotBusyScaleDownThreshold = slotBusyScaleDownThreshold;
                return this;
            }

            public SlotBusyScaleDownRule build() {
                return new SlotBusyScaleDownRule(this);
            } 

        } 

    }
    /**
     * 
     * {@link AutopilotPolicy} extends {@link TeaModel}
     *
     * <p>AutopilotPolicy</p>
     */
    public static class ScaleDownRules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("memoryScaleDownRule")
        private MemoryScaleDownRule memoryScaleDownRule;

        @com.aliyun.core.annotation.NameInMap("slotBusyScaleDownRule")
        private SlotBusyScaleDownRule slotBusyScaleDownRule;

        private ScaleDownRules(Builder builder) {
            this.memoryScaleDownRule = builder.memoryScaleDownRule;
            this.slotBusyScaleDownRule = builder.slotBusyScaleDownRule;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ScaleDownRules create() {
            return builder().build();
        }

        /**
         * @return memoryScaleDownRule
         */
        public MemoryScaleDownRule getMemoryScaleDownRule() {
            return this.memoryScaleDownRule;
        }

        /**
         * @return slotBusyScaleDownRule
         */
        public SlotBusyScaleDownRule getSlotBusyScaleDownRule() {
            return this.slotBusyScaleDownRule;
        }

        public static final class Builder {
            private MemoryScaleDownRule memoryScaleDownRule; 
            private SlotBusyScaleDownRule slotBusyScaleDownRule; 

            private Builder() {
            } 

            private Builder(ScaleDownRules model) {
                this.memoryScaleDownRule = model.memoryScaleDownRule;
                this.slotBusyScaleDownRule = model.slotBusyScaleDownRule;
            } 

            /**
             * <p>The memory scale-down rule. Scale-down is triggered when memory usage falls below the threshold.</p>
             */
            public Builder memoryScaleDownRule(MemoryScaleDownRule memoryScaleDownRule) {
                this.memoryScaleDownRule = memoryScaleDownRule;
                return this;
            }

            /**
             * <p>The slot idle scale-down rule. Scale-down is triggered when the slot busy ratio falls below the threshold.</p>
             */
            public Builder slotBusyScaleDownRule(SlotBusyScaleDownRule slotBusyScaleDownRule) {
                this.slotBusyScaleDownRule = slotBusyScaleDownRule;
                return this;
            }

            public ScaleDownRules build() {
                return new ScaleDownRules(this);
            } 

        } 

    }
    /**
     * 
     * {@link AutopilotPolicy} extends {@link TeaModel}
     *
     * <p>AutopilotPolicy</p>
     */
    public static class DelayRule extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("delaySampleInterval")
        private String delaySampleInterval;

        @com.aliyun.core.annotation.NameInMap("delayThreshold")
        private String delayThreshold;

        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        private DelayRule(Builder builder) {
            this.delaySampleInterval = builder.delaySampleInterval;
            this.delayThreshold = builder.delayThreshold;
            this.enabled = builder.enabled;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DelayRule create() {
            return builder().build();
        }

        /**
         * @return delaySampleInterval
         */
        public String getDelaySampleInterval() {
            return this.delaySampleInterval;
        }

        /**
         * @return delayThreshold
         */
        public String getDelayThreshold() {
            return this.delayThreshold;
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        public static final class Builder {
            private String delaySampleInterval; 
            private String delayThreshold; 
            private Boolean enabled; 

            private Builder() {
            } 

            private Builder(DelayRule model) {
                this.delaySampleInterval = model.delaySampleInterval;
                this.delayThreshold = model.delayThreshold;
                this.enabled = model.enabled;
            } 

            /**
             * <p>The delay sampling interval. Format examples: 3min, 5m, 1h.</p>
             * 
             * <strong>example:</strong>
             * <p>3min</p>
             */
            public Builder delaySampleInterval(String delaySampleInterval) {
                this.delaySampleInterval = delaySampleInterval;
                return this;
            }

            /**
             * <p>The latency threshold. Format examples: 1min, 10m. Scale-up is triggered when the delay continuously exceeds this threshold.</p>
             * 
             * <strong>example:</strong>
             * <p>1min</p>
             */
            public Builder delayThreshold(String delayThreshold) {
                this.delayThreshold = delayThreshold;
                return this;
            }

            /**
             * <p>Specifies whether to enable delay detection scale-up.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            public DelayRule build() {
                return new DelayRule(this);
            } 

        } 

    }
    /**
     * 
     * {@link AutopilotPolicy} extends {@link TeaModel}
     *
     * <p>AutopilotPolicy</p>
     */
    public static class GcRule extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("gcSampleInterval")
        private String gcSampleInterval;

        @com.aliyun.core.annotation.NameInMap("gcTimeRatioThreshold")
        private Double gcTimeRatioThreshold;

        private GcRule(Builder builder) {
            this.enabled = builder.enabled;
            this.gcSampleInterval = builder.gcSampleInterval;
            this.gcTimeRatioThreshold = builder.gcTimeRatioThreshold;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static GcRule create() {
            return builder().build();
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return gcSampleInterval
         */
        public String getGcSampleInterval() {
            return this.gcSampleInterval;
        }

        /**
         * @return gcTimeRatioThreshold
         */
        public Double getGcTimeRatioThreshold() {
            return this.gcTimeRatioThreshold;
        }

        public static final class Builder {
            private Boolean enabled; 
            private String gcSampleInterval; 
            private Double gcTimeRatioThreshold; 

            private Builder() {
            } 

            private Builder(GcRule model) {
                this.enabled = model.enabled;
                this.gcSampleInterval = model.gcSampleInterval;
                this.gcTimeRatioThreshold = model.gcTimeRatioThreshold;
            } 

            /**
             * <p>Specifies whether to enable GC tuning.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The GC sampling interval. Format examples: 3min, 5m.</p>
             * 
             * <strong>example:</strong>
             * <p>3min</p>
             */
            public Builder gcSampleInterval(String gcSampleInterval) {
                this.gcSampleInterval = gcSampleInterval;
                return this;
            }

            /**
             * <p>The GC time ratio threshold. Valid values: 0.0 to 1.0. Scale-up is triggered when the GC time ratio exceeds this value.</p>
             * 
             * <strong>example:</strong>
             * <p>0.2</p>
             */
            public Builder gcTimeRatioThreshold(Double gcTimeRatioThreshold) {
                this.gcTimeRatioThreshold = gcTimeRatioThreshold;
                return this;
            }

            public GcRule build() {
                return new GcRule(this);
            } 

        } 

    }
    /**
     * 
     * {@link AutopilotPolicy} extends {@link TeaModel}
     *
     * <p>AutopilotPolicy</p>
     */
    public static class MemoryScaleUpRule extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("memUsageScaleUpThreshold")
        private Double memUsageScaleUpThreshold;

        private MemoryScaleUpRule(Builder builder) {
            this.enabled = builder.enabled;
            this.memUsageScaleUpThreshold = builder.memUsageScaleUpThreshold;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MemoryScaleUpRule create() {
            return builder().build();
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return memUsageScaleUpThreshold
         */
        public Double getMemUsageScaleUpThreshold() {
            return this.memUsageScaleUpThreshold;
        }

        public static final class Builder {
            private Boolean enabled; 
            private Double memUsageScaleUpThreshold; 

            private Builder() {
            } 

            private Builder(MemoryScaleUpRule model) {
                this.enabled = model.enabled;
                this.memUsageScaleUpThreshold = model.memUsageScaleUpThreshold;
            } 

            /**
             * <p>Specifies whether to enable memory scale-up.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The memory scale-up threshold. Valid values: 0.0 to 1.0. Scale-up is triggered when memory usage exceeds this value.</p>
             * 
             * <strong>example:</strong>
             * <p>0.95</p>
             */
            public Builder memUsageScaleUpThreshold(Double memUsageScaleUpThreshold) {
                this.memUsageScaleUpThreshold = memUsageScaleUpThreshold;
                return this;
            }

            public MemoryScaleUpRule build() {
                return new MemoryScaleUpRule(this);
            } 

        } 

    }
    /**
     * 
     * {@link AutopilotPolicy} extends {@link TeaModel}
     *
     * <p>AutopilotPolicy</p>
     */
    public static class OomScaleUpRule extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        private OomScaleUpRule(Builder builder) {
            this.enabled = builder.enabled;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OomScaleUpRule create() {
            return builder().build();
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        public static final class Builder {
            private Boolean enabled; 

            private Builder() {
            } 

            private Builder(OomScaleUpRule model) {
                this.enabled = model.enabled;
            } 

            /**
             * <p>Specifies whether to enable OOM scale-up.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            public OomScaleUpRule build() {
                return new OomScaleUpRule(this);
            } 

        } 

    }
    /**
     * 
     * {@link AutopilotPolicy} extends {@link TeaModel}
     *
     * <p>AutopilotPolicy</p>
     */
    public static class SlotBusyScaleUpRule extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("slotBusyScaleUpSampleInterval")
        private String slotBusyScaleUpSampleInterval;

        @com.aliyun.core.annotation.NameInMap("slotBusyScaleUpThreshold")
        private Double slotBusyScaleUpThreshold;

        private SlotBusyScaleUpRule(Builder builder) {
            this.enabled = builder.enabled;
            this.slotBusyScaleUpSampleInterval = builder.slotBusyScaleUpSampleInterval;
            this.slotBusyScaleUpThreshold = builder.slotBusyScaleUpThreshold;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SlotBusyScaleUpRule create() {
            return builder().build();
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return slotBusyScaleUpSampleInterval
         */
        public String getSlotBusyScaleUpSampleInterval() {
            return this.slotBusyScaleUpSampleInterval;
        }

        /**
         * @return slotBusyScaleUpThreshold
         */
        public Double getSlotBusyScaleUpThreshold() {
            return this.slotBusyScaleUpThreshold;
        }

        public static final class Builder {
            private Boolean enabled; 
            private String slotBusyScaleUpSampleInterval; 
            private Double slotBusyScaleUpThreshold; 

            private Builder() {
            } 

            private Builder(SlotBusyScaleUpRule model) {
                this.enabled = model.enabled;
                this.slotBusyScaleUpSampleInterval = model.slotBusyScaleUpSampleInterval;
                this.slotBusyScaleUpThreshold = model.slotBusyScaleUpThreshold;
            } 

            /**
             * <p>Specifies whether to enable slot busy scale-up.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The slot busy sampling interval. Format examples: 6min, 5m.</p>
             * 
             * <strong>example:</strong>
             * <p>6min</p>
             */
            public Builder slotBusyScaleUpSampleInterval(String slotBusyScaleUpSampleInterval) {
                this.slotBusyScaleUpSampleInterval = slotBusyScaleUpSampleInterval;
                return this;
            }

            /**
             * <p>The slot busy scale-up threshold. Valid values: 0.0 to 1.0. Scale-up is triggered when the slot busy ratio exceeds this value.</p>
             * 
             * <strong>example:</strong>
             * <p>0.8</p>
             */
            public Builder slotBusyScaleUpThreshold(Double slotBusyScaleUpThreshold) {
                this.slotBusyScaleUpThreshold = slotBusyScaleUpThreshold;
                return this;
            }

            public SlotBusyScaleUpRule build() {
                return new SlotBusyScaleUpRule(this);
            } 

        } 

    }
    /**
     * 
     * {@link AutopilotPolicy} extends {@link TeaModel}
     *
     * <p>AutopilotPolicy</p>
     */
    public static class ScaleUpRules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("delayRule")
        private DelayRule delayRule;

        @com.aliyun.core.annotation.NameInMap("gcRule")
        private GcRule gcRule;

        @com.aliyun.core.annotation.NameInMap("memoryScaleUpRule")
        private MemoryScaleUpRule memoryScaleUpRule;

        @com.aliyun.core.annotation.NameInMap("oomScaleUpRule")
        private OomScaleUpRule oomScaleUpRule;

        @com.aliyun.core.annotation.NameInMap("slotBusyScaleUpRule")
        private SlotBusyScaleUpRule slotBusyScaleUpRule;

        private ScaleUpRules(Builder builder) {
            this.delayRule = builder.delayRule;
            this.gcRule = builder.gcRule;
            this.memoryScaleUpRule = builder.memoryScaleUpRule;
            this.oomScaleUpRule = builder.oomScaleUpRule;
            this.slotBusyScaleUpRule = builder.slotBusyScaleUpRule;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ScaleUpRules create() {
            return builder().build();
        }

        /**
         * @return delayRule
         */
        public DelayRule getDelayRule() {
            return this.delayRule;
        }

        /**
         * @return gcRule
         */
        public GcRule getGcRule() {
            return this.gcRule;
        }

        /**
         * @return memoryScaleUpRule
         */
        public MemoryScaleUpRule getMemoryScaleUpRule() {
            return this.memoryScaleUpRule;
        }

        /**
         * @return oomScaleUpRule
         */
        public OomScaleUpRule getOomScaleUpRule() {
            return this.oomScaleUpRule;
        }

        /**
         * @return slotBusyScaleUpRule
         */
        public SlotBusyScaleUpRule getSlotBusyScaleUpRule() {
            return this.slotBusyScaleUpRule;
        }

        public static final class Builder {
            private DelayRule delayRule; 
            private GcRule gcRule; 
            private MemoryScaleUpRule memoryScaleUpRule; 
            private OomScaleUpRule oomScaleUpRule; 
            private SlotBusyScaleUpRule slotBusyScaleUpRule; 

            private Builder() {
            } 

            private Builder(ScaleUpRules model) {
                this.delayRule = model.delayRule;
                this.gcRule = model.gcRule;
                this.memoryScaleUpRule = model.memoryScaleUpRule;
                this.oomScaleUpRule = model.oomScaleUpRule;
                this.slotBusyScaleUpRule = model.slotBusyScaleUpRule;
            } 

            /**
             * <p>The delay detection scale-up rule. Scale-up is triggered when the job delay exceeds the threshold.</p>
             */
            public Builder delayRule(DelayRule delayRule) {
                this.delayRule = delayRule;
                return this;
            }

            /**
             * <p>The GC tuning rule. Scale-up is triggered when the GC time ratio exceeds the threshold.</p>
             */
            public Builder gcRule(GcRule gcRule) {
                this.gcRule = gcRule;
                return this;
            }

            /**
             * <p>The memory scale-up rule. Scale-up is triggered when memory usage exceeds the threshold.</p>
             */
            public Builder memoryScaleUpRule(MemoryScaleUpRule memoryScaleUpRule) {
                this.memoryScaleUpRule = memoryScaleUpRule;
                return this;
            }

            /**
             * <p>The OOM scale-up rule. Scale-up is triggered when an OOM risk is detected.</p>
             */
            public Builder oomScaleUpRule(OomScaleUpRule oomScaleUpRule) {
                this.oomScaleUpRule = oomScaleUpRule;
                return this;
            }

            /**
             * <p>The slot busy scale-up rule. Scale-up is triggered when the slot busy ratio exceeds the threshold.</p>
             */
            public Builder slotBusyScaleUpRule(SlotBusyScaleUpRule slotBusyScaleUpRule) {
                this.slotBusyScaleUpRule = slotBusyScaleUpRule;
                return this;
            }

            public ScaleUpRules build() {
                return new ScaleUpRules(this);
            } 

        } 

    }
    /**
     * 
     * {@link AutopilotPolicy} extends {@link TeaModel}
     *
     * <p>AutopilotPolicy</p>
     */
    public static class SilentPeriods extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("beginTime")
        private Long beginTime;

        @com.aliyun.core.annotation.NameInMap("endTime")
        private Long endTime;

        @com.aliyun.core.annotation.NameInMap("level")
        private String level;

        private SilentPeriods(Builder builder) {
            this.beginTime = builder.beginTime;
            this.endTime = builder.endTime;
            this.level = builder.level;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SilentPeriods create() {
            return builder().build();
        }

        /**
         * @return beginTime
         */
        public Long getBeginTime() {
            return this.beginTime;
        }

        /**
         * @return endTime
         */
        public Long getEndTime() {
            return this.endTime;
        }

        /**
         * @return level
         */
        public String getLevel() {
            return this.level;
        }

        public static final class Builder {
            private Long beginTime; 
            private Long endTime; 
            private String level; 

            private Builder() {
            } 

            private Builder(SilentPeriods model) {
                this.beginTime = model.beginTime;
                this.endTime = model.endTime;
                this.level = model.level;
            } 

            /**
             * <p>The start time. For the DAY level: 0-1439, representing the minute offset of the day (for example, 540 represents 9:00). For the WEEK level: 1-7, representing the day of the week (ISO 8601, 1=Monday, 7=Sunday).</p>
             * 
             * <strong>example:</strong>
             * <p>540</p>
             */
            public Builder beginTime(Long beginTime) {
                this.beginTime = beginTime;
                return this;
            }

            /**
             * <p>The end time. The format is the same as beginTime. For the WEEK level, if endTime is less than beginTime, it indicates a cross-week period (for example, beginTime=6, endTime=2 means silent from Saturday to the following Tuesday).</p>
             * 
             * <strong>example:</strong>
             * <p>1080</p>
             */
            public Builder endTime(Long endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The silent level. DAY indicates daily repetition. WEEK indicates weekly repetition.</p>
             * 
             * <strong>example:</strong>
             * <p>DAY</p>
             */
            public Builder level(String level) {
                this.level = level;
                return this;
            }

            public SilentPeriods build() {
                return new SilentPeriods(this);
            } 

        } 

    }
    /**
     * 
     * {@link AutopilotPolicy} extends {@link TeaModel}
     *
     * <p>AutopilotPolicy</p>
     */
    public static class SilentPeriodConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("silentPeriods")
        private java.util.List<SilentPeriods> silentPeriods;

        private SilentPeriodConfig(Builder builder) {
            this.enabled = builder.enabled;
            this.silentPeriods = builder.silentPeriods;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SilentPeriodConfig create() {
            return builder().build();
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return silentPeriods
         */
        public java.util.List<SilentPeriods> getSilentPeriods() {
            return this.silentPeriods;
        }

        public static final class Builder {
            private Boolean enabled; 
            private java.util.List<SilentPeriods> silentPeriods; 

            private Builder() {
            } 

            private Builder(SilentPeriodConfig model) {
                this.enabled = model.enabled;
                this.silentPeriods = model.silentPeriods;
            } 

            /**
             * <p>Specifies whether to enable silent periods.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The list of silent periods. This is a full replacement, not an append operation.</p>
             */
            public Builder silentPeriods(java.util.List<SilentPeriods> silentPeriods) {
                this.silentPeriods = silentPeriods;
                return this;
            }

            public SilentPeriodConfig build() {
                return new SilentPeriodConfig(this);
            } 

        } 

    }
}
