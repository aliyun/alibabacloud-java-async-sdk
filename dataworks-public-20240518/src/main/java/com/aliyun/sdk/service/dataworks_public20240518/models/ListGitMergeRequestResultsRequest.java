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
 * {@link ListGitMergeRequestResultsRequest} extends {@link RequestModel}
 *
 * <p>ListGitMergeRequestResultsRequest</p>
 */
public class ListGitMergeRequestResultsRequest extends Request {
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
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    @com.aliyun.core.annotation.Validation(maximum = 2147483647, minimum = 1)
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(maximum = 100, minimum = 1)
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProjectId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long projectId;

    private ListGitMergeRequestResultsRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.gitMergeRequestId = builder.gitMergeRequestId;
        this.gitRepositoryId = builder.gitRepositoryId;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.projectId = builder.projectId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListGitMergeRequestResultsRequest create() {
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
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return projectId
     */
    public Long getProjectId() {
        return this.projectId;
    }

    public static final class Builder extends Request.Builder<ListGitMergeRequestResultsRequest, Builder> {
        private String regionId; 
        private String gitMergeRequestId; 
        private String gitRepositoryId; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private Long projectId; 

        private Builder() {
            super();
        } 

        private Builder(ListGitMergeRequestResultsRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.gitMergeRequestId = request.gitMergeRequestId;
            this.gitRepositoryId = request.gitRepositoryId;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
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
         * <p>The repository configuration identifier of the merge request.</p>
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
         * <p>The page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putQueryParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page. Maximum value: 100.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The workspace identifier used for execution context and permission verification.</p>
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
        public ListGitMergeRequestResultsRequest build() {
            return new ListGitMergeRequestResultsRequest(this);
        } 

    } 

}
