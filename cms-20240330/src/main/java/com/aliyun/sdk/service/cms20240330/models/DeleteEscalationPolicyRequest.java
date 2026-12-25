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
 * {@link DeleteEscalationPolicyRequest} extends {@link RequestModel}
 *
 * <p>DeleteEscalationPolicyRequest</p>
 */
public class DeleteEscalationPolicyRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("uuid")
    @com.aliyun.core.annotation.Validation(required = true)
    private String uuid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private DeleteEscalationPolicyRequest(Builder builder) {
        super(builder);
        this.uuid = builder.uuid;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteEscalationPolicyRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return uuid
     */
    public String getUuid() {
        return this.uuid;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<DeleteEscalationPolicyRequest, Builder> {
        private String uuid; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(DeleteEscalationPolicyRequest request) {
            super(request);
            this.uuid = request.uuid;
            this.workspace = request.workspace;
        } 

        /**
         * <p>The ID of the escalation policy to delete. Specify the <code>uuid</code> returned when the policy was created.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>e317cd2170444fb187523ae50a9a690c</p>
         */
        public Builder uuid(String uuid) {
            this.putPathParameter("uuid", uuid);
            this.uuid = uuid;
            return this;
        }

        /**
         * <p>The name of the workspace that contains the escalation policy to delete.</p>
         * 
         * <strong>example:</strong>
         * <p>workspace</p>
         */
        public Builder workspace(String workspace) {
            this.putQueryParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public DeleteEscalationPolicyRequest build() {
            return new DeleteEscalationPolicyRequest(this);
        } 

    } 

}
