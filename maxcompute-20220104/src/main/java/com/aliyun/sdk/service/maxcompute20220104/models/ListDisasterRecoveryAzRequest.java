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
 * {@link ListDisasterRecoveryAzRequest} extends {@link RequestModel}
 *
 * <p>ListDisasterRecoveryAzRequest</p>
 */
public class ListDisasterRecoveryAzRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("projectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String projectName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("region")
    private String region;

    private ListDisasterRecoveryAzRequest(Builder builder) {
        super(builder);
        this.projectName = builder.projectName;
        this.region = builder.region;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListDisasterRecoveryAzRequest create() {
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
     * @return region
     */
    public String getRegion() {
        return this.region;
    }

    public static final class Builder extends Request.Builder<ListDisasterRecoveryAzRequest, Builder> {
        private String projectName; 
        private String region; 

        private Builder() {
            super();
        } 

        private Builder(ListDisasterRecoveryAzRequest request) {
            super(request);
            this.projectName = request.projectName;
            this.region = request.region;
        } 

        /**
         * <p>The name of the MaxCompute project for which you want to query the zone-disaster recovery zones. Required.</p>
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
         * <p>The region ID used when querying the compute quotas of the project. If omitted, the region of the current request is used.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder region(String region) {
            this.putQueryParameter("region", region);
            this.region = region;
            return this;
        }

        @Override
        public ListDisasterRecoveryAzRequest build() {
            return new ListDisasterRecoveryAzRequest(this);
        } 

    } 

}
