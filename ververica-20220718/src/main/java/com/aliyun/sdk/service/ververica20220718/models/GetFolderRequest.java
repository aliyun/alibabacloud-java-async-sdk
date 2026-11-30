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
 * {@link GetFolderRequest} extends {@link RequestModel}
 *
 * <p>GetFolderRequest</p>
 */
public class GetFolderRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("namespace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String namespace;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("folderId")
    private String folderId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("rootType")
    private String rootType;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    private GetFolderRequest(Builder builder) {
        super(builder);
        this.namespace = builder.namespace;
        this.folderId = builder.folderId;
        this.rootType = builder.rootType;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetFolderRequest create() {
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
     * @return folderId
     */
    public String getFolderId() {
        return this.folderId;
    }

    /**
     * @return rootType
     */
    public String getRootType() {
        return this.rootType;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<GetFolderRequest, Builder> {
        private String namespace; 
        private String folderId; 
        private String rootType; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(GetFolderRequest request) {
            super(request);
            this.namespace = request.namespace;
            this.folderId = request.folderId;
            this.rootType = request.rootType;
            this.workspace = request.workspace;
        } 

        /**
         * <p>The name of the project workspace.</p>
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
         * <p>The folder ID. If this parameter is left empty, the root folder is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>89097</p>
         */
        public Builder folderId(String folderId) {
            this.putQueryParameter("folderId", folderId);
            this.folderId = folderId;
            return this;
        }

        /**
         * <p>The folder type.</p>
         * 
         * <strong>example:</strong>
         * <p>DEVELOPMENT</p>
         */
        public Builder rootType(String rootType) {
            this.putQueryParameter("rootType", rootType);
            this.rootType = rootType;
            return this;
        }

        /**
         * <p>The workspace ID. You can view the ID by clicking <strong>More</strong> &gt; <strong>Workspace Details</strong> for the target workspace in the Realtime Compute console, or call the ListEditableNamespace operation to query project workspaces where you have edit permissions. The returned parameter is WorkspaceId.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>a14bda1c4a****</p>
         */
        public Builder workspace(String workspace) {
            this.putHeaderParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public GetFolderRequest build() {
            return new GetFolderRequest(this);
        } 

    } 

}
