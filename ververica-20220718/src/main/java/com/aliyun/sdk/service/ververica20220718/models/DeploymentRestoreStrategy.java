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
 * {@link DeploymentRestoreStrategy} extends {@link TeaModel}
 *
 * <p>DeploymentRestoreStrategy</p>
 */
public class DeploymentRestoreStrategy extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("allowNonRestoredState")
    private Boolean allowNonRestoredState;

    @com.aliyun.core.annotation.NameInMap("jobStartTimeInMs")
    private Long jobStartTimeInMs;

    @com.aliyun.core.annotation.NameInMap("kind")
    private String kind;

    @com.aliyun.core.annotation.NameInMap("savepointId")
    private String savepointId;

    private DeploymentRestoreStrategy(Builder builder) {
        this.allowNonRestoredState = builder.allowNonRestoredState;
        this.jobStartTimeInMs = builder.jobStartTimeInMs;
        this.kind = builder.kind;
        this.savepointId = builder.savepointId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeploymentRestoreStrategy create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return allowNonRestoredState
     */
    public Boolean getAllowNonRestoredState() {
        return this.allowNonRestoredState;
    }

    /**
     * @return jobStartTimeInMs
     */
    public Long getJobStartTimeInMs() {
        return this.jobStartTimeInMs;
    }

    /**
     * @return kind
     */
    public String getKind() {
        return this.kind;
    }

    /**
     * @return savepointId
     */
    public String getSavepointId() {
        return this.savepointId;
    }

    public static final class Builder {
        private Boolean allowNonRestoredState; 
        private Long jobStartTimeInMs; 
        private String kind; 
        private String savepointId; 

        private Builder() {
        } 

        private Builder(DeploymentRestoreStrategy model) {
            this.allowNonRestoredState = model.allowNonRestoredState;
            this.jobStartTimeInMs = model.jobStartTimeInMs;
            this.kind = model.kind;
            this.savepointId = model.savepointId;
        } 

        /**
         * <p>Specifies whether to allow specific operator states to be skipped. This parameter is required only when a Python deployment or a JAR deployment is resumed with state data.</p>
         * 
         * <strong>example:</strong>
         * <p>TRUE</p>
         */
        public Builder allowNonRestoredState(Boolean allowNonRestoredState) {
            this.allowNonRestoredState = allowNonRestoredState;
            return this;
        }

        /**
         * <p>The time point at which the deployment is started without states. You must enter a 13-digit timestamp. If you set the kind parameter to NONE, you can configure this parameter to allow all source tables for which the startTime parameter is configured to read data from the specified time point.</p>
         * 
         * <strong>example:</strong>
         * <p>1660293803155</p>
         */
        public Builder jobStartTimeInMs(Long jobStartTimeInMs) {
            this.jobStartTimeInMs = jobStartTimeInMs;
            return this;
        }

        /**
         * <p>The type of the start offset. Valid values:</p>
         * <ul>
         * <li><p>NONE: The deployment is started without states.</p>
         * </li>
         * <li><p>LATEST_SAVEPOINT: The deployment is started from the latest savepoint.</p>
         * </li>
         * <li><p>FROM_SAVEPOINT: The deployment is started from the specified savepoint.</p>
         * </li>
         * <li><p>LATEST_STATE: The deployment is started from the latest state of the deployment.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>LATEST_STATE</p>
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * <p>The ID of the savepoint for starting the deployment. This parameter is required when the kind parameter is set to FROM_SAVEPOINT.</p>
         * 
         * <strong>example:</strong>
         * <p>354dde66-a3ae-463e-967a-0b4107fd****</p>
         */
        public Builder savepointId(String savepointId) {
            this.savepointId = savepointId;
            return this;
        }

        public DeploymentRestoreStrategy build() {
            return new DeploymentRestoreStrategy(this);
        } 

    } 

}
