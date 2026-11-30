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
 * {@link StartJobRequestBody} extends {@link TeaModel}
 *
 * <p>StartJobRequestBody</p>
 */
public class StartJobRequestBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("deploymentId")
    private String deploymentId;

    @com.aliyun.core.annotation.NameInMap("resourceSettingSpec")
    private BriefResourceSetting resourceSettingSpec;

    @com.aliyun.core.annotation.NameInMap("restoreStrategy")
    private DeploymentRestoreStrategy restoreStrategy;

    private StartJobRequestBody(Builder builder) {
        this.deploymentId = builder.deploymentId;
        this.resourceSettingSpec = builder.resourceSettingSpec;
        this.restoreStrategy = builder.restoreStrategy;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static StartJobRequestBody create() {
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
     * @return resourceSettingSpec
     */
    public BriefResourceSetting getResourceSettingSpec() {
        return this.resourceSettingSpec;
    }

    /**
     * @return restoreStrategy
     */
    public DeploymentRestoreStrategy getRestoreStrategy() {
        return this.restoreStrategy;
    }

    public static final class Builder {
        private String deploymentId; 
        private BriefResourceSetting resourceSettingSpec; 
        private DeploymentRestoreStrategy restoreStrategy; 

        private Builder() {
        } 

        private Builder(StartJobRequestBody model) {
            this.deploymentId = model.deploymentId;
            this.resourceSettingSpec = model.resourceSettingSpec;
            this.restoreStrategy = model.restoreStrategy;
        } 

        /**
         * <p>The ID of the deployed job.</p>
         * 
         * <strong>example:</strong>
         * <p>5a19a71b-1c42-4f34-94fd-86cf6078****</p>
         */
        public Builder deploymentId(String deploymentId) {
            this.deploymentId = deploymentId;
            return this;
        }

        /**
         * <p>The job resource settings.</p>
         */
        public Builder resourceSettingSpec(BriefResourceSetting resourceSettingSpec) {
            this.resourceSettingSpec = resourceSettingSpec;
            return this;
        }

        /**
         * <p>The startup position settings for the job instance.</p>
         */
        public Builder restoreStrategy(DeploymentRestoreStrategy restoreStrategy) {
            this.restoreStrategy = restoreStrategy;
            return this;
        }

        public StartJobRequestBody build() {
            return new StartJobRequestBody(this);
        } 

    } 

}
