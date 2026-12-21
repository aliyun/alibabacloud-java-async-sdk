// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link ReflectEntityPortraitRequest} extends {@link RequestModel}
 *
 * <p>ReflectEntityPortraitRequest</p>
 */
public class ReflectEntityPortraitRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("entityType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String entityType;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("entityId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String entityId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("dimension")
    private String dimension;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("maxTokens")
    @com.aliyun.core.annotation.Validation(maximum = 8192, minimum = 256)
    private Integer maxTokens;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("question")
    @com.aliyun.core.annotation.Validation(required = true)
    private String question;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("responseSchema")
    private java.util.Map<String, ?> responseSchema;

    private ReflectEntityPortraitRequest(Builder builder) {
        super(builder);
        this.workspace = builder.workspace;
        this.entityType = builder.entityType;
        this.entityId = builder.entityId;
        this.dimension = builder.dimension;
        this.maxTokens = builder.maxTokens;
        this.question = builder.question;
        this.responseSchema = builder.responseSchema;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ReflectEntityPortraitRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    /**
     * @return entityType
     */
    public String getEntityType() {
        return this.entityType;
    }

    /**
     * @return entityId
     */
    public String getEntityId() {
        return this.entityId;
    }

    /**
     * @return dimension
     */
    public String getDimension() {
        return this.dimension;
    }

    /**
     * @return maxTokens
     */
    public Integer getMaxTokens() {
        return this.maxTokens;
    }

    /**
     * @return question
     */
    public String getQuestion() {
        return this.question;
    }

    /**
     * @return responseSchema
     */
    public java.util.Map<String, ?> getResponseSchema() {
        return this.responseSchema;
    }

    public static final class Builder extends Request.Builder<ReflectEntityPortraitRequest, Builder> {
        private String workspace; 
        private String entityType; 
        private String entityId; 
        private String dimension; 
        private Integer maxTokens; 
        private String question; 
        private java.util.Map<String, ?> responseSchema; 

        private Builder() {
            super();
        } 

        private Builder(ReflectEntityPortraitRequest request) {
            super(request);
            this.workspace = request.workspace;
            this.entityType = request.entityType;
            this.entityId = request.entityId;
            this.dimension = request.dimension;
            this.maxTokens = request.maxTokens;
            this.question = request.question;
            this.responseSchema = request.responseSchema;
        } 

        /**
         * <p>The workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>prod-cn-beijing</p>
         */
        public Builder workspace(String workspace) {
            this.putPathParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        /**
         * <p>The entity type.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>acs.ack.cluster</p>
         */
        public Builder entityType(String entityType) {
            this.putPathParameter("entityType", entityType);
            this.entityType = entityType;
            return this;
        }

        /**
         * <p>The entity ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>c1a2b3c4d5e6f7890</p>
         */
        public Builder entityId(String entityId) {
            this.putPathParameter("entityId", entityId);
            this.entityId = entityId;
            return this;
        }

        /**
         * <p>Specifies the cognitive dimension for inference. Only one dimension can be specified. Valid values: user_input, infrastructure, compute, workload, delivery, dependency, security, resilience, and observability.</p>
         * 
         * <strong>example:</strong>
         * <p>infrastructure</p>
         */
        public Builder dimension(String dimension) {
            this.putBodyParameter("dimension", dimension);
            this.dimension = dimension;
            return this;
        }

        /**
         * <p>The maximum number of tokens for the answer. Default value: 3000.</p>
         * 
         * <strong>example:</strong>
         * <p>3000</p>
         */
        public Builder maxTokens(Integer maxTokens) {
            this.putBodyParameter("maxTokens", maxTokens);
            this.maxTokens = maxTokens;
            return this;
        }

        /**
         * <p>The question for inference.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>What is the auto scaling policy for the node pool of this cluster?</p>
         */
        public Builder question(String question) {
            this.putBodyParameter("question", question);
            this.question = question;
            return this;
        }

        /**
         * <p>The JSON Schema that the answer is required to conform to.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;type&quot;:&quot;object&quot;,&quot;properties&quot;:{&quot;summary&quot;:{&quot;type&quot;:&quot;string&quot;}}}</p>
         */
        public Builder responseSchema(java.util.Map<String, ?> responseSchema) {
            this.putBodyParameter("responseSchema", responseSchema);
            this.responseSchema = responseSchema;
            return this;
        }

        @Override
        public ReflectEntityPortraitRequest build() {
            return new ReflectEntityPortraitRequest(this);
        } 

    } 

}
