// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eventbridge20200401.models;

import com.aliyun.sdk.gateway.eventbridge.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.eventbridge.models.*;

/**
 * 
 * {@link SinkLingqueKnowledgeBaseParameters} extends {@link TeaModel}
 *
 * <p>SinkLingqueKnowledgeBaseParameters</p>
 */
public class SinkLingqueKnowledgeBaseParameters extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AgentKey")
    @com.aliyun.core.annotation.Validation(required = true)
    private String agentKey;

    @com.aliyun.core.annotation.NameInMap("CategoryId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long categoryId;

    @com.aliyun.core.annotation.NameInMap("Config")
    private String config;

    @com.aliyun.core.annotation.NameInMap("EndDate")
    private String endDate;

    @com.aliyun.core.annotation.NameInMap("RoleName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String roleName;

    @com.aliyun.core.annotation.NameInMap("StartDate")
    private String startDate;

    @com.aliyun.core.annotation.NameInMap("TagIds")
    private java.util.List<Long> tagIds;

    private SinkLingqueKnowledgeBaseParameters(Builder builder) {
        this.agentKey = builder.agentKey;
        this.categoryId = builder.categoryId;
        this.config = builder.config;
        this.endDate = builder.endDate;
        this.roleName = builder.roleName;
        this.startDate = builder.startDate;
        this.tagIds = builder.tagIds;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SinkLingqueKnowledgeBaseParameters create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentKey
     */
    public String getAgentKey() {
        return this.agentKey;
    }

    /**
     * @return categoryId
     */
    public Long getCategoryId() {
        return this.categoryId;
    }

    /**
     * @return config
     */
    public String getConfig() {
        return this.config;
    }

    /**
     * @return endDate
     */
    public String getEndDate() {
        return this.endDate;
    }

    /**
     * @return roleName
     */
    public String getRoleName() {
        return this.roleName;
    }

    /**
     * @return startDate
     */
    public String getStartDate() {
        return this.startDate;
    }

    /**
     * @return tagIds
     */
    public java.util.List<Long> getTagIds() {
        return this.tagIds;
    }

    public static final class Builder {
        private String agentKey; 
        private Long categoryId; 
        private String config; 
        private String endDate; 
        private String roleName; 
        private String startDate; 
        private java.util.List<Long> tagIds; 

        private Builder() {
        } 

        private Builder(SinkLingqueKnowledgeBaseParameters model) {
            this.agentKey = model.agentKey;
            this.categoryId = model.categoryId;
            this.config = model.config;
            this.endDate = model.endDate;
            this.roleName = model.roleName;
            this.startDate = model.startDate;
            this.tagIds = model.tagIds;
        } 

        /**
         * <p>The AgentKey of the Chatbot workspace, used to identify the workspace to which the target knowledge base belongs. You must obtain the AgentKey after your account is added to the whitelist by Chatbot. You can view the AgentKey in the Chatbot console.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1a2b3c4d5e6f****</p>
         */
        public Builder agentKey(String agentKey) {
            this.agentKey = agentKey;
            return this;
        }

        /**
         * <p>The category ID of the Chatbot knowledge base. The category must belong to the workspace specified by AgentKey. You can view the category ID in the Chatbot console. If the category ID does not exist or belongs to a different workspace, the Cat.NotFound.CatNotFound error is returned.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567</p>
         */
        public Builder categoryId(Long categoryId) {
            this.categoryId = categoryId;
            return this;
        }

        /**
         * <p>The document parsing and chunking configuration. This is a JSON string that follows the same format as the Config parameter of the Chatbot CreateDoc operation. If this parameter is not specified, the default parsing and chunking policy of Chatbot is used.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder config(String config) {
            this.config = config;
            return this;
        }

        /**
         * <p>The effective end time of the document. The time must be in UTC and in the same format as StartDate. If this parameter is not specified, the effective end time is not set or modified.</p>
         * 
         * <strong>example:</strong>
         * <p>2027-12-14T00:00:00Z</p>
         */
        public Builder endDate(String endDate) {
            this.endDate = endDate;
            return this;
        }

        /**
         * <p>The name of the Resource Access Management (RAM) role that EventBridge is authorized to assume under your account to access the Chatbot knowledge base. You must create the role in the RAM console and set the trusted service to Event Bus.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>AliyunEventBridgeDefaultRole</p>
         */
        public Builder roleName(String roleName) {
            this.roleName = roleName;
            return this;
        }

        /**
         * <p>The effective start time of the document. The time must be in UTC and in the yyyy-MM-dd&quot;T&quot;HH:mm:ss&quot;Z&quot; format. If this parameter is not specified, the effective start time is not set or modified.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-14T00:00:00Z</p>
         */
        public Builder startDate(String startDate) {
            this.startDate = startDate;
            return this;
        }

        /**
         * <p>The list of tag IDs. This parameter follows the same format as the TagIds parameter (List<Long>) of the Chatbot CreateDoc or SyncDoc operation. If a specified tag does not exist, the Gtag.NotFound.Tag error is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>[123,456]</p>
         */
        public Builder tagIds(java.util.List<Long> tagIds) {
            this.tagIds = tagIds;
            return this;
        }

        public SinkLingqueKnowledgeBaseParameters build() {
            return new SinkLingqueKnowledgeBaseParameters(this);
        } 

    } 

}
