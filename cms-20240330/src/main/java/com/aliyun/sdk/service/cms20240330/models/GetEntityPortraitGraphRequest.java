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
 * {@link GetEntityPortraitGraphRequest} extends {@link RequestModel}
 *
 * <p>GetEntityPortraitGraphRequest</p>
 */
public class GetEntityPortraitGraphRequest extends Request {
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
    @com.aliyun.core.annotation.NameInMap("dimension")
    private String dimension;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("factType")
    private String factType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("limit")
    @com.aliyun.core.annotation.Validation(maximum = 1000, minimum = 1)
    private Integer limit;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("q")
    private String q;

    private GetEntityPortraitGraphRequest(Builder builder) {
        super(builder);
        this.workspace = builder.workspace;
        this.entityType = builder.entityType;
        this.entityId = builder.entityId;
        this.dimension = builder.dimension;
        this.factType = builder.factType;
        this.limit = builder.limit;
        this.q = builder.q;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetEntityPortraitGraphRequest create() {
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
     * @return factType
     */
    public String getFactType() {
        return this.factType;
    }

    /**
     * @return limit
     */
    public Integer getLimit() {
        return this.limit;
    }

    /**
     * @return q
     */
    public String getQ() {
        return this.q;
    }

    public static final class Builder extends Request.Builder<GetEntityPortraitGraphRequest, Builder> {
        private String workspace; 
        private String entityType; 
        private String entityId; 
        private String dimension; 
        private String factType; 
        private Integer limit; 
        private String q; 

        private Builder() {
            super();
        } 

        private Builder(GetEntityPortraitGraphRequest request) {
            super(request);
            this.workspace = request.workspace;
            this.entityType = request.entityType;
            this.entityId = request.entityId;
            this.dimension = request.dimension;
            this.factType = request.factType;
            this.limit = request.limit;
            this.q = request.q;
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
         * <p>Returns only facts within a single cognitive dimension. Valid values: user_input, infrastructure, compute, workload, delivery, dependency, security, resilience, and observability.</p>
         * 
         * <strong>example:</strong>
         * <p>infrastructure</p>
         */
        public Builder dimension(String dimension) {
            this.putQueryParameter("dimension", dimension);
            this.dimension = dimension;
            return this;
        }

        /**
         * <p>The fact type. Valid values: world, experience, and observation.</p>
         * 
         * <strong>example:</strong>
         * <p>world</p>
         */
        public Builder factType(String factType) {
            this.putQueryParameter("factType", factType);
            this.factType = factType;
            return this;
        }

        /**
         * <p>The maximum number of fact nodes to return. Default value: 1000. Maximum value: 1000. Edges exist only between the returned nodes. Pagination by using offset is not supported.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        public Builder limit(Integer limit) {
            this.putQueryParameter("limit", limit);
            this.limit = limit;
            return this;
        }

        /**
         * <p>Filters the results by fact text.</p>
         * 
         * <strong>example:</strong>
         * <p>Node pool</p>
         */
        public Builder q(String q) {
            this.putQueryParameter("q", q);
            this.q = q;
            return this;
        }

        @Override
        public GetEntityPortraitGraphRequest build() {
            return new GetEntityPortraitGraphRequest(this);
        } 

    } 

}
