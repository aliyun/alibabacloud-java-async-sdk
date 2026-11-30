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
 * {@link CreateUdfArtifactRequest} extends {@link RequestModel}
 *
 * <p>CreateUdfArtifactRequest</p>
 */
public class CreateUdfArtifactRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("namespace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String namespace;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    @com.aliyun.core.annotation.Validation(required = true)
    private UdfArtifact body;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    private CreateUdfArtifactRequest(Builder builder) {
        super(builder);
        this.namespace = builder.namespace;
        this.body = builder.body;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateUdfArtifactRequest create() {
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
     * @return body
     */
    public UdfArtifact getBody() {
        return this.body;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<CreateUdfArtifactRequest, Builder> {
        private String namespace; 
        private UdfArtifact body; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(CreateUdfArtifactRequest request) {
            super(request);
            this.namespace = request.namespace;
            this.body = request.body;
            this.workspace = request.workspace;
        } 

        /**
         * <p>The project name. The default value is Workspace name-default (or Workspace name-default-ha for cross-zone workspaces). You can also choose More &gt; Add Project in the Actions column of the target workspace in the Realtime Compute for Apache Flink console to add a project, or call the ListEditableNamespace operation to query the projects on which you have edit permissions (the returned Namespace).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>u-gs3rgla9-default</p>
         */
        public Builder namespace(String namespace) {
            this.putPathParameter("namespace", namespace);
            this.namespace = namespace;
            return this;
        }

        /**
         * <p>The custom function resource file.</p>
         * <p>This parameter is required.</p>
         */
        public Builder body(UdfArtifact body) {
            this.putBodyParameter("body", body);
            this.body = body;
            return this;
        }

        /**
         * <p>The workspace ID. You can view the ID by choosing More &gt; Workspace Details for the target workspace in the Realtime Compute for Apache Flink console, or call the ListEditableNamespace operation to query the projects on which you have edit permissions (the returned WorkspaceId).</p>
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
        public CreateUdfArtifactRequest build() {
            return new CreateUdfArtifactRequest(this);
        } 

    } 

}
