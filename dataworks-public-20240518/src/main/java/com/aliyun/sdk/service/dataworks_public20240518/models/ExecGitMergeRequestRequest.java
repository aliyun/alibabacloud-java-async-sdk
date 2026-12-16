// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataworks_public20240518.models;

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
 * {@link ExecGitMergeRequestRequest} extends {@link RequestModel}
 *
 * <p>ExecGitMergeRequestRequest</p>
 */
public class ExecGitMergeRequestRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("GitRepositoryId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gitRepositoryId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Id")
    @com.aliyun.core.annotation.Validation(required = true)
    private String id;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ProjectId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long projectId;

    private ExecGitMergeRequestRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.gitRepositoryId = builder.gitRepositoryId;
        this.id = builder.id;
        this.projectId = builder.projectId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ExecGitMergeRequestRequest create() {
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
     * @return gitRepositoryId
     */
    public String getGitRepositoryId() {
        return this.gitRepositoryId;
    }

    /**
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * @return projectId
     */
    public Long getProjectId() {
        return this.projectId;
    }

    public static final class Builder extends Request.Builder<ExecGitMergeRequestRequest, Builder> {
        private String regionId; 
        private String gitRepositoryId; 
        private String id; 
        private Long projectId; 

        private Builder() {
            super();
        } 

        private Builder(ExecGitMergeRequestRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.gitRepositoryId = request.gitRepositoryId;
            this.id = request.id;
            this.projectId = request.projectId;
        } 

        /**
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The repository configuration identifier of the merge request.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>8b723a9e8bd443af920b77e39aeb4f63</p>
         */
        public Builder gitRepositoryId(String gitRepositoryId) {
            this.putBodyParameter("GitRepositoryId", gitRepositoryId);
            this.gitRepositoryId = gitRepositoryId;
            return this;
        }

        /**
         * <p>The resource identifier.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        public Builder id(String id) {
            this.putBodyParameter("Id", id);
            this.id = id;
            return this;
        }

        /**
         * <p>The workspace identifier used for execution context and permission validation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        public Builder projectId(Long projectId) {
            this.putBodyParameter("ProjectId", projectId);
            this.projectId = projectId;
            return this;
        }

        @Override
        public ExecGitMergeRequestRequest build() {
            return new ExecGitMergeRequestRequest(this);
        } 

    } 

}
