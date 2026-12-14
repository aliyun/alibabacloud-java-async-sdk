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
 * {@link AlertTargetConflictScope} extends {@link TeaModel}
 *
 * <p>AlertTargetConflictScope</p>
 */
public class AlertTargetConflictScope extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("objectTypes")
    private java.util.List<String> objectTypes;

    @com.aliyun.core.annotation.NameInMap("snapshotConsistentAcrossDetection")
    private Boolean snapshotConsistentAcrossDetection;

    @com.aliyun.core.annotation.NameInMap("sourceSystems")
    private java.util.List<String> sourceSystems;

    @com.aliyun.core.annotation.NameInMap("targetSystem")
    private String targetSystem;

    @com.aliyun.core.annotation.NameInMap("workspaceFiltered")
    private Boolean workspaceFiltered;

    private AlertTargetConflictScope(Builder builder) {
        this.objectTypes = builder.objectTypes;
        this.snapshotConsistentAcrossDetection = builder.snapshotConsistentAcrossDetection;
        this.sourceSystems = builder.sourceSystems;
        this.targetSystem = builder.targetSystem;
        this.workspaceFiltered = builder.workspaceFiltered;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AlertTargetConflictScope create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return objectTypes
     */
    public java.util.List<String> getObjectTypes() {
        return this.objectTypes;
    }

    /**
     * @return snapshotConsistentAcrossDetection
     */
    public Boolean getSnapshotConsistentAcrossDetection() {
        return this.snapshotConsistentAcrossDetection;
    }

    /**
     * @return sourceSystems
     */
    public java.util.List<String> getSourceSystems() {
        return this.sourceSystems;
    }

    /**
     * @return targetSystem
     */
    public String getTargetSystem() {
        return this.targetSystem;
    }

    /**
     * @return workspaceFiltered
     */
    public Boolean getWorkspaceFiltered() {
        return this.workspaceFiltered;
    }

    public static final class Builder {
        private java.util.List<String> objectTypes; 
        private Boolean snapshotConsistentAcrossDetection; 
        private java.util.List<String> sourceSystems; 
        private String targetSystem; 
        private Boolean workspaceFiltered; 

        private Builder() {
        } 

        private Builder(AlertTargetConflictScope model) {
            this.objectTypes = model.objectTypes;
            this.snapshotConsistentAcrossDetection = model.snapshotConsistentAcrossDetection;
            this.sourceSystems = model.sourceSystems;
            this.targetSystem = model.targetSystem;
            this.workspaceFiltered = model.workspaceFiltered;
        } 

        /**
         * <p>The list of object types, which is fixed to CONTACT, CONTACT_GROUP, ALERT_ROBOT, and WEBHOOK, returned as a string array and excluding on-call schedules.</p>
         */
        public Builder objectTypes(java.util.List<String> objectTypes) {
            this.objectTypes = objectTypes;
            return this;
        }

        /**
         * <p>The Boolean value that indicates whether a consistent snapshot is guaranteed during detection. For the current phase, an instantaneous snapshot for the entire account is not guaranteed, and the read start and end times are provided separately.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder snapshotConsistentAcrossDetection(Boolean snapshotConsistentAcrossDetection) {
            this.snapshotConsistentAcrossDetection = snapshotConsistentAcrossDetection;
            return this;
        }

        /**
         * <p>The list of source systems, which is fixed to CMS and ARMS and returned as a string array.</p>
         */
        public Builder sourceSystems(java.util.List<String> sourceSystems) {
            this.sourceSystems = sourceSystems;
            return this;
        }

        /**
         * <p>The target system, which is fixed to OBS and represents the reference object for CMS 2.0.</p>
         * 
         * <strong>example:</strong>
         * <p>OBS</p>
         */
        public Builder targetSystem(String targetSystem) {
            this.targetSystem = targetSystem;
            return this;
        }

        /**
         * <p>The Boolean value that indicates whether to filter by workspace. For the current phase, this is fixed to the full account scope and is not filtered by workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder workspaceFiltered(Boolean workspaceFiltered) {
            this.workspaceFiltered = workspaceFiltered;
            return this;
        }

        public AlertTargetConflictScope build() {
            return new AlertTargetConflictScope(this);
        } 

    } 

}
