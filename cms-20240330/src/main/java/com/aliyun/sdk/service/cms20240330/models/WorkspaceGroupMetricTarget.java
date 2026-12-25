// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link WorkspaceGroupMetricTarget} extends {@link TeaModel}
 *
 * <p>WorkspaceGroupMetricTarget</p>
 */
public class WorkspaceGroupMetricTarget extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("attempts")
    private Integer attempts;

    @com.aliyun.core.annotation.NameInMap("configurationVersion")
    private Long configurationVersion;

    @com.aliyun.core.annotation.NameInMap("errorType")
    private String errorType;

    @com.aliyun.core.annotation.NameInMap("instanceId")
    private String instanceId;

    @com.aliyun.core.annotation.NameInMap("lastSuccessfulSampleAt")
    private String lastSuccessfulSampleAt;

    @com.aliyun.core.annotation.NameInMap("observedAt")
    private String observedAt;

    @com.aliyun.core.annotation.NameInMap("phase")
    private String phase;

    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.NameInMap("retiring")
    private Boolean retiring;

    @com.aliyun.core.annotation.NameInMap("updatedAt")
    private String updatedAt;

    private WorkspaceGroupMetricTarget(Builder builder) {
        this.attempts = builder.attempts;
        this.configurationVersion = builder.configurationVersion;
        this.errorType = builder.errorType;
        this.instanceId = builder.instanceId;
        this.lastSuccessfulSampleAt = builder.lastSuccessfulSampleAt;
        this.observedAt = builder.observedAt;
        this.phase = builder.phase;
        this.regionId = builder.regionId;
        this.retiring = builder.retiring;
        this.updatedAt = builder.updatedAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static WorkspaceGroupMetricTarget create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return attempts
     */
    public Integer getAttempts() {
        return this.attempts;
    }

    /**
     * @return configurationVersion
     */
    public Long getConfigurationVersion() {
        return this.configurationVersion;
    }

    /**
     * @return errorType
     */
    public String getErrorType() {
        return this.errorType;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return lastSuccessfulSampleAt
     */
    public String getLastSuccessfulSampleAt() {
        return this.lastSuccessfulSampleAt;
    }

    /**
     * @return observedAt
     */
    public String getObservedAt() {
        return this.observedAt;
    }

    /**
     * @return phase
     */
    public String getPhase() {
        return this.phase;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return retiring
     */
    public Boolean getRetiring() {
        return this.retiring;
    }

    /**
     * @return updatedAt
     */
    public String getUpdatedAt() {
        return this.updatedAt;
    }

    public static final class Builder {
        private Integer attempts; 
        private Long configurationVersion; 
        private String errorType; 
        private String instanceId; 
        private String lastSuccessfulSampleAt; 
        private String observedAt; 
        private String phase; 
        private String regionId; 
        private Boolean retiring; 
        private String updatedAt; 

        private Builder() {
        } 

        private Builder(WorkspaceGroupMetricTarget model) {
            this.attempts = model.attempts;
            this.configurationVersion = model.configurationVersion;
            this.errorType = model.errorType;
            this.instanceId = model.instanceId;
            this.lastSuccessfulSampleAt = model.lastSuccessfulSampleAt;
            this.observedAt = model.observedAt;
            this.phase = model.phase;
            this.regionId = model.regionId;
            this.retiring = model.retiring;
            this.updatedAt = model.updatedAt;
        } 

        /**
         * <p>当前批次实际发送尝试次数。</p>
         */
        public Builder attempts(Integer attempts) {
            this.attempts = attempts;
            return this;
        }

        /**
         * <p>本目标计划对应的通知版本，可能尚未追上最新版本。</p>
         */
        public Builder configurationVersion(Long configurationVersion) {
            this.configurationVersion = configurationVersion;
            return this;
        }

        /**
         * <p>安全的错误分类，不返回原始异常或凭证。</p>
         */
        public Builder errorType(String errorType) {
            this.errorType = errorType;
            return this;
        }

        /**
         * <p>授权后的 Prometheus 实例 ID。</p>
         */
        public Builder instanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>完整计划所有批次确认后记录的采样时间，不保证查询已可见。</p>
         */
        public Builder lastSuccessfulSampleAt(String lastSuccessfulSampleAt) {
            this.lastSuccessfulSampleAt = lastSuccessfulSampleAt;
            return this;
        }

        /**
         * <p>UTC ISO 8601 时间；不是重试发送时间。</p>
         */
        public Builder observedAt(String observedAt) {
            this.observedAt = observedAt;
            return this;
        }

        /**
         * <p>READY、REPLACING、SENDING、UNKNOWN、BLOCKED、IDLE、RETIRED 或 UNRECOGNIZED；IDLE 不表示最新规则已全部输出。</p>
         */
        public Builder phase(String phase) {
            this.phase = phase;
            return this;
        }

        /**
         * <p>授权后的 Prometheus 目标地域。</p>
         */
        public Builder regionId(String regionId) {
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>是否为已移除目标执行清理。</p>
         */
        public Builder retiring(Boolean retiring) {
            this.retiring = retiring;
            return this;
        }

        /**
         * <p>UTC ISO 8601 时间。</p>
         */
        public Builder updatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public WorkspaceGroupMetricTarget build() {
            return new WorkspaceGroupMetricTarget(this);
        } 

    } 

}
