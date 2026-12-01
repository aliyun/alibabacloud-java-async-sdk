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
 * {@link GetEntityPortraitRequest} extends {@link RequestModel}
 *
 * <p>GetEntityPortraitRequest</p>
 */
public class GetEntityPortraitRequest extends Request {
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

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("dims")
    private String dims;

    private GetEntityPortraitRequest(Builder builder) {
        super(builder);
        this.workspace = builder.workspace;
        this.entityType = builder.entityType;
        this.entityId = builder.entityId;
        this.dims = builder.dims;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetEntityPortraitRequest create() {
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
     * @return dims
     */
    public String getDims() {
        return this.dims;
    }

    public static final class Builder extends Request.Builder<GetEntityPortraitRequest, Builder> {
        private String workspace; 
        private String entityType; 
        private String entityId; 
        private String dims; 

        private Builder() {
            super();
        } 

        private Builder(GetEntityPortraitRequest request) {
            super(request);
            this.workspace = request.workspace;
            this.entityType = request.entityType;
            this.entityId = request.entityId;
            this.dims = request.dims;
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
         * <p>The entity type. Valid values: acs.ack.cluster and k8s.cluster.</p>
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
         * <p>The comma-separated cognitive dimension identifiers. If you do not specify this parameter, all dimensions are returned. Valid values:</p>
         * <ul>
         * <li>user_input: user input, facts provided by the user that serve as the foundation for other dimensions</li>
         * <li>infrastructure: infrastructure and runtime foundation</li>
         * <li>compute: computing power supply and elasticity</li>
         * <li>workload: applications and workloads</li>
         * <li>delivery: CI/CD and changes</li>
         * <li>dependency: external dependencies</li>
         * <li>security: security, identity, and compliance</li>
         * <li>resilience: resilience, backup and recovery</li>
         * <li>observability: observability overwrite and diagnostics capabilities
         * Currently, acs.ack.cluster and k8s.cluster use the same set of dimensions.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>infrastructure,workload</p>
         */
        public Builder dims(String dims) {
            this.putQueryParameter("dims", dims);
            this.dims = dims;
            return this;
        }

        @Override
        public GetEntityPortraitRequest build() {
            return new GetEntityPortraitRequest(this);
        } 

    } 

}
