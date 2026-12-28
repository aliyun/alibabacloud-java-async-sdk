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
 * {@link UpdateEscalationPolicyRequest} extends {@link RequestModel}
 *
 * <p>UpdateEscalationPolicyRequest</p>
 */
public class UpdateEscalationPolicyRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("uuid")
    @com.aliyun.core.annotation.Validation(required = true)
    private String uuid;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    private IncidentEscalationPolicyForModify body;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    private UpdateEscalationPolicyRequest(Builder builder) {
        super(builder);
        this.uuid = builder.uuid;
        this.body = builder.body;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateEscalationPolicyRequest create() {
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
     * @return body
     */
    public IncidentEscalationPolicyForModify getBody() {
        return this.body;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<UpdateEscalationPolicyRequest, Builder> {
        private String uuid; 
        private IncidentEscalationPolicyForModify body; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(UpdateEscalationPolicyRequest request) {
            super(request);
            this.uuid = request.uuid;
            this.body = request.body;
            this.workspace = request.workspace;
        } 

        /**
         * <p>The ID of the incident escalation policy to be updated in the specified workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>7db18a2c4e59473ea15c9b678203df40</p>
         */
        public Builder uuid(String uuid) {
            this.putPathParameter("uuid", uuid);
            this.uuid = uuid;
            return this;
        }

        /**
         * <p>The update configuration for the incident escalation policy. For field definitions, see <code>IncidentEscalationPolicyForModify</code>.</p>
         */
        public Builder body(IncidentEscalationPolicyForModify body) {
            this.putBodyParameter("body", body);
            this.body = body;
            return this;
        }

        /**
         * <p>The name of the workspace to which the incident escalation policy to be updated belongs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>default-cms-1234567890123456-cn-hangzhou</p>
         */
        public Builder workspace(String workspace) {
            this.putQueryParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public UpdateEscalationPolicyRequest build() {
            return new UpdateEscalationPolicyRequest(this);
        } 

    } 

}
