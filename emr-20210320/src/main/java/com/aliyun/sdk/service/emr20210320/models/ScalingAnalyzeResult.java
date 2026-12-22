// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.emr20210320.models;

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
 * {@link ScalingAnalyzeResult} extends {@link TeaModel}
 *
 * <p>ScalingAnalyzeResult</p>
 */
public class ScalingAnalyzeResult extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ActualUsage")
    private Float actualUsage;

    @com.aliyun.core.annotation.NameInMap("IdealUsage")
    private Float idealUsage;

    @com.aliyun.core.annotation.NameInMap("ReleaseCores")
    private Integer releaseCores;

    @com.aliyun.core.annotation.NameInMap("ReservedCores")
    private Integer reservedCores;

    private ScalingAnalyzeResult(Builder builder) {
        this.actualUsage = builder.actualUsage;
        this.idealUsage = builder.idealUsage;
        this.releaseCores = builder.releaseCores;
        this.reservedCores = builder.reservedCores;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ScalingAnalyzeResult create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return actualUsage
     */
    public Float getActualUsage() {
        return this.actualUsage;
    }

    /**
     * @return idealUsage
     */
    public Float getIdealUsage() {
        return this.idealUsage;
    }

    /**
     * @return releaseCores
     */
    public Integer getReleaseCores() {
        return this.releaseCores;
    }

    /**
     * @return reservedCores
     */
    public Integer getReservedCores() {
        return this.reservedCores;
    }

    public static final class Builder {
        private Float actualUsage; 
        private Float idealUsage; 
        private Integer releaseCores; 
        private Integer reservedCores; 

        private Builder() {
        } 

        private Builder(ScalingAnalyzeResult model) {
            this.actualUsage = model.actualUsage;
            this.idealUsage = model.idealUsage;
            this.releaseCores = model.releaseCores;
            this.reservedCores = model.reservedCores;
        } 

        /**
         * <p>The actual resource utilization.</p>
         * 
         * <strong>example:</strong>
         * <p>0.12</p>
         */
        public Builder actualUsage(Float actualUsage) {
            this.actualUsage = actualUsage;
            return this;
        }

        /**
         * <p>The ideal resource usage.</p>
         * 
         * <strong>example:</strong>
         * <p>0.12</p>
         */
        public Builder idealUsage(Float idealUsage) {
            this.idealUsage = idealUsage;
            return this;
        }

        /**
         * <p>The number of released cores for fixed resources (non-master).</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder releaseCores(Integer releaseCores) {
            this.releaseCores = releaseCores;
            return this;
        }

        /**
         * <p>The number of reserved cores for fixed resources (non-master).</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder reservedCores(Integer reservedCores) {
            this.reservedCores = reservedCores;
            return this;
        }

        public ScalingAnalyzeResult build() {
            return new ScalingAnalyzeResult(this);
        } 

    } 

}
