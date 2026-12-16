// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.pai_dlc20201203.models;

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
 * {@link PaiDashboardPodResources} extends {@link TeaModel}
 *
 * <p>PaiDashboardPodResources</p>
 */
public class PaiDashboardPodResources extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Cpu")
    private Integer cpu;

    @com.aliyun.core.annotation.NameInMap("Gpu")
    private Integer gpu;

    @com.aliyun.core.annotation.NameInMap("MemoryGiB")
    private Integer memoryGiB;

    private PaiDashboardPodResources(Builder builder) {
        this.cpu = builder.cpu;
        this.gpu = builder.gpu;
        this.memoryGiB = builder.memoryGiB;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static PaiDashboardPodResources create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return cpu
     */
    public Integer getCpu() {
        return this.cpu;
    }

    /**
     * @return gpu
     */
    public Integer getGpu() {
        return this.gpu;
    }

    /**
     * @return memoryGiB
     */
    public Integer getMemoryGiB() {
        return this.memoryGiB;
    }

    public static final class Builder {
        private Integer cpu; 
        private Integer gpu; 
        private Integer memoryGiB; 

        private Builder() {
        } 

        private Builder(PaiDashboardPodResources model) {
            this.cpu = model.cpu;
            this.gpu = model.gpu;
            this.memoryGiB = model.memoryGiB;
        } 

        /**
         * <p>The number of vCPUs for a Dashboard pod.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder cpu(Integer cpu) {
            this.cpu = cpu;
            return this;
        }

        /**
         * <p>The number of GPUs for a Dashboard pod. A value of 0 indicates that no GPU is requested.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder gpu(Integer gpu) {
            this.gpu = gpu;
            return this;
        }

        /**
         * <p>The memory in GiB for a Dashboard pod.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        public Builder memoryGiB(Integer memoryGiB) {
            this.memoryGiB = memoryGiB;
            return this;
        }

        public PaiDashboardPodResources build() {
            return new PaiDashboardPodResources(this);
        } 

    } 

}
