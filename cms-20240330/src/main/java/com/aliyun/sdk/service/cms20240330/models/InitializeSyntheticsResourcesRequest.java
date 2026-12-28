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
 * {@link InitializeSyntheticsResourcesRequest} extends {@link RequestModel}
 *
 * <p>InitializeSyntheticsResourcesRequest</p>
 */
public class InitializeSyntheticsResourcesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspaceRegion")
    private String workspaceRegion;

    private InitializeSyntheticsResourcesRequest(Builder builder) {
        super(builder);
        this.workspace = builder.workspace;
        this.workspaceRegion = builder.workspaceRegion;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static InitializeSyntheticsResourcesRequest create() {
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
     * @return workspaceRegion
     */
    public String getWorkspaceRegion() {
        return this.workspaceRegion;
    }

    public static final class Builder extends Request.Builder<InitializeSyntheticsResourcesRequest, Builder> {
        private String workspace; 
        private String workspaceRegion; 

        private Builder() {
            super();
        } 

        private Builder(InitializeSyntheticsResourcesRequest request) {
            super(request);
            this.workspace = request.workspace;
            this.workspaceRegion = request.workspaceRegion;
        } 

        /**
         * <p>The name of the CloudMonitor 2.0 workspace where you want to initialize the synthetic monitoring resources.</p>
         * 
         * <strong>example:</strong>
         * <p>synthetics-demo-workspace</p>
         */
        public Builder workspace(String workspace) {
            this.putQueryParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        /**
         * <p>The ID of the Alibaba Cloud region where the destination workspace resides.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder workspaceRegion(String workspaceRegion) {
            this.putQueryParameter("workspaceRegion", workspaceRegion);
            this.workspaceRegion = workspaceRegion;
            return this;
        }

        @Override
        public InitializeSyntheticsResourcesRequest build() {
            return new InitializeSyntheticsResourcesRequest(this);
        } 

    } 

}
