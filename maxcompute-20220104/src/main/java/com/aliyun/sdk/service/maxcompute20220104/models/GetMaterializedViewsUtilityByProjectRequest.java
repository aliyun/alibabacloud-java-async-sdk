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
 * {@link GetMaterializedViewsUtilityByProjectRequest} extends {@link RequestModel}
 *
 * <p>GetMaterializedViewsUtilityByProjectRequest</p>
 */
public class GetMaterializedViewsUtilityByProjectRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("projectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String projectName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("sinceCreated")
    private Boolean sinceCreated;

    private GetMaterializedViewsUtilityByProjectRequest(Builder builder) {
        super(builder);
        this.projectName = builder.projectName;
        this.sinceCreated = builder.sinceCreated;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetMaterializedViewsUtilityByProjectRequest create() {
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
     * @return sinceCreated
     */
    public Boolean getSinceCreated() {
        return this.sinceCreated;
    }

    public static final class Builder extends Request.Builder<GetMaterializedViewsUtilityByProjectRequest, Builder> {
        private String projectName; 
        private Boolean sinceCreated; 

        private Builder() {
            super();
        } 

        private Builder(GetMaterializedViewsUtilityByProjectRequest request) {
            super(request);
            this.projectName = request.projectName;
            this.sinceCreated = request.sinceCreated;
        } 

        /**
         * <p>The name of the MaxCompute project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        public Builder projectName(String projectName) {
            this.putPathParameter("projectName", projectName);
            this.projectName = projectName;
            return this;
        }

        /**
         * <p>Specifies whether to calculate cumulative statistics. Valid values:</p>
         * <ul>
         * <li>true: The cumulative value since creation.</li>
         * <li>false: The value for a single day.
         * Default value: true.</li>
         * </ul>
         */
        public Builder sinceCreated(Boolean sinceCreated) {
            this.putQueryParameter("sinceCreated", sinceCreated);
            this.sinceCreated = sinceCreated;
            return this;
        }

        @Override
        public GetMaterializedViewsUtilityByProjectRequest build() {
            return new GetMaterializedViewsUtilityByProjectRequest(this);
        } 

    } 

}
