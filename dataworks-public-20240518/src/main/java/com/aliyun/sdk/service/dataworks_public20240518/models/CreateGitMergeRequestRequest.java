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
 * {@link CreateGitMergeRequestRequest} extends {@link RequestModel}
 *
 * <p>CreateGitMergeRequestRequest</p>
 */
public class CreateGitMergeRequestRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("GitRepositoryId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gitRepositoryId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ProjectId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long projectId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SourceBranchName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sourceBranchName;

    private CreateGitMergeRequestRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.gitRepositoryId = builder.gitRepositoryId;
        this.projectId = builder.projectId;
        this.sourceBranchName = builder.sourceBranchName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateGitMergeRequestRequest create() {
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
     * @return projectId
     */
    public Long getProjectId() {
        return this.projectId;
    }

    /**
     * @return sourceBranchName
     */
    public String getSourceBranchName() {
        return this.sourceBranchName;
    }

    public static final class Builder extends Request.Builder<CreateGitMergeRequestRequest, Builder> {
        private String regionId; 
        private String gitRepositoryId; 
        private Long projectId; 
        private String sourceBranchName; 

        private Builder() {
            super();
        } 

        private Builder(CreateGitMergeRequestRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.gitRepositoryId = request.gitRepositoryId;
            this.projectId = request.projectId;
            this.sourceBranchName = request.sourceBranchName;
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
         * <p>The code repository configuration identifier.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        public Builder gitRepositoryId(String gitRepositoryId) {
            this.putBodyParameter("GitRepositoryId", gitRepositoryId);
            this.gitRepositoryId = gitRepositoryId;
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

        /**
         * <p>The source feature branch name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        public Builder sourceBranchName(String sourceBranchName) {
            this.putBodyParameter("SourceBranchName", sourceBranchName);
            this.sourceBranchName = sourceBranchName;
            return this;
        }

        @Override
        public CreateGitMergeRequestRequest build() {
            return new CreateGitMergeRequestRequest(this);
        } 

    } 

}
