// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link GetDisasterRecoveryRequest} extends {@link RequestModel}
 *
 * <p>GetDisasterRecoveryRequest</p>
 */
public class GetDisasterRecoveryRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("projectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String projectName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tenantId")
    private String tenantId;

    private GetDisasterRecoveryRequest(Builder builder) {
        super(builder);
        this.projectName = builder.projectName;
        this.tenantId = builder.tenantId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetDisasterRecoveryRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return projectName
     */
    public String getProjectName() {
        return this.projectName;
    }

    /**
     * @return tenantId
     */
    public String getTenantId() {
        return this.tenantId;
    }

    public static final class Builder extends Request.Builder<GetDisasterRecoveryRequest, Builder> {
        private String projectName; 
        private String tenantId; 

        private Builder() {
            super();
        } 

        private Builder(GetDisasterRecoveryRequest request) {
            super(request);
            this.projectName = request.projectName;
            this.tenantId = request.tenantId;
        } 

        /**
         * <p>The name of the MaxCompute project for which you want to query the disaster recovery details.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>demo_project</p>
         */
        public Builder projectName(String projectName) {
            this.putPathParameter("projectName", projectName);
            this.projectName = projectName;
            return this;
        }

        /**
         * <p>You do not need to specify this parameter. The server determines the tenant based on the current caller identity. Passing this parameter does not change the query scope.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        public Builder tenantId(String tenantId) {
            this.putQueryParameter("tenantId", tenantId);
            this.tenantId = tenantId;
            return this;
        }

        @Override
        public GetDisasterRecoveryRequest build() {
            return new GetDisasterRecoveryRequest(this);
        } 

    } 

}
