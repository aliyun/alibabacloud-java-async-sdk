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
 * {@link UpdateAlertEventIntegrationPolicyRequest} extends {@link RequestModel}
 *
 * <p>UpdateAlertEventIntegrationPolicyRequest</p>
 */
public class UpdateAlertEventIntegrationPolicyRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("alertEventIntegrationPolicyId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String alertEventIntegrationPolicyId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    private AlertEventIntegrationPolicyForModify body;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private UpdateAlertEventIntegrationPolicyRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.alertEventIntegrationPolicyId = builder.alertEventIntegrationPolicyId;
        this.body = builder.body;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateAlertEventIntegrationPolicyRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return alertEventIntegrationPolicyId
     */
    public String getAlertEventIntegrationPolicyId() {
        return this.alertEventIntegrationPolicyId;
    }

    /**
     * @return body
     */
    public AlertEventIntegrationPolicyForModify getBody() {
        return this.body;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<UpdateAlertEventIntegrationPolicyRequest, Builder> {
        private String regionId; 
        private String alertEventIntegrationPolicyId; 
        private AlertEventIntegrationPolicyForModify body; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(UpdateAlertEventIntegrationPolicyRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.alertEventIntegrationPolicyId = request.alertEventIntegrationPolicyId;
            this.body = request.body;
            this.workspace = request.workspace;
        } 

        /**
         * regionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("regionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The ID of the integration.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>123123123123</p>
         */
        public Builder alertEventIntegrationPolicyId(String alertEventIntegrationPolicyId) {
            this.putPathParameter("alertEventIntegrationPolicyId", alertEventIntegrationPolicyId);
            this.alertEventIntegrationPolicyId = alertEventIntegrationPolicyId;
            return this;
        }

        /**
         * <p>The request body.</p>
         */
        public Builder body(AlertEventIntegrationPolicyForModify body) {
            this.putBodyParameter("body", body);
            this.body = body;
            return this;
        }

        /**
         * <p>The name of the workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>workspace-test</p>
         */
        public Builder workspace(String workspace) {
            this.putQueryParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public UpdateAlertEventIntegrationPolicyRequest build() {
            return new UpdateAlertEventIntegrationPolicyRequest(this);
        } 

    } 

}
