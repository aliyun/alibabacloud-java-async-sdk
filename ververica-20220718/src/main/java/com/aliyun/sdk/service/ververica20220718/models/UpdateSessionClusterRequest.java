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
 * {@link UpdateSessionClusterRequest} extends {@link RequestModel}
 *
 * <p>UpdateSessionClusterRequest</p>
 */
public class UpdateSessionClusterRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("namespace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String namespace;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("sessionClusterName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sessionClusterName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    private SessionCluster body;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    private UpdateSessionClusterRequest(Builder builder) {
        super(builder);
        this.namespace = builder.namespace;
        this.sessionClusterName = builder.sessionClusterName;
        this.body = builder.body;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateSessionClusterRequest create() {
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
     * @return sessionClusterName
     */
    public String getSessionClusterName() {
        return this.sessionClusterName;
    }

    /**
     * @return body
     */
    public SessionCluster getBody() {
        return this.body;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<UpdateSessionClusterRequest, Builder> {
        private String namespace; 
        private String sessionClusterName; 
        private SessionCluster body; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(UpdateSessionClusterRequest request) {
            super(request);
            this.namespace = request.namespace;
            this.sessionClusterName = request.sessionClusterName;
            this.body = request.body;
            this.workspace = request.workspace;
        } 

        /**
         * <p>The namespace name.</p>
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
         * <p>The name of the session cluster.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test-session</p>
         */
        public Builder sessionClusterName(String sessionClusterName) {
            this.putPathParameter("sessionClusterName", sessionClusterName);
            this.sessionClusterName = sessionClusterName;
            return this;
        }

        /**
         * <p>The data structure representing the session cluster to be updated.</p>
         */
        public Builder body(SessionCluster body) {
            this.putBodyParameter("body", body);
            this.body = body;
            return this;
        }

        /**
         * <p>The workspace ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>710d6a64d8c34d</p>
         */
        public Builder workspace(String workspace) {
            this.putHeaderParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public UpdateSessionClusterRequest build() {
            return new UpdateSessionClusterRequest(this);
        } 

    } 

}
