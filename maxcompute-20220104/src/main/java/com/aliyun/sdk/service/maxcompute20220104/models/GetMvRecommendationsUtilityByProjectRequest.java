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
 * {@link GetMvRecommendationsUtilityByProjectRequest} extends {@link RequestModel}
 *
 * <p>GetMvRecommendationsUtilityByProjectRequest</p>
 */
public class GetMvRecommendationsUtilityByProjectRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("projectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String projectName;

    private GetMvRecommendationsUtilityByProjectRequest(Builder builder) {
        super(builder);
        this.projectName = builder.projectName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetMvRecommendationsUtilityByProjectRequest create() {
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

    public static final class Builder extends Request.Builder<GetMvRecommendationsUtilityByProjectRequest, Builder> {
        private String projectName; 

        private Builder() {
            super();
        } 

        private Builder(GetMvRecommendationsUtilityByProjectRequest request) {
            super(request);
            this.projectName = request.projectName;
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

        @Override
        public GetMvRecommendationsUtilityByProjectRequest build() {
            return new GetMvRecommendationsUtilityByProjectRequest(this);
        } 

    } 

}
