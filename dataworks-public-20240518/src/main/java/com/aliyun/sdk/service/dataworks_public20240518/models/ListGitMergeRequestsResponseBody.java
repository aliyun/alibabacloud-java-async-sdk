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
 * {@link ListGitMergeRequestsResponseBody} extends {@link TeaModel}
 *
 * <p>ListGitMergeRequestsResponseBody</p>
 */
public class ListGitMergeRequestsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("PagingInfo")
    private PagingInfo pagingInfo;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListGitMergeRequestsResponseBody(Builder builder) {
        this.pagingInfo = builder.pagingInfo;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListGitMergeRequestsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return pagingInfo
     */
    public PagingInfo getPagingInfo() {
        return this.pagingInfo;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private PagingInfo pagingInfo; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListGitMergeRequestsResponseBody model) {
            this.pagingInfo = model.pagingInfo;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The pagination information.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        public Builder pagingInfo(PagingInfo pagingInfo) {
            this.pagingInfo = pagingInfo;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>request-id</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListGitMergeRequestsResponseBody build() {
            return new ListGitMergeRequestsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListGitMergeRequestsResponseBody} extends {@link TeaModel}
     *
     * <p>ListGitMergeRequestsResponseBody</p>
     */
    public static class GitMergeRequests extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Conflicts")
        private java.util.List<String> conflicts;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private Long createTime;

        @com.aliyun.core.annotation.NameInMap("Creator")
        private String creator;

        @com.aliyun.core.annotation.NameInMap("FinishTime")
        private Long finishTime;

        @com.aliyun.core.annotation.NameInMap("GitRepositoryId")
        private String gitRepositoryId;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("Message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("ProjectId")
        private Long projectId;

        @com.aliyun.core.annotation.NameInMap("SourceBranchCommitId")
        private String sourceBranchCommitId;

        @com.aliyun.core.annotation.NameInMap("SourceBranchName")
        private String sourceBranchName;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("TargetBranchCommitId")
        private String targetBranchCommitId;

        @com.aliyun.core.annotation.NameInMap("TargetBranchName")
        private String targetBranchName;

        private GitMergeRequests(Builder builder) {
            this.conflicts = builder.conflicts;
            this.createTime = builder.createTime;
            this.creator = builder.creator;
            this.finishTime = builder.finishTime;
            this.gitRepositoryId = builder.gitRepositoryId;
            this.id = builder.id;
            this.message = builder.message;
            this.projectId = builder.projectId;
            this.sourceBranchCommitId = builder.sourceBranchCommitId;
            this.sourceBranchName = builder.sourceBranchName;
            this.status = builder.status;
            this.targetBranchCommitId = builder.targetBranchCommitId;
            this.targetBranchName = builder.targetBranchName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static GitMergeRequests create() {
            return builder().build();
        }

        /**
         * @return conflicts
         */
        public java.util.List<String> getConflicts() {
            return this.conflicts;
        }

        /**
         * @return createTime
         */
        public Long getCreateTime() {
            return this.createTime;
        }

        /**
         * @return creator
         */
        public String getCreator() {
            return this.creator;
        }

        /**
         * @return finishTime
         */
        public Long getFinishTime() {
            return this.finishTime;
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
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * @return projectId
         */
        public Long getProjectId() {
            return this.projectId;
        }

        /**
         * @return sourceBranchCommitId
         */
        public String getSourceBranchCommitId() {
            return this.sourceBranchCommitId;
        }

        /**
         * @return sourceBranchName
         */
        public String getSourceBranchName() {
            return this.sourceBranchName;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return targetBranchCommitId
         */
        public String getTargetBranchCommitId() {
            return this.targetBranchCommitId;
        }

        /**
         * @return targetBranchName
         */
        public String getTargetBranchName() {
            return this.targetBranchName;
        }

        public static final class Builder {
            private java.util.List<String> conflicts; 
            private Long createTime; 
            private String creator; 
            private Long finishTime; 
            private String gitRepositoryId; 
            private String id; 
            private String message; 
            private Long projectId; 
            private String sourceBranchCommitId; 
            private String sourceBranchName; 
            private String status; 
            private String targetBranchCommitId; 
            private String targetBranchName; 

            private Builder() {
            } 

            private Builder(GitMergeRequests model) {
                this.conflicts = model.conflicts;
                this.createTime = model.createTime;
                this.creator = model.creator;
                this.finishTime = model.finishTime;
                this.gitRepositoryId = model.gitRepositoryId;
                this.id = model.id;
                this.message = model.message;
                this.projectId = model.projectId;
                this.sourceBranchCommitId = model.sourceBranchCommitId;
                this.sourceBranchName = model.sourceBranchName;
                this.status = model.status;
                this.targetBranchCommitId = model.targetBranchCommitId;
                this.targetBranchName = model.targetBranchName;
            } 

            /**
             * <p>The list of conflicting objects.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;daily_orders:a4df0dcc&quot;]</p>
             */
            public Builder conflicts(java.util.List<String> conflicts) {
                this.conflicts = conflicts;
                return this;
            }

            /**
             * <p>The time when the merge request was created. Unit: milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder createTime(Long createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The creator of the merge request.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder creator(String creator) {
                this.creator = creator;
                return this;
            }

            /**
             * <p>The time when the merge execution ended. The value is a UNIX timestamp in milliseconds. This field is empty if the end time is not recorded.</p>
             * 
             * <strong>example:</strong>
             * <p>1720000060000</p>
             */
            public Builder finishTime(Long finishTime) {
                this.finishTime = finishTime;
                return this;
            }

            /**
             * <p>The ID of the code repository configuration to which the merge request belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder gitRepositoryId(String gitRepositoryId) {
                this.gitRepositoryId = gitRepositoryId;
                return this;
            }

            /**
             * <p>The merge request ID.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The reason for the failure.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>The workspace ID.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder projectId(Long projectId) {
                this.projectId = projectId;
                return this;
            }

            /**
             * <p>The source commit anchored for preview.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder sourceBranchCommitId(String sourceBranchCommitId) {
                this.sourceBranchCommitId = sourceBranchCommitId;
                return this;
            }

            /**
             * <p>The name of the source branch.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder sourceBranchName(String sourceBranchName) {
                this.sourceBranchName = sourceBranchName;
                return this;
            }

            /**
             * <p>The status of the merge request.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The target commit anchored for preview.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder targetBranchCommitId(String targetBranchCommitId) {
                this.targetBranchCommitId = targetBranchCommitId;
                return this;
            }

            /**
             * <p>The target branch name saved by the system.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder targetBranchName(String targetBranchName) {
                this.targetBranchName = targetBranchName;
                return this;
            }

            public GitMergeRequests build() {
                return new GitMergeRequests(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListGitMergeRequestsResponseBody} extends {@link TeaModel}
     *
     * <p>ListGitMergeRequestsResponseBody</p>
     */
    public static class PagingInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("GitMergeRequests")
        private java.util.List<GitMergeRequests> gitMergeRequests;

        @com.aliyun.core.annotation.NameInMap("PageNumber")
        private Integer pageNumber;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Integer totalCount;

        private PagingInfo(Builder builder) {
            this.gitMergeRequests = builder.gitMergeRequests;
            this.pageNumber = builder.pageNumber;
            this.pageSize = builder.pageSize;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PagingInfo create() {
            return builder().build();
        }

        /**
         * @return gitMergeRequests
         */
        public java.util.List<GitMergeRequests> getGitMergeRequests() {
            return this.gitMergeRequests;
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
         * @return totalCount
         */
        public Integer getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private java.util.List<GitMergeRequests> gitMergeRequests; 
            private Integer pageNumber; 
            private Integer pageSize; 
            private Integer totalCount; 

            private Builder() {
            } 

            private Builder(PagingInfo model) {
                this.gitMergeRequests = model.gitMergeRequests;
                this.pageNumber = model.pageNumber;
                this.pageSize = model.pageSize;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The resources on the current page.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder gitMergeRequests(java.util.List<GitMergeRequests> gitMergeRequests) {
                this.gitMergeRequests = gitMergeRequests;
                return this;
            }

            /**
             * <p>The page number.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder pageNumber(Integer pageNumber) {
                this.pageNumber = pageNumber;
                return this;
            }

            /**
             * <p>The number of entries per page.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of entries.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder totalCount(Integer totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public PagingInfo build() {
                return new PagingInfo(this);
            } 

        } 

    }
}
