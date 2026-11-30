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
 * {@link ScheduledPlanAppliedInfo} extends {@link TeaModel}
 *
 * <p>ScheduledPlanAppliedInfo</p>
 */
public class ScheduledPlanAppliedInfo extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("deploymentId")
    private String deploymentId;

    @com.aliyun.core.annotation.NameInMap("expectedState")
    private String expectedState;

    @com.aliyun.core.annotation.NameInMap("modifiedAt")
    private String modifiedAt;

    @com.aliyun.core.annotation.NameInMap("modifier")
    private String modifier;

    @com.aliyun.core.annotation.NameInMap("modifierName")
    private String modifierName;

    @com.aliyun.core.annotation.NameInMap("namespace")
    private String namespace;

    @com.aliyun.core.annotation.NameInMap("scheduledPlanId")
    private String scheduledPlanId;

    @com.aliyun.core.annotation.NameInMap("scheduledPlanName")
    private String scheduledPlanName;

    @com.aliyun.core.annotation.NameInMap("statusState")
    private String statusState;

    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private ScheduledPlanAppliedInfo(Builder builder) {
        this.deploymentId = builder.deploymentId;
        this.expectedState = builder.expectedState;
        this.modifiedAt = builder.modifiedAt;
        this.modifier = builder.modifier;
        this.modifierName = builder.modifierName;
        this.namespace = builder.namespace;
        this.scheduledPlanId = builder.scheduledPlanId;
        this.scheduledPlanName = builder.scheduledPlanName;
        this.statusState = builder.statusState;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ScheduledPlanAppliedInfo create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return deploymentId
     */
    public String getDeploymentId() {
        return this.deploymentId;
    }

    /**
     * @return expectedState
     */
    public String getExpectedState() {
        return this.expectedState;
    }

    /**
     * @return modifiedAt
     */
    public String getModifiedAt() {
        return this.modifiedAt;
    }

    /**
     * @return modifier
     */
    public String getModifier() {
        return this.modifier;
    }

    /**
     * @return modifierName
     */
    public String getModifierName() {
        return this.modifierName;
    }

    /**
     * @return namespace
     */
    public String getNamespace() {
        return this.namespace;
    }

    /**
     * @return scheduledPlanId
     */
    public String getScheduledPlanId() {
        return this.scheduledPlanId;
    }

    /**
     * @return scheduledPlanName
     */
    public String getScheduledPlanName() {
        return this.scheduledPlanName;
    }

    /**
     * @return statusState
     */
    public String getStatusState() {
        return this.statusState;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder {
        private String deploymentId; 
        private String expectedState; 
        private String modifiedAt; 
        private String modifier; 
        private String modifierName; 
        private String namespace; 
        private String scheduledPlanId; 
        private String scheduledPlanName; 
        private String statusState; 
        private String workspace; 

        private Builder() {
        } 

        private Builder(ScheduledPlanAppliedInfo model) {
            this.deploymentId = model.deploymentId;
            this.expectedState = model.expectedState;
            this.modifiedAt = model.modifiedAt;
            this.modifier = model.modifier;
            this.modifierName = model.modifierName;
            this.namespace = model.namespace;
            this.scheduledPlanId = model.scheduledPlanId;
            this.scheduledPlanName = model.scheduledPlanName;
            this.statusState = model.statusState;
            this.workspace = model.workspace;
        } 

        /**
         * <p>The job ID.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-0000-0000-000000000001</p>
         */
        public Builder deploymentId(String deploymentId) {
            this.deploymentId = deploymentId;
            return this;
        }

        /**
         * <p>The expected state.</p>
         * 
         * <strong>example:</strong>
         * <p>RUNNING</p>
         */
        public Builder expectedState(String expectedState) {
            this.expectedState = expectedState;
            return this;
        }

        /**
         * <p>The modification time.</p>
         * 
         * <strong>example:</strong>
         * <p>1723197248</p>
         */
        public Builder modifiedAt(String modifiedAt) {
            this.modifiedAt = modifiedAt;
            return this;
        }

        /**
         * <p>The modifier.</p>
         * 
         * <strong>example:</strong>
         * <p>27846363877456****</p>
         */
        public Builder modifier(String modifier) {
            this.modifier = modifier;
            return this;
        }

        /**
         * <p>The modifier name.</p>
         * 
         * <strong>example:</strong>
         * <p>****@streamcompute.onaliyun.com</p>
         */
        public Builder modifierName(String modifierName) {
            this.modifierName = modifierName;
            return this;
        }

        /**
         * <p>The project namespace ID.</p>
         * 
         * <strong>example:</strong>
         * <p>default-namespace</p>
         */
        public Builder namespace(String namespace) {
            this.namespace = namespace;
            return this;
        }

        /**
         * <p>The scheduled plan ID.</p>
         * 
         * <strong>example:</strong>
         * <p>f3b4ec1e-85dc-4b1d-9726-1d7f4c37****</p>
         */
        public Builder scheduledPlanId(String scheduledPlanId) {
            this.scheduledPlanId = scheduledPlanId;
            return this;
        }

        /**
         * <p>The scheduled plan name.</p>
         * 
         * <strong>example:</strong>
         * <p>test-scheduled-plan</p>
         */
        public Builder scheduledPlanName(String scheduledPlanName) {
            this.scheduledPlanName = scheduledPlanName;
            return this;
        }

        /**
         * <p>The actual state.</p>
         * 
         * <strong>example:</strong>
         * <p>WAITING</p>
         */
        public Builder statusState(String statusState) {
            this.statusState = statusState;
            return this;
        }

        /**
         * <p>The workspace ID.</p>
         * 
         * <strong>example:</strong>
         * <p>edcef******b4f</p>
         */
        public Builder workspace(String workspace) {
            this.workspace = workspace;
            return this;
        }

        public ScheduledPlanAppliedInfo build() {
            return new ScheduledPlanAppliedInfo(this);
        } 

    } 

}
