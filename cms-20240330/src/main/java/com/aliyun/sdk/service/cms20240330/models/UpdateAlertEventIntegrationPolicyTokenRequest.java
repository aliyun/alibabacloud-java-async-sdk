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
 * {@link UpdateAlertEventIntegrationPolicyTokenRequest} extends {@link RequestModel}
 *
 * <p>UpdateAlertEventIntegrationPolicyTokenRequest</p>
 */
public class UpdateAlertEventIntegrationPolicyTokenRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("alertEventIntegrationPolicyId")
    private String alertEventIntegrationPolicyId;

    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private UpdateAlertEventIntegrationPolicyTokenRequest(Builder builder) {
        super(builder);
        this.alertEventIntegrationPolicyId = builder.alertEventIntegrationPolicyId;
        this.regionId = builder.regionId;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateAlertEventIntegrationPolicyTokenRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return alertEventIntegrationPolicyId
     */
    public String getAlertEventIntegrationPolicyId() {
        return this.alertEventIntegrationPolicyId;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<UpdateAlertEventIntegrationPolicyTokenRequest, Builder> {
        private String alertEventIntegrationPolicyId; 
        private String regionId; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(UpdateAlertEventIntegrationPolicyTokenRequest request) {
            super(request);
            this.alertEventIntegrationPolicyId = request.alertEventIntegrationPolicyId;
            this.regionId = request.regionId;
            this.workspace = request.workspace;
        } 

        /**
         * <p>The integration ID.</p>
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
         * regionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("regionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The workspace name.</p>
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
        public UpdateAlertEventIntegrationPolicyTokenRequest build() {
            return new UpdateAlertEventIntegrationPolicyTokenRequest(this);
        } 

    } 

}
