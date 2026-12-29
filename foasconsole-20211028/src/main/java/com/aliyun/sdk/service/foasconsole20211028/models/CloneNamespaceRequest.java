// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.foasconsole20211028.models;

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
 * {@link CloneNamespaceRequest} extends {@link RequestModel}
 *
 * <p>CloneNamespaceRequest</p>
 */
public class CloneNamespaceRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CloneDeploymentWithState")
    private Boolean cloneDeploymentWithState;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CloneType")
    private String cloneType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CloneVersion")
    private String cloneVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DeploymentCloneType")
    private String deploymentCloneType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DeploymentIds")
    private java.util.List<String> deploymentIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ErrorHandlingMode")
    private String errorHandlingMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Region")
    @com.aliyun.core.annotation.Validation(required = true)
    private String region;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RunningStreamDeploymentCloneMode")
    private String runningStreamDeploymentCloneMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SelectedCloneTypes")
    private java.util.List<String> selectedCloneTypes;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceInstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sourceInstanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceNamespace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sourceNamespace;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetInstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String targetInstanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetNamespace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String targetNamespace;

    private CloneNamespaceRequest(Builder builder) {
        super(builder);
        this.cloneDeploymentWithState = builder.cloneDeploymentWithState;
        this.cloneType = builder.cloneType;
        this.cloneVersion = builder.cloneVersion;
        this.deploymentCloneType = builder.deploymentCloneType;
        this.deploymentIds = builder.deploymentIds;
        this.errorHandlingMode = builder.errorHandlingMode;
        this.region = builder.region;
        this.runningStreamDeploymentCloneMode = builder.runningStreamDeploymentCloneMode;
        this.selectedCloneTypes = builder.selectedCloneTypes;
        this.sourceInstanceId = builder.sourceInstanceId;
        this.sourceNamespace = builder.sourceNamespace;
        this.targetInstanceId = builder.targetInstanceId;
        this.targetNamespace = builder.targetNamespace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CloneNamespaceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return cloneDeploymentWithState
     */
    public Boolean getCloneDeploymentWithState() {
        return this.cloneDeploymentWithState;
    }

    /**
     * @return cloneType
     */
    public String getCloneType() {
        return this.cloneType;
    }

    /**
     * @return cloneVersion
     */
    public String getCloneVersion() {
        return this.cloneVersion;
    }

    /**
     * @return deploymentCloneType
     */
    public String getDeploymentCloneType() {
        return this.deploymentCloneType;
    }

    /**
     * @return deploymentIds
     */
    public java.util.List<String> getDeploymentIds() {
        return this.deploymentIds;
    }

    /**
     * @return errorHandlingMode
     */
    public String getErrorHandlingMode() {
        return this.errorHandlingMode;
    }

    /**
     * @return region
     */
    public String getRegion() {
        return this.region;
    }

    /**
     * @return runningStreamDeploymentCloneMode
     */
    public String getRunningStreamDeploymentCloneMode() {
        return this.runningStreamDeploymentCloneMode;
    }

    /**
     * @return selectedCloneTypes
     */
    public java.util.List<String> getSelectedCloneTypes() {
        return this.selectedCloneTypes;
    }

    /**
     * @return sourceInstanceId
     */
    public String getSourceInstanceId() {
        return this.sourceInstanceId;
    }

    /**
     * @return sourceNamespace
     */
    public String getSourceNamespace() {
        return this.sourceNamespace;
    }

    /**
     * @return targetInstanceId
     */
    public String getTargetInstanceId() {
        return this.targetInstanceId;
    }

    /**
     * @return targetNamespace
     */
    public String getTargetNamespace() {
        return this.targetNamespace;
    }

    public static final class Builder extends Request.Builder<CloneNamespaceRequest, Builder> {
        private Boolean cloneDeploymentWithState; 
        private String cloneType; 
        private String cloneVersion; 
        private String deploymentCloneType; 
        private java.util.List<String> deploymentIds; 
        private String errorHandlingMode; 
        private String region; 
        private String runningStreamDeploymentCloneMode; 
        private java.util.List<String> selectedCloneTypes; 
        private String sourceInstanceId; 
        private String sourceNamespace; 
        private String targetInstanceId; 
        private String targetNamespace; 

        private Builder() {
            super();
        } 

        private Builder(CloneNamespaceRequest request) {
            super(request);
            this.cloneDeploymentWithState = request.cloneDeploymentWithState;
            this.cloneType = request.cloneType;
            this.cloneVersion = request.cloneVersion;
            this.deploymentCloneType = request.deploymentCloneType;
            this.deploymentIds = request.deploymentIds;
            this.errorHandlingMode = request.errorHandlingMode;
            this.region = request.region;
            this.runningStreamDeploymentCloneMode = request.runningStreamDeploymentCloneMode;
            this.selectedCloneTypes = request.selectedCloneTypes;
            this.sourceInstanceId = request.sourceInstanceId;
            this.sourceNamespace = request.sourceNamespace;
            this.targetInstanceId = request.targetInstanceId;
            this.targetNamespace = request.targetNamespace;
        } 

        /**
         * <p>Specifies whether to clone stream jobs with state.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder cloneDeploymentWithState(Boolean cloneDeploymentWithState) {
            this.putQueryParameter("CloneDeploymentWithState", cloneDeploymentWithState);
            this.cloneDeploymentWithState = cloneDeploymentWithState;
            return this;
        }

        /**
         * <p>The clone type.</p>
         * 
         * <strong>example:</strong>
         * <p>PART</p>
         */
        public Builder cloneType(String cloneType) {
            this.putQueryParameter("CloneType", cloneType);
            this.cloneType = cloneType;
            return this;
        }

        /**
         * <p>The version identifier in the clone configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>V2</p>
         */
        public Builder cloneVersion(String cloneVersion) {
            this.putQueryParameter("CloneVersion", cloneVersion);
            this.cloneVersion = cloneVersion;
            return this;
        }

        /**
         * <p>The deployment clone type. Valid values: ALL, PART.</p>
         * 
         * <strong>example:</strong>
         * <p>ALL</p>
         */
        public Builder deploymentCloneType(String deploymentCloneType) {
            this.putQueryParameter("DeploymentCloneType", deploymentCloneType);
            this.deploymentCloneType = deploymentCloneType;
            return this;
        }

        /**
         * <p>The IDs of the deployed jobs to clone.</p>
         */
        public Builder deploymentIds(java.util.List<String> deploymentIds) {
            String deploymentIdsShrink = shrink(deploymentIds, "DeploymentIds", "json");
            this.putQueryParameter("DeploymentIds", deploymentIdsShrink);
            this.deploymentIds = deploymentIds;
            return this;
        }

        /**
         * <p>The error handling policy for cloning failures.</p>
         * 
         * <strong>example:</strong>
         * <p>SKIP</p>
         */
        public Builder errorHandlingMode(String errorHandlingMode) {
            this.putQueryParameter("ErrorHandlingMode", errorHandlingMode);
            this.errorHandlingMode = errorHandlingMode;
            return this;
        }

        /**
         * <p>The region ID of the source and destination workspaces.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder region(String region) {
            this.putQueryParameter("Region", region);
            this.region = region;
            return this;
        }

        /**
         * <p>The clone mode for running stream jobs. Valid values: SKIP, DO_NOT_SKIP.</p>
         * 
         * <strong>example:</strong>
         * <p>SKIP</p>
         */
        public Builder runningStreamDeploymentCloneMode(String runningStreamDeploymentCloneMode) {
            this.putQueryParameter("RunningStreamDeploymentCloneMode", runningStreamDeploymentCloneMode);
            this.runningStreamDeploymentCloneMode = runningStreamDeploymentCloneMode;
            return this;
        }

        /**
         * <p>The list of resource types selected for cloning.</p>
         */
        public Builder selectedCloneTypes(java.util.List<String> selectedCloneTypes) {
            String selectedCloneTypesShrink = shrink(selectedCloneTypes, "SelectedCloneTypes", "json");
            this.putQueryParameter("SelectedCloneTypes", selectedCloneTypesShrink);
            this.selectedCloneTypes = selectedCloneTypes;
            return this;
        }

        /**
         * <p>The ID of the source workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>f-cn-wwo36qj****</p>
         */
        public Builder sourceInstanceId(String sourceInstanceId) {
            this.putQueryParameter("SourceInstanceId", sourceInstanceId);
            this.sourceInstanceId = sourceInstanceId;
            return this;
        }

        /**
         * <p>The name of the source project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>di-59084344584****</p>
         */
        public Builder sourceNamespace(String sourceNamespace) {
            this.putQueryParameter("SourceNamespace", sourceNamespace);
            this.sourceNamespace = sourceNamespace;
            return this;
        }

        /**
         * <p>The ID of the destination workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>f-cn-wwo36qk****</p>
         */
        public Builder targetInstanceId(String targetInstanceId) {
            this.putQueryParameter("TargetInstanceId", targetInstanceId);
            this.targetInstanceId = targetInstanceId;
            return this;
        }

        /**
         * <p>The name of the destination project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>di-59084344585****</p>
         */
        public Builder targetNamespace(String targetNamespace) {
            this.putQueryParameter("TargetNamespace", targetNamespace);
            this.targetNamespace = targetNamespace;
            return this;
        }

        @Override
        public CloneNamespaceRequest build() {
            return new CloneNamespaceRequest(this);
        } 

    } 

}
