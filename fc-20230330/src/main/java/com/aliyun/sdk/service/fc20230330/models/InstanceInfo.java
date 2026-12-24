// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.fc20230330.models;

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
 * {@link InstanceInfo} extends {@link TeaModel}
 *
 * <p>InstanceInfo</p>
 */
public class InstanceInfo extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("createdTimeMs")
    private Long createdTimeMs;

    @com.aliyun.core.annotation.NameInMap("destroyedTimeMs")
    private Long destroyedTimeMs;

    @com.aliyun.core.annotation.NameInMap("instanceId")
    private String instanceId;

    @com.aliyun.core.annotation.NameInMap("qualifier")
    private String qualifier;

    @com.aliyun.core.annotation.NameInMap("resourceType")
    private String resourceType;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("versionId")
    private String versionId;

    private InstanceInfo(Builder builder) {
        this.createdTimeMs = builder.createdTimeMs;
        this.destroyedTimeMs = builder.destroyedTimeMs;
        this.instanceId = builder.instanceId;
        this.qualifier = builder.qualifier;
        this.resourceType = builder.resourceType;
        this.status = builder.status;
        this.versionId = builder.versionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static InstanceInfo create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return createdTimeMs
     */
    public Long getCreatedTimeMs() {
        return this.createdTimeMs;
    }

    /**
     * @return destroyedTimeMs
     */
    public Long getDestroyedTimeMs() {
        return this.destroyedTimeMs;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return qualifier
     */
    public String getQualifier() {
        return this.qualifier;
    }

    /**
     * @return resourceType
     */
    public String getResourceType() {
        return this.resourceType;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return versionId
     */
    public String getVersionId() {
        return this.versionId;
    }

    public static final class Builder {
        private Long createdTimeMs; 
        private Long destroyedTimeMs; 
        private String instanceId; 
        private String qualifier; 
        private String resourceType; 
        private String status; 
        private String versionId; 

        private Builder() {
        } 

        private Builder(InstanceInfo model) {
            this.createdTimeMs = model.createdTimeMs;
            this.destroyedTimeMs = model.destroyedTimeMs;
            this.instanceId = model.instanceId;
            this.qualifier = model.qualifier;
            this.resourceType = model.resourceType;
            this.status = model.status;
            this.versionId = model.versionId;
        } 

        /**
         * <p>The time when the instance was created, represented as a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder createdTimeMs(Long createdTimeMs) {
            this.createdTimeMs = createdTimeMs;
            return this;
        }

        /**
         * <p>The time when the instance was destroyed, represented as a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder destroyedTimeMs(Long destroyedTimeMs) {
            this.destroyedTimeMs = destroyedTimeMs;
            return this;
        }

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1ef6b6ff-7f7b-485e-ab49-501ac681****</p>
         */
        public Builder instanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The version or alias of the function to which the instance belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder qualifier(String qualifier) {
            this.qualifier = qualifier;
            return this;
        }

        /**
         * <p>The resource type of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>Normal</p>
         */
        public Builder resourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }

        /**
         * <p>The instance status.</p>
         * 
         * <strong>example:</strong>
         * <p>Destroyed</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The version of the function to which the instance belongs. If the function instance belongs to the LATEST alias, 0 is returned as the version ID.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder versionId(String versionId) {
            this.versionId = versionId;
            return this;
        }

        public InstanceInfo build() {
            return new InstanceInfo(this);
        } 

    } 

}
