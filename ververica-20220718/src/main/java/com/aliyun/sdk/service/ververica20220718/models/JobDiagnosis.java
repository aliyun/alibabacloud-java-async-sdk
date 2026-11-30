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
 * {@link JobDiagnosis} extends {@link TeaModel}
 *
 * <p>JobDiagnosis</p>
 */
public class JobDiagnosis extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("diagnoseId")
    private String diagnoseId;

    @com.aliyun.core.annotation.NameInMap("diagnoseTime")
    private Long diagnoseTime;

    @com.aliyun.core.annotation.NameInMap("healthScore")
    private Integer healthScore;

    @com.aliyun.core.annotation.NameInMap("namespace")
    private String namespace;

    @com.aliyun.core.annotation.NameInMap("riskLevel")
    private String riskLevel;

    @com.aliyun.core.annotation.NameInMap("symptoms")
    private JobDiagnosisSymptoms symptoms;

    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private JobDiagnosis(Builder builder) {
        this.diagnoseId = builder.diagnoseId;
        this.diagnoseTime = builder.diagnoseTime;
        this.healthScore = builder.healthScore;
        this.namespace = builder.namespace;
        this.riskLevel = builder.riskLevel;
        this.symptoms = builder.symptoms;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static JobDiagnosis create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return diagnoseId
     */
    public String getDiagnoseId() {
        return this.diagnoseId;
    }

    /**
     * @return diagnoseTime
     */
    public Long getDiagnoseTime() {
        return this.diagnoseTime;
    }

    /**
     * @return healthScore
     */
    public Integer getHealthScore() {
        return this.healthScore;
    }

    /**
     * @return namespace
     */
    public String getNamespace() {
        return this.namespace;
    }

    /**
     * @return riskLevel
     */
    public String getRiskLevel() {
        return this.riskLevel;
    }

    /**
     * @return symptoms
     */
    public JobDiagnosisSymptoms getSymptoms() {
        return this.symptoms;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder {
        private String diagnoseId; 
        private Long diagnoseTime; 
        private Integer healthScore; 
        private String namespace; 
        private String riskLevel; 
        private JobDiagnosisSymptoms symptoms; 
        private String workspace; 

        private Builder() {
        } 

        private Builder(JobDiagnosis model) {
            this.diagnoseId = model.diagnoseId;
            this.diagnoseTime = model.diagnoseTime;
            this.healthScore = model.healthScore;
            this.namespace = model.namespace;
            this.riskLevel = model.riskLevel;
            this.symptoms = model.symptoms;
            this.workspace = model.workspace;
        } 

        /**
         * <p>The diagnostic ID.</p>
         * 
         * <strong>example:</strong>
         * <p>ba30cd99-37a5-4a20-8cd9-ed4b*****</p>
         */
        public Builder diagnoseId(String diagnoseId) {
            this.diagnoseId = diagnoseId;
            return this;
        }

        /**
         * <p>The diagnostic time.</p>
         * 
         * <strong>example:</strong>
         * <p>1740389560871</p>
         */
        public Builder diagnoseTime(Long diagnoseTime) {
            this.diagnoseTime = diagnoseTime;
            return this;
        }

        /**
         * <p>The health score. Valid values: 0 to 100 when not null.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder healthScore(Integer healthScore) {
            this.healthScore = healthScore;
            return this;
        }

        /**
         * <p>The project namespace.</p>
         * 
         * <strong>example:</strong>
         * <p>default-namespace-*****</p>
         */
        public Builder namespace(String namespace) {
            this.namespace = namespace;
            return this;
        }

        /**
         * <p>The risk level.</p>
         * 
         * <strong>example:</strong>
         * <p>RISK_LEVEL_LOW</p>
         */
        public Builder riskLevel(String riskLevel) {
            this.riskLevel = riskLevel;
            return this;
        }

        /**
         * <p>The diagnostic details.</p>
         */
        public Builder symptoms(JobDiagnosisSymptoms symptoms) {
            this.symptoms = symptoms;
            return this;
        }

        /**
         * <p>The workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>a14bd5d90a****</p>
         */
        public Builder workspace(String workspace) {
            this.workspace = workspace;
            return this;
        }

        public JobDiagnosis build() {
            return new JobDiagnosis(this);
        } 

    } 

}
