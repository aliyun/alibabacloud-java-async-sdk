// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link GetProjectRequest} extends {@link RequestModel}
 *
 * <p>GetProjectRequest</p>
 */
public class GetProjectRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("crossRegion")
    private Boolean crossRegion;

    private GetProjectRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.crossRegion = builder.crossRegion;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetProjectRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return project
     */
    public String getProject() {
        return this.project;
    }

    /**
     * @return crossRegion
     */
    public Boolean getCrossRegion() {
        return this.crossRegion;
    }

    public static final class Builder extends Request.Builder<GetProjectRequest, Builder> {
        private String project; 
        private Boolean crossRegion; 

        private Builder() {
            super();
        } 

        private Builder(GetProjectRequest request) {
            super(request);
            this.project = request.project;
            this.crossRegion = request.crossRegion;
        } 

        /**
         * <p>The name of the project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ali-project-test</p>
         */
        public Builder project(String project) {
            this.putHostParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>Specifies whether to search for the project across regions. Default value: false. If set to true, you can search for the project across regions. This feature is available only in specific regions.</p>
         */
        public Builder crossRegion(Boolean crossRegion) {
            this.putQueryParameter("crossRegion", crossRegion);
            this.crossRegion = crossRegion;
            return this;
        }

        @Override
        public GetProjectRequest build() {
            return new GetProjectRequest(this);
        } 

    } 

}
