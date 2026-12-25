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
 * {@link AlertTargetConflictCurrentResult} extends {@link TeaModel}
 *
 * <p>AlertTargetConflictCurrentResult</p>
 */
public class AlertTargetConflictCurrentResult extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("conflictCount")
    private Long conflictCount;

    @com.aliyun.core.annotation.NameInMap("countsByType")
    private AlertTargetConflictCountsByType countsByType;

    @com.aliyun.core.annotation.NameInMap("dataBasis")
    private String dataBasis;

    @com.aliyun.core.annotation.NameInMap("publishedAt")
    private String publishedAt;

    @com.aliyun.core.annotation.NameInMap("qualityIssueCount")
    private Long qualityIssueCount;

    @com.aliyun.core.annotation.NameInMap("readCompletedAt")
    private String readCompletedAt;

    @com.aliyun.core.annotation.NameInMap("readStartedAt")
    private String readStartedAt;

    @com.aliyun.core.annotation.NameInMap("resultVersion")
    private String resultVersion;

    @com.aliyun.core.annotation.NameInMap("ruleVersion")
    private String ruleVersion;

    @com.aliyun.core.annotation.NameInMap("scope")
    private AlertTargetConflictScope scope;

    private AlertTargetConflictCurrentResult(Builder builder) {
        this.conflictCount = builder.conflictCount;
        this.countsByType = builder.countsByType;
        this.dataBasis = builder.dataBasis;
        this.publishedAt = builder.publishedAt;
        this.qualityIssueCount = builder.qualityIssueCount;
        this.readCompletedAt = builder.readCompletedAt;
        this.readStartedAt = builder.readStartedAt;
        this.resultVersion = builder.resultVersion;
        this.ruleVersion = builder.ruleVersion;
        this.scope = builder.scope;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AlertTargetConflictCurrentResult create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return conflictCount
     */
    public Long getConflictCount() {
        return this.conflictCount;
    }

    /**
     * @return countsByType
     */
    public AlertTargetConflictCountsByType getCountsByType() {
        return this.countsByType;
    }

    /**
     * @return dataBasis
     */
    public String getDataBasis() {
        return this.dataBasis;
    }

    /**
     * @return publishedAt
     */
    public String getPublishedAt() {
        return this.publishedAt;
    }

    /**
     * @return qualityIssueCount
     */
    public Long getQualityIssueCount() {
        return this.qualityIssueCount;
    }

    /**
     * @return readCompletedAt
     */
    public String getReadCompletedAt() {
        return this.readCompletedAt;
    }

    /**
     * @return readStartedAt
     */
    public String getReadStartedAt() {
        return this.readStartedAt;
    }

    /**
     * @return resultVersion
     */
    public String getResultVersion() {
        return this.resultVersion;
    }

    /**
     * @return ruleVersion
     */
    public String getRuleVersion() {
        return this.ruleVersion;
    }

    /**
     * @return scope
     */
    public AlertTargetConflictScope getScope() {
        return this.scope;
    }

    public static final class Builder {
        private Long conflictCount; 
        private AlertTargetConflictCountsByType countsByType; 
        private String dataBasis; 
        private String publishedAt; 
        private Long qualityIssueCount; 
        private String readCompletedAt; 
        private String readStartedAt; 
        private String resultVersion; 
        private String ruleVersion; 
        private AlertTargetConflictScope scope; 

        private Builder() {
        } 

        private Builder(AlertTargetConflictCurrentResult model) {
            this.conflictCount = model.conflictCount;
            this.countsByType = model.countsByType;
            this.dataBasis = model.dataBasis;
            this.publishedAt = model.publishedAt;
            this.qualityIssueCount = model.qualityIssueCount;
            this.readCompletedAt = model.readCompletedAt;
            this.readStartedAt = model.readStartedAt;
            this.resultVersion = model.resultVersion;
            this.ruleVersion = model.ruleVersion;
            this.scope = model.scope;
        } 

        /**
         * <p>当前成功结果按目标身份去重的冲突数；零不等于没有质量提示。</p>
         */
        public Builder conflictCount(Long conflictCount) {
            this.conflictCount = conflictCount;
            return this;
        }

        /**
         * <p>四类对象分别统计的去重冲突数，不叠加比较对和冲突标签。</p>
         */
        public Builder countsByType(AlertTargetConflictCountsByType countsByType) {
            this.countsByType = countsByType;
            return this;
        }

        /**
         * <p>CURRENT_UNIFIED_DB_AT_DETECTION：检测执行时读取的统一库，不是历史 dry-run 或每次查询的当前配置。</p>
         */
        public Builder dataBasis(String dataBasis) {
            this.dataBasis = dataBasis;
            return this;
        }

        /**
         * <p>ISO 8601 格式，包含时区；本结果原子发布的时间。</p>
         */
        public Builder publishedAt(String publishedAt) {
            this.publishedAt = publishedAt;
            return this;
        }

        /**
         * <p>独立于内容冲突的配置质量提示总数，可通过 CONFIG_QUALITY 列表分页读取。</p>
         */
        public Builder qualityIssueCount(Long qualityIssueCount) {
            this.qualityIssueCount = qualityIssueCount;
            return this;
        }

        /**
         * <p>ISO 8601 格式，包含时区；本轮读取区间的结束，不承诺整户单瞬间快照。</p>
         */
        public Builder readCompletedAt(String readCompletedAt) {
            this.readCompletedAt = readCompletedAt;
            return this;
        }

        /**
         * <p>ISO 8601 格式，包含时区；本轮读取区间的开始。</p>
         */
        public Builder readStartedAt(String readStartedAt) {
            this.readStartedAt = readStartedAt;
            return this;
        }

        /**
         * <p>最新成功发布的不透明版本，只能匹配当前结果，不能用于历史浏览。</p>
         */
        public Builder resultVersion(String resultVersion) {
            this.resultVersion = resultVersion;
            return this;
        }

        /**
         * <p>生成本次成功结果的固定比较规则版本。</p>
         */
        public Builder ruleVersion(String ruleVersion) {
            this.ruleVersion = ruleVersion;
            return this;
        }

        /**
         * <p>本期固定范围为 CMS/ARMS 对照 OBS；sourceSystems、objectTypes 是字符串数组，两个范围标记为布尔值，不包含排班。</p>
         */
        public Builder scope(AlertTargetConflictScope scope) {
            this.scope = scope;
            return this;
        }

        public AlertTargetConflictCurrentResult build() {
            return new AlertTargetConflictCurrentResult(this);
        } 

    } 

}
