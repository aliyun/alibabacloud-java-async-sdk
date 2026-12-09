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
 * {@link RLJobSpec} extends {@link TeaModel}
 *
 * <p>RLJobSpec</p>
 */
public class RLJobSpec extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Image")
    private String image;

    @com.aliyun.core.annotation.NameInMap("PodCount")
    private Integer podCount;

    @com.aliyun.core.annotation.NameInMap("QuotaId")
    private String quotaId;

    @com.aliyun.core.annotation.NameInMap("ResourceConfig")
    @com.aliyun.core.annotation.Validation(required = true)
    private ResourceConfig resourceConfig;

    @com.aliyun.core.annotation.NameInMap("Type")
    @com.aliyun.core.annotation.Validation(required = true)
    private String type;

    private RLJobSpec(Builder builder) {
        this.image = builder.image;
        this.podCount = builder.podCount;
        this.quotaId = builder.quotaId;
        this.resourceConfig = builder.resourceConfig;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RLJobSpec create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return image
     */
    public String getImage() {
        return this.image;
    }

    /**
     * @return podCount
     */
    public Integer getPodCount() {
        return this.podCount;
    }

    /**
     * @return quotaId
     */
    public String getQuotaId() {
        return this.quotaId;
    }

    /**
     * @return resourceConfig
     */
    public ResourceConfig getResourceConfig() {
        return this.resourceConfig;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder {
        private String image; 
        private Integer podCount; 
        private String quotaId; 
        private ResourceConfig resourceConfig; 
        private String type; 

        private Builder() {
        } 

        private Builder(RLJobSpec model) {
            this.image = model.image;
            this.podCount = model.podCount;
            this.quotaId = model.quotaId;
            this.resourceConfig = model.resourceConfig;
            this.type = model.type;
        } 

        /**
         * <p>The image used by the resource pool. Accepts a tag or a SHA-256 digest. If no recipe is specified and the required resource pool is provided, the image can be omitted and the default image configured by the platform for the resource pool is used. If there is no unique default image, it must be explicitly specified.</p>
         * 
         * <strong>example:</strong>
         * <p>registry.example.com/rls/verl@sha256:0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
         */
        public Builder image(String image) {
            this.image = image;
            return this;
        }

        /**
         * <p>The number of worker nodes for the resource entry. Default value: 1. The value must be a positive integer. Auxiliary nodes managed by the platform are not included.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder podCount(Integer podCount) {
            this.podCount = podCount;
            return this;
        }

        /**
         * <p>The resource pool quota ID. If omitted, the job-level ResourceId is used. Different resource pools can specify different quotas. When multiple quotas are used, each pool must explicitly specify a quota, and the quota of the train pool is the primary quota for the job. Each quota must be authorized in the job workspace and belong to the same VPC.</p>
         * 
         * <strong>example:</strong>
         * <p>quotag2uo09dyp40</p>
         */
        public Builder quotaId(String quotaId) {
            this.quotaId = quotaId;
            return this;
        }

        /**
         * <p>The resource specifications for each pod. All values are strings. CPU and Memory must be positive values. If GPU is omitted, it indicates a CPU resource pool. If provided, it must be a positive integer. GPUType can be omitted and can be determined from the parsed job or quota information. If the quota has multiple GPU types and the target type is not yet determined, it must be explicitly specified. SharedMemory is optional. The final resource combination must also meet the topology constraints of the selected framework, entry point, and TrainerMode.</p>
         * <p>This parameter is required.</p>
         */
        public Builder resourceConfig(ResourceConfig resourceConfig) {
            this.resourceConfig = resourceConfig;
            return this;
        }

        /**
         * <p>The resource role. This parameter is required. Use the lowercase train or rollout. The value must be unique within JobSpecs. The rollout/train in the documentation indicates a choice between the two and is not a literal value that can be directly submitted.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>train</p>
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        public RLJobSpec build() {
            return new RLJobSpec(this);
        } 

    } 

}
