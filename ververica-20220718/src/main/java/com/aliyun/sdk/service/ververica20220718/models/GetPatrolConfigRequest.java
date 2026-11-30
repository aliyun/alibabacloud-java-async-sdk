// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ververica20220718.models;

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
 * {@link GetPatrolConfigRequest} extends {@link RequestModel}
 *
 * <p>GetPatrolConfigRequest</p>
 */
public class GetPatrolConfigRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("namespace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String namespace;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    private GetPatrolConfigRequest(Builder builder) {
        super(builder);
        this.namespace = builder.namespace;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetPatrolConfigRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return namespace
     */
    public String getNamespace() {
        return this.namespace;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<GetPatrolConfigRequest, Builder> {
        private String namespace; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(GetPatrolConfigRequest request) {
            super(request);
            this.namespace = request.namespace;
            this.workspace = request.workspace;
        } 

        /**
         * <p>The project name. The default value is &quot;Workspace name-default&quot; (&quot;Workspace name-default-ha&quot; for cross-zone workspaces). You can also choose <strong>More</strong> &gt; <strong>Add Project</strong> in the Actions column of the target workspace in the Realtime Compute for Apache Flink console to add a project, or call the ListEditableNamespace operation to query the projects that you have permissions to edit. The Namespace parameter is returned.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>default-namespace</p>
         */
        public Builder namespace(String namespace) {
            this.putPathParameter("namespace", namespace);
            this.namespace = namespace;
            return this;
        }

        /**
         * <p>The workspace ID. You can view the ID by choosing <strong>More</strong> &gt; <strong>Workspace Details</strong> for the target workspace in the Realtime Compute for Apache Flink console, or call the ListEditableNamespace operation to query the projects that you have permissions to edit. The WorkspaceId parameter is returned.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>a14bd5d90a****</p>
         */
        public Builder workspace(String workspace) {
            this.putHeaderParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public GetPatrolConfigRequest build() {
            return new GetPatrolConfigRequest(this);
        } 

    } 

}
