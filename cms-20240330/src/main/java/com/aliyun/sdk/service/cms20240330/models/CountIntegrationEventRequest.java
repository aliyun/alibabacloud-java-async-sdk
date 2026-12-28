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
 * {@link CountIntegrationEventRequest} extends {@link RequestModel}
 *
 * <p>CountIntegrationEventRequest</p>
 */
public class CountIntegrationEventRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("alertEventIntegrationPolicyId")
    private String alertEventIntegrationPolicyId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private CountIntegrationEventRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.alertEventIntegrationPolicyId = builder.alertEventIntegrationPolicyId;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CountIntegrationEventRequest create() {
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
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<CountIntegrationEventRequest, Builder> {
        private String regionId; 
        private String alertEventIntegrationPolicyId; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(CountIntegrationEventRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.alertEventIntegrationPolicyId = request.alertEventIntegrationPolicyId;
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
         * <p>The ID of the integration access policy to which the events belong.</p>
         * 
         * <strong>example:</strong>
         * <p>a1b2c3d4e5f64a7b8c9d0123456789ab</p>
         */
        public Builder alertEventIntegrationPolicyId(String alertEventIntegrationPolicyId) {
            this.putPathParameter("alertEventIntegrationPolicyId", alertEventIntegrationPolicyId);
            this.alertEventIntegrationPolicyId = alertEventIntegrationPolicyId;
            return this;
        }

        /**
         * <p>The name of the workspace where the integration access policy resides.</p>
         * 
         * <strong>example:</strong>
         * <p>default-cms-0000000000000000-cn-hangzhou</p>
         */
        public Builder workspace(String workspace) {
            this.putQueryParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public CountIntegrationEventRequest build() {
            return new CountIntegrationEventRequest(this);
        } 

    } 

}
