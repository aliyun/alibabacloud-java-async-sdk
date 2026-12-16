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
 * {@link ListGitMergeRequestFileDetailsRequest} extends {@link RequestModel}
 *
 * <p>ListGitMergeRequestFileDetailsRequest</p>
 */
public class ListGitMergeRequestFileDetailsRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GitMergeRequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gitMergeRequestId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GitRepositoryId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String gitRepositoryId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LogicalNames")
    @com.aliyun.core.annotation.Validation(required = true)
    private String logicalNames;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProjectId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long projectId;

    private ListGitMergeRequestFileDetailsRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.gitMergeRequestId = builder.gitMergeRequestId;
        this.gitRepositoryId = builder.gitRepositoryId;
        this.logicalNames = builder.logicalNames;
        this.projectId = builder.projectId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListGitMergeRequestFileDetailsRequest create() {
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
     * @return gitMergeRequestId
     */
    public String getGitMergeRequestId() {
        return this.gitMergeRequestId;
    }

    /**
     * @return gitRepositoryId
     */
    public String getGitRepositoryId() {
        return this.gitRepositoryId;
    }

    /**
     * @return logicalNames
     */
    public String getLogicalNames() {
        return this.logicalNames;
    }

    /**
     * @return projectId
     */
    public Long getProjectId() {
        return this.projectId;
    }

    public static final class Builder extends Request.Builder<ListGitMergeRequestFileDetailsRequest, Builder> {
        private String regionId; 
        private String gitMergeRequestId; 
        private String gitRepositoryId; 
        private String logicalNames; 
        private Long projectId; 

        private Builder() {
            super();
        } 

        private Builder(ListGitMergeRequestFileDetailsRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.gitMergeRequestId = request.gitMergeRequestId;
            this.gitRepositoryId = request.gitRepositoryId;
            this.logicalNames = request.logicalNames;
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
         * <p>The merge request identifier.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        public Builder gitMergeRequestId(String gitMergeRequestId) {
            this.putQueryParameter("GitMergeRequestId", gitMergeRequestId);
            this.gitMergeRequestId = gitMergeRequestId;
            return this;
        }

        /**
         * <p>The configuration identifier of the repository to which the merge request belongs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>8b723a9e8bd443af920b77e39aeb4f63</p>
         */
        public Builder gitRepositoryId(String gitRepositoryId) {
            this.putQueryParameter("GitRepositoryId", gitRepositoryId);
            this.gitRepositoryId = gitRepositoryId;
            return this;
        }

        /**
         * <p>The comma-separated logical identifiers of the objects. You can specify up to 50 identifiers at a time.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        public Builder logicalNames(String logicalNames) {
            this.putQueryParameter("LogicalNames", logicalNames);
            this.logicalNames = logicalNames;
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
            this.putQueryParameter("ProjectId", projectId);
            this.projectId = projectId;
            return this;
        }

        @Override
        public ListGitMergeRequestFileDetailsRequest build() {
            return new ListGitMergeRequestFileDetailsRequest(this);
        } 

    } 

}
