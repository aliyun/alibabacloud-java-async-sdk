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
 * {@link EditableNamespace} extends {@link TeaModel}
 *
 * <p>EditableNamespace</p>
 */
public class EditableNamespace extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Namespace")
    private String namespace;

    @com.aliyun.core.annotation.NameInMap("Role")
    private String role;

    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    private String workspaceId;

    private EditableNamespace(Builder builder) {
        this.namespace = builder.namespace;
        this.role = builder.role;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static EditableNamespace create() {
        return builder().build();
    }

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
     * @return role
     */
    public String getRole() {
        return this.role;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder {
        private String namespace; 
        private String role; 
        private String workspaceId; 

        private Builder() {
        } 

        private Builder(EditableNamespace model) {
            this.namespace = model.namespace;
            this.role = model.role;
            this.workspaceId = model.workspaceId;
        } 

        /**
         * <p>The project name.</p>
         * 
         * <strong>example:</strong>
         * <p>test-flink-bigdata-default</p>
         */
        public Builder namespace(String namespace) {
            this.namespace = namespace;
            return this;
        }

        /**
         * <p>The user role.</p>
         * 
         * <strong>example:</strong>
         * <p>EDITOR</p>
         */
        public Builder role(String role) {
            this.role = role;
            return this;
        }

        /**
         * <p>The workspace ID.</p>
         * 
         * <strong>example:</strong>
         * <p>710d6a64d8****</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }

        public EditableNamespace build() {
            return new EditableNamespace(this);
        } 

    } 

}
