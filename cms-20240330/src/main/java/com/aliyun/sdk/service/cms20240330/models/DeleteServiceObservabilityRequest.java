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
 * {@link DeleteServiceObservabilityRequest} extends {@link RequestModel}
 *
 * <p>DeleteServiceObservabilityRequest</p>
 */
public class DeleteServiceObservabilityRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("type")
    @com.aliyun.core.annotation.Validation(required = true)
    private String type;

    private DeleteServiceObservabilityRequest(Builder builder) {
        super(builder);
        this.workspace = builder.workspace;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteServiceObservabilityRequest create() {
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
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder extends Request.Builder<DeleteServiceObservabilityRequest, Builder> {
        private String workspace; 
        private String type; 

        private Builder() {
            super();
        } 

        private Builder(DeleteServiceObservabilityRequest request) {
            super(request);
            this.workspace = request.workspace;
            this.type = request.type;
        } 

        /**
         * <p>The name of the workspace to which the application observability instance to be deleted belongs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>default-cms-1234567890123456-cn-beijing</p>
         */
        public Builder workspace(String workspace) {
            this.putPathParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        /**
         * <p>The type of the application observability instance to be deleted. <code>apm</code> indicates Application Monitoring, and <code>rum</code> indicates Real User Monitoring. If <code>xtrace</code> is specified, it is processed as <code>apm</code>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>apm</p>
         */
        public Builder type(String type) {
            this.putPathParameter("type", type);
            this.type = type;
            return this;
        }

        @Override
        public DeleteServiceObservabilityRequest build() {
            return new DeleteServiceObservabilityRequest(this);
        } 

    } 

}
