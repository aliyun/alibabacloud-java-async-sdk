// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentloop20260520.models;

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
 * {@link DeleteOptimizationProjectRequest} extends {@link RequestModel}
 *
 * <p>DeleteOptimizationProjectRequest</p>
 */
public class DeleteOptimizationProjectRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("agentSpace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String agentSpace;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("projectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String projectName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("retainData")
    private Boolean retainData;

    private DeleteOptimizationProjectRequest(Builder builder) {
        super(builder);
        this.agentSpace = builder.agentSpace;
        this.projectName = builder.projectName;
        this.retainData = builder.retainData;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteOptimizationProjectRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentSpace
     */
    public String getAgentSpace() {
        return this.agentSpace;
    }

    /**
     * @return projectName
     */
    public String getProjectName() {
        return this.projectName;
    }

    /**
     * @return retainData
     */
    public Boolean getRetainData() {
        return this.retainData;
    }

    public static final class Builder extends Request.Builder<DeleteOptimizationProjectRequest, Builder> {
        private String agentSpace; 
        private String projectName; 
        private Boolean retainData; 

        private Builder() {
            super();
        } 

        private Builder(DeleteOptimizationProjectRequest request) {
            super(request);
            this.agentSpace = request.agentSpace;
            this.projectName = request.projectName;
            this.retainData = request.retainData;
        } 

        /**
         * <p>The name of the AgentSpace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>wx-coding</p>
         */
        public Builder agentSpace(String agentSpace) {
            this.putPathParameter("agentSpace", agentSpace);
            this.agentSpace = agentSpace;
            return this;
        }

        /**
         * <p>The name of the optimization project specified during creation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dingtalk-qa</p>
         */
        public Builder projectName(String projectName) {
            this.putPathParameter("projectName", projectName);
            this.projectName = projectName;
            return this;
        }

        /**
         * <p>Specifies whether to retain the self-managed exclusive datasets and data of the project.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder retainData(Boolean retainData) {
            this.putQueryParameter("retainData", retainData);
            this.retainData = retainData;
            return this;
        }

        @Override
        public DeleteOptimizationProjectRequest build() {
            return new DeleteOptimizationProjectRequest(this);
        } 

    } 

}
