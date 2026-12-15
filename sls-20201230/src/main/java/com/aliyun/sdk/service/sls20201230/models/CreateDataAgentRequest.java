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
 * {@link CreateDataAgentRequest} extends {@link RequestModel}
 *
 * <p>CreateDataAgentRequest</p>
 */
public class CreateDataAgentRequest extends Request {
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
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("roleArn")
    @com.aliyun.core.annotation.Validation(required = true)
    private String roleArn;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("systemPrompt")
    private String systemPrompt;

    private CreateDataAgentRequest(Builder builder) {
        super(builder);
        this.contextModels = builder.contextModels;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.name = builder.name;
        this.roleArn = builder.roleArn;
        this.systemPrompt = builder.systemPrompt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateDataAgentRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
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
     * @return name
     */
    public String getName() {
        return this.name;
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

    public static final class Builder extends Request.Builder<CreateDataAgentRequest, Builder> {
        private java.util.List<String> contextModels; 
        private String description; 
        private String displayName; 
        private String name; 
        private String roleArn; 
        private String systemPrompt; 

        private Builder() {
            super();
        } 

        private Builder(CreateDataAgentRequest request) {
            super(request);
            this.contextModels = request.contextModels;
            this.description = request.description;
            this.displayName = request.displayName;
            this.name = request.name;
            this.roleArn = request.roleArn;
            this.systemPrompt = request.systemPrompt;
        } 

        /**
         * <p>The list of context model names associated with the DataAgent. Context models provide business semantics (data sources, metrics, dimensions, and terms) for the DataAgent. After association, the DataAgent can locate your log data when answering questions.</p>
         * <p>This parameter is required.</p>
         */
        public Builder contextModels(java.util.List<String> contextModels) {
            this.putBodyParameter("contextModels", contextModels);
            this.contextModels = contextModels;
            return this;
        }

        /**
         * <p>The description of the DataAgent. It is used to describe its scope of responsibilities and applicable scenarios. It is only for display and search purposes and does not affect runtime behavior. The keyword parameter in the list operation performs fuzzy matching with this description.</p>
         * 
         * <strong>example:</strong>
         * <p>Responsible for analyzing order and revenue-related logs and outputting daily summary reports</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The display name. A short title for UI display. It can contain Chinese characters, spaces, and punctuation marks, with a maximum length of 256 characters (calculated by character count, not byte count). If this parameter is not passed or an empty string is passed, it indicates that it is not set. In this case, the operation returns an empty string <code>&quot;&quot;</code> (it is not backfilled with <code>name</code>). For display, you can fall back to <code>displayName || name</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>Order Analysis Assistant</p>
         */
        public Builder displayName(String displayName) {
            this.putBodyParameter("displayName", displayName);
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>The name of the DataAgent. It must be unique within the same account. It can contain only uppercase and lowercase letters, digits, underscores (_), and hyphens (-), and must be 4 to 128 characters in length. It cannot be modified after creation. Subsequent queries, updates, and deletions of the DataAgent and its sessions use this name to locate the resource.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>order-analysis-agent</p>
         */
        public Builder name(String name) {
            this.putBodyParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The ARN of the RAM role that the DataAgent assumes to access resources in your account. The format is acs:ram::<Alibaba Cloud account UID>:role/<Role name>. The role must allow Simple Log Service to assume it so that the DataAgent can read your data with its permissions. If you call this operation as a RAM user or by assuming a role, the caller must also have the ram:PassRole permission for the role. Otherwise, a 401 error is returned.</p>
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
         * <p>The system prompt of the DataAgent. It is used to set its role positioning, capability boundaries, and response style.</p>
         * 
         * <strong>example:</strong>
         * <p>You are a data analytics assistant in the order domain. Only answer questions related to orders and revenue. If you are unsure, explain the reason instead of guessing</p>
         */
        public Builder systemPrompt(String systemPrompt) {
            this.putBodyParameter("systemPrompt", systemPrompt);
            this.systemPrompt = systemPrompt;
            return this;
        }

        @Override
        public CreateDataAgentRequest build() {
            return new CreateDataAgentRequest(this);
        } 

    } 

}
