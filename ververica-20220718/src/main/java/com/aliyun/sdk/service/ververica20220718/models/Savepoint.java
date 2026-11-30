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
 * {@link Savepoint} extends {@link TeaModel}
 *
 * <p>Savepoint</p>
 */
public class Savepoint extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("createdAt")
    private Long createdAt;

    @com.aliyun.core.annotation.NameInMap("deploymentId")
    private String deploymentId;

    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("jobId")
    private String jobId;

    @com.aliyun.core.annotation.NameInMap("modifiedAt")
    private Long modifiedAt;

    @com.aliyun.core.annotation.NameInMap("namespace")
    private String namespace;

    @com.aliyun.core.annotation.NameInMap("nativeFormat")
    private Boolean nativeFormat;

    @com.aliyun.core.annotation.NameInMap("savepointId")
    private String savepointId;

    @com.aliyun.core.annotation.NameInMap("savepointLocation")
    private String savepointLocation;

    @com.aliyun.core.annotation.NameInMap("savepointOrigin")
    private String savepointOrigin;

    @com.aliyun.core.annotation.NameInMap("status")
    private SavepointStatus status;

    @com.aliyun.core.annotation.NameInMap("stopWithDrainEnabled")
    private Boolean stopWithDrainEnabled;

    private Savepoint(Builder builder) {
        this.createdAt = builder.createdAt;
        this.deploymentId = builder.deploymentId;
        this.description = builder.description;
        this.jobId = builder.jobId;
        this.modifiedAt = builder.modifiedAt;
        this.namespace = builder.namespace;
        this.nativeFormat = builder.nativeFormat;
        this.savepointId = builder.savepointId;
        this.savepointLocation = builder.savepointLocation;
        this.savepointOrigin = builder.savepointOrigin;
        this.status = builder.status;
        this.stopWithDrainEnabled = builder.stopWithDrainEnabled;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Savepoint create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return createdAt
     */
    public Long getCreatedAt() {
        return this.createdAt;
    }

    /**
     * @return deploymentId
     */
    public String getDeploymentId() {
        return this.deploymentId;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return jobId
     */
    public String getJobId() {
        return this.jobId;
    }

    /**
     * @return modifiedAt
     */
    public Long getModifiedAt() {
        return this.modifiedAt;
    }

    /**
     * @return namespace
     */
    public String getNamespace() {
        return this.namespace;
    }

    /**
     * @return nativeFormat
     */
    public Boolean getNativeFormat() {
        return this.nativeFormat;
    }

    /**
     * @return savepointId
     */
    public String getSavepointId() {
        return this.savepointId;
    }

    /**
     * @return savepointLocation
     */
    public String getSavepointLocation() {
        return this.savepointLocation;
    }

    /**
     * @return savepointOrigin
     */
    public String getSavepointOrigin() {
        return this.savepointOrigin;
    }

    /**
     * @return status
     */
    public SavepointStatus getStatus() {
        return this.status;
    }

    /**
     * @return stopWithDrainEnabled
     */
    public Boolean getStopWithDrainEnabled() {
        return this.stopWithDrainEnabled;
    }

    public static final class Builder {
        private Long createdAt; 
        private String deploymentId; 
        private String description; 
        private String jobId; 
        private Long modifiedAt; 
        private String namespace; 
        private Boolean nativeFormat; 
        private String savepointId; 
        private String savepointLocation; 
        private String savepointOrigin; 
        private SavepointStatus status; 
        private Boolean stopWithDrainEnabled; 

        private Builder() {
        } 

        private Builder(Savepoint model) {
            this.createdAt = model.createdAt;
            this.deploymentId = model.deploymentId;
            this.description = model.description;
            this.jobId = model.jobId;
            this.modifiedAt = model.modifiedAt;
            this.namespace = model.namespace;
            this.nativeFormat = model.nativeFormat;
            this.savepointId = model.savepointId;
            this.savepointLocation = model.savepointLocation;
            this.savepointOrigin = model.savepointOrigin;
            this.status = model.status;
            this.stopWithDrainEnabled = model.stopWithDrainEnabled;
        } 

        /**
         * <p>The time when the savepoint was created.</p>
         * 
         * <strong>example:</strong>
         * <p>1659066711</p>
         */
        public Builder createdAt(Long createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * <p>The deployment ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1d716b22-6aad-4be2-85c2-50cfc757****</p>
         */
        public Builder deploymentId(String deploymentId) {
            this.deploymentId = deploymentId;
            return this;
        }

        /**
         * <p>The description of the savepoint.</p>
         * 
         * <strong>example:</strong>
         * <p>作业快照1</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The job ID.</p>
         * 
         * <strong>example:</strong>
         * <p>5af678c0-7db0-4650-94c2-d2604f0a****</p>
         */
        public Builder jobId(String jobId) {
            this.jobId = jobId;
            return this;
        }

        /**
         * <p>The time when the savepoint was last modified.</p>
         * 
         * <strong>example:</strong>
         * <p>1659069473</p>
         */
        public Builder modifiedAt(Long modifiedAt) {
            this.modifiedAt = modifiedAt;
            return this;
        }

        /**
         * <p>The name of the namespace.</p>
         * 
         * <strong>example:</strong>
         * <p>namespacetest</p>
         */
        public Builder namespace(String namespace) {
            this.namespace = namespace;
            return this;
        }

        /**
         * <p>Specifies whether the savepoint is in native format.</p>
         * 
         * <strong>example:</strong>
         * <p>TRUE</p>
         */
        public Builder nativeFormat(Boolean nativeFormat) {
            this.nativeFormat = nativeFormat;
            return this;
        }

        /**
         * <p>The savepoint ID.</p>
         * 
         * <strong>example:</strong>
         * <p>354dde66-a3ae-463e-967a-0b4107fd****</p>
         */
        public Builder savepointId(String savepointId) {
            this.savepointId = savepointId;
            return this;
        }

        /**
         * <p>The storage URL of the savepoint.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://oss/bucket/flink/flink-jobs/namespaces/vvp-team/deployments/5a19a71b-1c42-4f34-94fd-86cf60782c81/checkpoints/sp-3285">https://oss/bucket/flink/flink-jobs/namespaces/vvp-team/deployments/5a19a71b-1c42-4f34-94fd-86cf60782c81/checkpoints/sp-3285</a></p>
         */
        public Builder savepointLocation(String savepointLocation) {
            this.savepointLocation = savepointLocation;
            return this;
        }

        /**
         * <p>The method that is used to create a savepoint.</p>
         * <ul>
         * <li><p><code>USER_REQUEST</code>: The savepoint is manually created.</p>
         * </li>
         * <li><p><code>STOP_WITH_SAVEPOINT</code>: The savepoint is created when you cancel the deployment.</p>
         * </li>
         * <li><p><code>RETAINED_CHECKPOINT</code>: The savepoint is created based on the returned checkpoint.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>USER_REQUEST</p>
         */
        public Builder savepointOrigin(String savepointOrigin) {
            this.savepointOrigin = savepointOrigin;
            return this;
        }

        /**
         * <p>The status of the savepoint.</p>
         */
        public Builder status(SavepointStatus status) {
            this.status = status;
            return this;
        }

        /**
         * <p>Specifies whether to use the stop-with-drain mode.</p>
         * 
         * <strong>example:</strong>
         * <p>TRUE</p>
         */
        public Builder stopWithDrainEnabled(Boolean stopWithDrainEnabled) {
            this.stopWithDrainEnabled = stopWithDrainEnabled;
            return this;
        }

        public Savepoint build() {
            return new Savepoint(this);
        } 

    } 

}
