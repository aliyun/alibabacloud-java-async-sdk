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
 * {@link DeleteManagedCollectorRequest} extends {@link RequestModel}
 *
 * <p>DeleteManagedCollectorRequest</p>
 */
public class DeleteManagedCollectorRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("collectorId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String collectorId;

    private DeleteManagedCollectorRequest(Builder builder) {
        super(builder);
        this.workspace = builder.workspace;
        this.collectorId = builder.collectorId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteManagedCollectorRequest create() {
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
     * @return collectorId
     */
    public String getCollectorId() {
        return this.collectorId;
    }

    public static final class Builder extends Request.Builder<DeleteManagedCollectorRequest, Builder> {
        private String workspace; 
        private String collectorId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteManagedCollectorRequest request) {
            super(request);
            this.workspace = request.workspace;
            this.collectorId = request.collectorId;
        } 

        /**
         * <p>The name of the workspace. The workspace must exist in the current account and the requested region. Set this parameter to default for the default workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        public Builder workspace(String workspace) {
            this.putPathParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        /**
         * <p>The instance identity of the managed Collector. This value is returned by the create operation. Use the same instance identity for query, update, and delete operations.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>mc-0123456789abcdef0123456789abcdef</p>
         */
        public Builder collectorId(String collectorId) {
            this.putPathParameter("collectorId", collectorId);
            this.collectorId = collectorId;
            return this;
        }

        @Override
        public DeleteManagedCollectorRequest build() {
            return new DeleteManagedCollectorRequest(this);
        } 

    } 

}
