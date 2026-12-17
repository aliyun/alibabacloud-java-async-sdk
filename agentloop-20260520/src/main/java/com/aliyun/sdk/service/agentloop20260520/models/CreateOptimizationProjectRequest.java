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
 * {@link CreateOptimizationProjectRequest} extends {@link RequestModel}
 *
 * <p>CreateOptimizationProjectRequest</p>
 */
public class CreateOptimizationProjectRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("agentSpace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String agentSpace;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("config")
    private java.util.Map<String, ?> config;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("displayName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String displayName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("projectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String projectName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("clientToken")
    private String clientToken;

    private CreateOptimizationProjectRequest(Builder builder) {
        super(builder);
        this.agentSpace = builder.agentSpace;
        this.config = builder.config;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.projectName = builder.projectName;
        this.clientToken = builder.clientToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateOptimizationProjectRequest create() {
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
     * @return config
     */
    public java.util.Map<String, ?> getConfig() {
        return this.config;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return displayName
     */
    public String getDisplayName() {
        return this.displayName;
    }

    /**
     * @return projectName
     */
    public String getProjectName() {
        return this.projectName;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    public static final class Builder extends Request.Builder<CreateOptimizationProjectRequest, Builder> {
        private String agentSpace; 
        private java.util.Map<String, ?> config; 
        private String description; 
        private String displayName; 
        private String projectName; 
        private String clientToken; 

        private Builder() {
            super();
        } 

        private Builder(CreateOptimizationProjectRequest request) {
            super(request);
            this.agentSpace = request.agentSpace;
            this.config = request.config;
            this.description = request.description;
            this.displayName = request.displayName;
            this.projectName = request.projectName;
            this.clientToken = request.clientToken;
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
         * <p>The project configuration. trajectoryFilter is the trajectory filter object, and automation switches take effect independently.</p>
         */
        public Builder config(java.util.Map<String, ?> config) {
            this.putBodyParameter("config", config);
            this.config = config;
            return this;
        }

        /**
         * <p>The description of the optimization project. The maximum length is 256 characters. NUL characters are not allowed.</p>
         * 
         * <strong>example:</strong>
         * <p>Improve issue troubleshooting and response accuracy</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The display name of the optimization project. The length is 1 to 128 single-line characters after leading and trailing whitespaces are removed.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>DingTalk Q&amp;A optimization</p>
         */
        public Builder displayName(String displayName) {
            this.putBodyParameter("displayName", displayName);
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>The name of the optimization project. The length is 3 to 28 characters after leading and trailing whitespaces are removed. It can contain lowercase letters, digits, hyphens, and underscores, and must start and end with a lowercase letter or a digit.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dingtalk-qa</p>
         */
        public Builder projectName(String projectName) {
            this.putBodyParameter("projectName", projectName);
            this.projectName = projectName;
            return this;
        }

        /**
         * <p>The idempotency token. Use the same value for retries of the same request. The maximum length is 256 UTF-8 bytes after leading and trailing whitespaces are removed. The gateway also accepts values passed in the JSON request body by legacy clients. If the value is passed in both places, the values must be identical.</p>
         * 
         * <strong>example:</strong>
         * <p>a1b2c3d4-1234-5678-90ab-cdef12345678</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("clientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        @Override
        public CreateOptimizationProjectRequest build() {
            return new CreateOptimizationProjectRequest(this);
        } 

    } 

}
