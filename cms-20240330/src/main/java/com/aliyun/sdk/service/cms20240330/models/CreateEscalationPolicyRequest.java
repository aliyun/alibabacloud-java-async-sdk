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
 * {@link CreateEscalationPolicyRequest} extends {@link RequestModel}
 *
 * <p>CreateEscalationPolicyRequest</p>
 */
public class CreateEscalationPolicyRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    private IncidentEscalationPolicyForModify body;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    private CreateEscalationPolicyRequest(Builder builder) {
        super(builder);
        this.body = builder.body;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateEscalationPolicyRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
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

    public static final class Builder extends Request.Builder<CreateEscalationPolicyRequest, Builder> {
        private IncidentEscalationPolicyForModify body; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(CreateEscalationPolicyRequest request) {
            super(request);
            this.body = request.body;
            this.workspace = request.workspace;
        } 

        /**
         * <p>The configuration of the escalation policy, passed as a JSON object that contains the policy name and a list of escalation stages.</p>
         */
        public Builder body(IncidentEscalationPolicyForModify body) {
            this.putBodyParameter("body", body);
            this.body = body;
            return this;
        }

        /**
         * <p>The name of the CloudMonitor workspace where the escalation policy is to be created. The workspace must belong to the current account.</p>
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
        public CreateEscalationPolicyRequest build() {
            return new CreateEscalationPolicyRequest(this);
        } 

    } 

}
