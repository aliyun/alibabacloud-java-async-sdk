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
 * {@link DeleteEntityPortraitRequest} extends {@link RequestModel}
 *
 * <p>DeleteEntityPortraitRequest</p>
 */
public class DeleteEntityPortraitRequest extends Request {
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

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("dimension")
    @com.aliyun.core.annotation.Validation(required = true)
    private String dimension;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("docSlug")
    @com.aliyun.core.annotation.Validation(required = true)
    private String docSlug;

    private DeleteEntityPortraitRequest(Builder builder) {
        super(builder);
        this.workspace = builder.workspace;
        this.entityType = builder.entityType;
        this.entityId = builder.entityId;
        this.dimension = builder.dimension;
        this.docSlug = builder.docSlug;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteEntityPortraitRequest create() {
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
     * @return docSlug
     */
    public String getDocSlug() {
        return this.docSlug;
    }

    public static final class Builder extends Request.Builder<DeleteEntityPortraitRequest, Builder> {
        private String workspace; 
        private String entityType; 
        private String entityId; 
        private String dimension; 
        private String docSlug; 

        private Builder() {
            super();
        } 

        private Builder(DeleteEntityPortraitRequest request) {
            super(request);
            this.workspace = request.workspace;
            this.entityType = request.entityType;
            this.entityId = request.entityId;
            this.dimension = request.dimension;
            this.docSlug = request.docSlug;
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
         * <p>The entity identifier.</p>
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
         * <p>The cognitive dimension identifier. Valid values: user_input, infrastructure, compute, workload, delivery, dependency, security, resilience, and observability.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>infrastructure</p>
         */
        public Builder dimension(String dimension) {
            this.putPathParameter("dimension", dimension);
            this.dimension = dimension;
            return this;
        }

        /**
         * <p>The stable name of the architecture document within the dimension.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-plan</p>
         */
        public Builder docSlug(String docSlug) {
            this.putPathParameter("docSlug", docSlug);
            this.docSlug = docSlug;
            return this;
        }

        @Override
        public DeleteEntityPortraitRequest build() {
            return new DeleteEntityPortraitRequest(this);
        } 

    } 

}
