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
 * {@link ResolveGitConflictAsyncRequest} extends {@link RequestModel}
 *
 * <p>ResolveGitConflictAsyncRequest</p>
 */
public class ResolveGitConflictAsyncRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("namespace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String namespace;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("conflicts")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<Conflict> conflicts;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("latestCommitId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String latestCommitId;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    private ResolveGitConflictAsyncRequest(Builder builder) {
        super(builder);
        this.namespace = builder.namespace;
        this.conflicts = builder.conflicts;
        this.latestCommitId = builder.latestCommitId;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ResolveGitConflictAsyncRequest create() {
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
     * @return conflicts
     */
    public java.util.List<Conflict> getConflicts() {
        return this.conflicts;
    }

    /**
     * @return latestCommitId
     */
    public String getLatestCommitId() {
        return this.latestCommitId;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<ResolveGitConflictAsyncRequest, Builder> {
        private String namespace; 
        private java.util.List<Conflict> conflicts; 
        private String latestCommitId; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(ResolveGitConflictAsyncRequest request) {
            super(request);
            this.namespace = request.namespace;
            this.conflicts = request.conflicts;
            this.latestCommitId = request.latestCommitId;
            this.workspace = request.workspace;
        } 

        /**
         * <p>The name of the namespace.</p>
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
         * <p>The list of conflicting files. The list must include the resolved file content.</p>
         * <p>This parameter is required.</p>
         */
        public Builder conflicts(java.util.List<Conflict> conflicts) {
            this.putBodyParameter("conflicts", conflicts);
            this.conflicts = conflicts;
            return this;
        }

        /**
         * <p>The latest commit ID returned in the pull result.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>a1b2c3d4e5f6a7b8c9d0e1f2a3b4c5d6e7f8****</p>
         */
        public Builder latestCommitId(String latestCommitId) {
            this.putBodyParameter("latestCommitId", latestCommitId);
            this.latestCommitId = latestCommitId;
            return this;
        }

        /**
         * <p>The workspace ID.</p>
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
        public ResolveGitConflictAsyncRequest build() {
            return new ResolveGitConflictAsyncRequest(this);
        } 

    } 

}
