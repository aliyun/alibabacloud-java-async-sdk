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
 * {@link SinkAgentMQKnowledgeBaseParameters} extends {@link TeaModel}
 *
 * <p>SinkAgentMQKnowledgeBaseParameters</p>
 */
public class SinkAgentMQKnowledgeBaseParameters extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Catalog")
    @com.aliyun.core.annotation.Validation(required = true)
    private String catalog;

    @com.aliyun.core.annotation.NameInMap("KnowledgeBaseId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String knowledgeBaseId;

    @com.aliyun.core.annotation.NameInMap("KnowledgeBaseName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String knowledgeBaseName;

    @com.aliyun.core.annotation.NameInMap("Namespace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String namespace;

    @com.aliyun.core.annotation.NameInMap("RoleName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String roleName;

    private SinkAgentMQKnowledgeBaseParameters(Builder builder) {
        this.catalog = builder.catalog;
        this.knowledgeBaseId = builder.knowledgeBaseId;
        this.knowledgeBaseName = builder.knowledgeBaseName;
        this.namespace = builder.namespace;
        this.roleName = builder.roleName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SinkAgentMQKnowledgeBaseParameters create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return catalog
     */
    public String getCatalog() {
        return this.catalog;
    }

    /**
     * @return knowledgeBaseId
     */
    public String getKnowledgeBaseId() {
        return this.knowledgeBaseId;
    }

    /**
     * @return knowledgeBaseName
     */
    public String getKnowledgeBaseName() {
        return this.knowledgeBaseName;
    }

    /**
     * @return namespace
     */
    public String getNamespace() {
        return this.namespace;
    }

    /**
     * @return roleName
     */
    public String getRoleName() {
        return this.roleName;
    }

    public static final class Builder {
        private String catalog; 
        private String knowledgeBaseId; 
        private String knowledgeBaseName; 
        private String namespace; 
        private String roleName; 

        private Builder() {
        } 

        private Builder(SinkAgentMQKnowledgeBaseParameters model) {
            this.catalog = model.catalog;
            this.knowledgeBaseId = model.knowledgeBaseId;
            this.knowledgeBaseName = model.knowledgeBaseName;
            this.namespace = model.namespace;
            this.roleName = model.roleName;
        } 

        /**
         * <p>The AgentMQ data catalog to which the destination knowledge base belongs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>my_catalog</p>
         */
        public Builder catalog(String catalog) {
            this.catalog = catalog;
            return this;
        }

        /**
         * <p>The knowledge base ID returned by AgentMQ, which must correspond to the specified catalog, namespace, and knowledge base name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>kb-0123456789abcdef</p>
         */
        public Builder knowledgeBaseId(String knowledgeBaseId) {
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }

        /**
         * <p>The name of the AgentMQ knowledge base in the specified namespace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>my-knowledge-base</p>
         */
        public Builder knowledgeBaseName(String knowledgeBaseName) {
            this.knowledgeBaseName = knowledgeBaseName;
            return this;
        }

        /**
         * <p>The namespace to which the destination knowledge base belongs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>my_namespace</p>
         */
        public Builder namespace(String namespace) {
            this.namespace = namespace;
            return this;
        }

        /**
         * <p>The name of the RAM role that authorizes EventBridge to write to the destination knowledge base.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>EventBridgeInvokeAgentMQRole</p>
         */
        public Builder roleName(String roleName) {
            this.roleName = roleName;
            return this;
        }

        public SinkAgentMQKnowledgeBaseParameters build() {
            return new SinkAgentMQKnowledgeBaseParameters(this);
        } 

    } 

}
