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
         * <p>固定为 CONTACT、CONTACT_GROUP、ALERT_ROBOT、WEBHOOK，字符串数组，不含排班。</p>
         */
        public Builder objectTypes(java.util.List<String> objectTypes) {
            this.objectTypes = objectTypes;
            return this;
        }

        /**
         * <p>布尔值，本期不承诺整户单瞬间快照，读取起止时间仍单独提供。</p>
         */
        public Builder snapshotConsistentAcrossDetection(Boolean snapshotConsistentAcrossDetection) {
            this.snapshotConsistentAcrossDetection = snapshotConsistentAcrossDetection;
            return this;
        }

        /**
         * <p>固定为 CMS、ARMS，类型为字符串数组。</p>
         */
        public Builder sourceSystems(java.util.List<String> sourceSystems) {
            this.sourceSystems = sourceSystems;
            return this;
        }

        /**
         * <p>固定为 OBS，表示 CMS 2.0 对照对象。</p>
         */
        public Builder targetSystem(String targetSystem) {
            this.targetSystem = targetSystem;
            return this;
        }

        /**
         * <p>布尔值，本期固定账号完整范围，不按工作空间过滤。</p>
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
