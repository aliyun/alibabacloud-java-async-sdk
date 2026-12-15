// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link UpdateDataAgentRequest} extends {@link RequestModel}
 *
 * <p>UpdateDataAgentRequest</p>
 */
public class UpdateDataAgentRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("contextModels")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<String> contextModels;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("displayName")
    private String displayName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("roleArn")
    @com.aliyun.core.annotation.Validation(required = true)
    private String roleArn;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("systemPrompt")
    private String systemPrompt;

    private UpdateDataAgentRequest(Builder builder) {
        super(builder);
        this.name = builder.name;
        this.contextModels = builder.contextModels;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.roleArn = builder.roleArn;
        this.systemPrompt = builder.systemPrompt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateDataAgentRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return contextModels
     */
    public java.util.List<String> getContextModels() {
        return this.contextModels;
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
     * @return roleArn
     */
    public String getRoleArn() {
        return this.roleArn;
    }

    /**
     * @return systemPrompt
     */
    public String getSystemPrompt() {
        return this.systemPrompt;
    }

    public static final class Builder extends Request.Builder<UpdateDataAgentRequest, Builder> {
        private String name; 
        private java.util.List<String> contextModels; 
        private String description; 
        private String displayName; 
        private String roleArn; 
        private String systemPrompt; 

        private Builder() {
            super();
        } 

        private Builder(UpdateDataAgentRequest request) {
            super(request);
            this.name = request.name;
            this.contextModels = request.contextModels;
            this.description = request.description;
            this.displayName = request.displayName;
            this.roleArn = request.roleArn;
            this.systemPrompt = request.systemPrompt;
        } 

        /**
         * <p>The name of the DataAgent. It is passed in the request path to locate the DataAgent to be updated. The name itself cannot be modified.</p>
         * 
         * <strong>example:</strong>
         * <p>order-analysis-agent</p>
         */
        public Builder name(String name) {
            this.putPathParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The list of names of context models associated with the DataAgent. This parameter is required and must contain at least one context model. The update performs a full replacement. The list submitted in this request becomes the complete set of associations after the update.</p>
         * <p>This parameter is required.</p>
         */
        public Builder contextModels(java.util.List<String> contextModels) {
            this.putBodyParameter("contextModels", contextModels);
            this.contextModels = contextModels;
            return this;
        }

        /**
         * <p>The description of the DataAgent. It is used to describe its scope of responsibilities and applicable scenarios. It is only for display and search purposes and does not affect runtime behavior. If this parameter is not passed or an empty string is passed, the description is cleared. The keyword parameter in the list operation performs a fuzzy match with this description.</p>
         * 
         * <strong>example:</strong>
         * <p>Analyzes order and revenue-related logs and outputs daily summary reports</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The display name, which can be up to 256 characters in length and can contain Chinese characters. <strong>This operation performs a full replacement: omitting this field is equivalent to passing an empty string, which clears the existing display name</strong>. To retain the existing display name, submit it together with its original value.</p>
         * 
         * <strong>example:</strong>
         * <p>Order analysis assistant</p>
         */
        public Builder displayName(String displayName) {
            this.putBodyParameter("displayName", displayName);
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>The ARN of the RAM role assumed by DataAgent to access resources in your account. The format is acs:ram::&lt;Alibaba Cloud account ID&gt;:role/&lt;role name&gt;. This parameter is required. If you call this operation as a RAM user or by assuming a role, the caller must also have the ram:PassRole permission on this role. Otherwise, a 401 error is returned.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::123456789012****:role/sls-dataagent-role</p>
         */
        public Builder roleArn(String roleArn) {
            this.putBodyParameter("roleArn", roleArn);
            this.roleArn = roleArn;
            return this;
        }

        /**
         * <p>The system prompt of the DataAgent. It is used to set its role positioning, capability boundaries, and response style. If this parameter is not passed or an empty string is passed, the system prompt is cleared.</p>
         * 
         * <strong>example:</strong>
         * <p>You are a data analysis assistant in the order domain. Only answer questions related to orders and revenue. When uncertain, explain the reason instead of guessing</p>
         */
        public Builder systemPrompt(String systemPrompt) {
            this.putBodyParameter("systemPrompt", systemPrompt);
            this.systemPrompt = systemPrompt;
            return this;
        }

        @Override
        public UpdateDataAgentRequest build() {
            return new UpdateDataAgentRequest(this);
        } 

    } 

}
