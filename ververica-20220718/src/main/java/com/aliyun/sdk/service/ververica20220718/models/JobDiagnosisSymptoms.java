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
 * {@link JobDiagnosisSymptoms} extends {@link TeaModel}
 *
 * <p>JobDiagnosisSymptoms</p>
 */
public class JobDiagnosisSymptoms extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("autopilot")
    private JobDiagnosisSymptom autopilot;

    @com.aliyun.core.annotation.NameInMap("others")
    private java.util.List<JobDiagnosisSymptom> others;

    @com.aliyun.core.annotation.NameInMap("runtime")
    private java.util.List<JobDiagnosisSymptom> runtime;

    @com.aliyun.core.annotation.NameInMap("startup")
    private java.util.List<JobDiagnosisSymptom> startup;

    @com.aliyun.core.annotation.NameInMap("state")
    private java.util.List<JobDiagnosisSymptom> state;

    @com.aliyun.core.annotation.NameInMap("troubleshooting")
    private java.util.List<JobDiagnosisSymptom> troubleshooting;

    private JobDiagnosisSymptoms(Builder builder) {
        this.autopilot = builder.autopilot;
        this.others = builder.others;
        this.runtime = builder.runtime;
        this.startup = builder.startup;
        this.state = builder.state;
        this.troubleshooting = builder.troubleshooting;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static JobDiagnosisSymptoms create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return autopilot
     */
    public JobDiagnosisSymptom getAutopilot() {
        return this.autopilot;
    }

    /**
     * @return others
     */
    public java.util.List<JobDiagnosisSymptom> getOthers() {
        return this.others;
    }

    /**
     * @return runtime
     */
    public java.util.List<JobDiagnosisSymptom> getRuntime() {
        return this.runtime;
    }

    /**
     * @return startup
     */
    public java.util.List<JobDiagnosisSymptom> getStartup() {
        return this.startup;
    }

    /**
     * @return state
     */
    public java.util.List<JobDiagnosisSymptom> getState() {
        return this.state;
    }

    /**
     * @return troubleshooting
     */
    public java.util.List<JobDiagnosisSymptom> getTroubleshooting() {
        return this.troubleshooting;
    }

    public static final class Builder {
        private JobDiagnosisSymptom autopilot; 
        private java.util.List<JobDiagnosisSymptom> others; 
        private java.util.List<JobDiagnosisSymptom> runtime; 
        private java.util.List<JobDiagnosisSymptom> startup; 
        private java.util.List<JobDiagnosisSymptom> state; 
        private java.util.List<JobDiagnosisSymptom> troubleshooting; 

        private Builder() {
        } 

        private Builder(JobDiagnosisSymptoms model) {
            this.autopilot = model.autopilot;
            this.others = model.others;
            this.runtime = model.runtime;
            this.startup = model.startup;
            this.state = model.state;
            this.troubleshooting = model.troubleshooting;
        } 

        /**
         * <p>Job resource diagnosis.</p>
         */
        public Builder autopilot(JobDiagnosisSymptom autopilot) {
            this.autopilot = autopilot;
            return this;
        }

        /**
         * <p>Other namespace diagnosis.</p>
         */
        public Builder others(java.util.List<JobDiagnosisSymptom> others) {
            this.others = others;
            return this;
        }

        /**
         * <p>Run diagnosis.</p>
         */
        public Builder runtime(java.util.List<JobDiagnosisSymptom> runtime) {
            this.runtime = runtime;
            return this;
        }

        /**
         * <p>Startup procedure diagnosis.</p>
         */
        public Builder startup(java.util.List<JobDiagnosisSymptom> startup) {
            this.startup = startup;
            return this;
        }

        /**
         * <p>Job status diagnosis.</p>
         */
        public Builder state(java.util.List<JobDiagnosisSymptom> state) {
            this.state = state;
            return this;
        }

        /**
         * <p>Underlying abnormal diagnosis.</p>
         */
        public Builder troubleshooting(java.util.List<JobDiagnosisSymptom> troubleshooting) {
            this.troubleshooting = troubleshooting;
            return this;
        }

        public JobDiagnosisSymptoms build() {
            return new JobDiagnosisSymptoms(this);
        } 

    } 

}
