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
 * {@link ListGitRepositoriesResponseBody} extends {@link TeaModel}
 *
 * <p>ListGitRepositoriesResponseBody</p>
 */
public class ListGitRepositoriesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("PagingInfo")
    private PagingInfo pagingInfo;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListGitRepositoriesResponseBody(Builder builder) {
        this.pagingInfo = builder.pagingInfo;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListGitRepositoriesResponseBody create() {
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

        private Builder(ListGitRepositoriesResponseBody model) {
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

        public ListGitRepositoriesResponseBody build() {
            return new ListGitRepositoriesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListGitRepositoriesResponseBody} extends {@link TeaModel}
     *
     * <p>ListGitRepositoriesResponseBody</p>
     */
    public static class ManagedBranches extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private ManagedBranches(Builder builder) {
            this.name = builder.name;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ManagedBranches create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String name; 
            private String type; 

            private Builder() {
            } 

            private Builder(ManagedBranches model) {
                this.name = model.name;
                this.type = model.type;
            } 

            /**
             * <p>The name of the system branch.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The role of the branch. Only SystemSave is supported in this batch.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public ManagedBranches build() {
                return new ManagedBranches(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListGitRepositoriesResponseBody} extends {@link TeaModel}
     *
     * <p>ListGitRepositoriesResponseBody</p>
     */
    public static class GitRepositories extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CodeSyncStatus")
        private String codeSyncStatus;

        @com.aliyun.core.annotation.NameInMap("ConnectionProperties")
        private String connectionProperties;

        @com.aliyun.core.annotation.NameInMap("ConnectionPropertiesMode")
        private String connectionPropertiesMode;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private Long createTime;

        @com.aliyun.core.annotation.NameInMap("Creator")
        private String creator;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("ManagedBranches")
        private java.util.List<ManagedBranches> managedBranches;

        @com.aliyun.core.annotation.NameInMap("Message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("Modifier")
        private String modifier;

        @com.aliyun.core.annotation.NameInMap("ModifyTime")
        private Long modifyTime;

        @com.aliyun.core.annotation.NameInMap("ProjectId")
        private Long projectId;

        private GitRepositories(Builder builder) {
            this.codeSyncStatus = builder.codeSyncStatus;
            this.connectionProperties = builder.connectionProperties;
            this.connectionPropertiesMode = builder.connectionPropertiesMode;
            this.createTime = builder.createTime;
            this.creator = builder.creator;
            this.id = builder.id;
            this.managedBranches = builder.managedBranches;
            this.message = builder.message;
            this.modifier = builder.modifier;
            this.modifyTime = builder.modifyTime;
            this.projectId = builder.projectId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static GitRepositories create() {
            return builder().build();
        }

        /**
         * @return codeSyncStatus
         */
        public String getCodeSyncStatus() {
            return this.codeSyncStatus;
        }

        /**
         * @return connectionProperties
         */
        public String getConnectionProperties() {
            return this.connectionProperties;
        }

        /**
         * @return connectionPropertiesMode
         */
        public String getConnectionPropertiesMode() {
            return this.connectionPropertiesMode;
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
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return managedBranches
         */
        public java.util.List<ManagedBranches> getManagedBranches() {
            return this.managedBranches;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * @return modifier
         */
        public String getModifier() {
            return this.modifier;
        }

        /**
         * @return modifyTime
         */
        public Long getModifyTime() {
            return this.modifyTime;
        }

        /**
         * @return projectId
         */
        public Long getProjectId() {
            return this.projectId;
        }

        public static final class Builder {
            private String codeSyncStatus; 
            private String connectionProperties; 
            private String connectionPropertiesMode; 
            private Long createTime; 
            private String creator; 
            private String id; 
            private java.util.List<ManagedBranches> managedBranches; 
            private String message; 
            private String modifier; 
            private Long modifyTime; 
            private Long projectId; 

            private Builder() {
            } 

            private Builder(GitRepositories model) {
                this.codeSyncStatus = model.codeSyncStatus;
                this.connectionProperties = model.connectionProperties;
                this.connectionPropertiesMode = model.connectionPropertiesMode;
                this.createTime = model.createTime;
                this.creator = model.creator;
                this.id = model.id;
                this.managedBranches = model.managedBranches;
                this.message = model.message;
                this.modifier = model.modifier;
                this.modifyTime = model.modifyTime;
                this.projectId = model.projectId;
            } 

            /**
             * <p>The code synchronization status.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder codeSyncStatus(String codeSyncStatus) {
                this.codeSyncStatus = codeSyncStatus;
                return this;
            }

            /**
             * <p>The connection configuration in JSON format. The private key is always masked as ******.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder connectionProperties(String connectionProperties) {
                this.connectionProperties = connectionProperties;
                return this;
            }

            /**
             * <p>The connection and authentication mode.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder connectionPropertiesMode(String connectionPropertiesMode) {
                this.connectionPropertiesMode = connectionPropertiesMode;
                return this;
            }

            /**
             * <p>The creation time. Unit: milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder createTime(Long createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The creator.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder creator(String creator) {
                this.creator = creator;
                return this;
            }

            /**
             * <p>The ID of the code repository configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The branches managed by the system.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder managedBranches(java.util.List<ManagedBranches> managedBranches) {
                this.managedBranches = managedBranches;
                return this;
            }

            /**
             * <p>The reason why synchronization failed to start.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>The modifier.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder modifier(String modifier) {
                this.modifier = modifier;
                return this;
            }

            /**
             * <p>The modification time. Unit: milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder modifyTime(Long modifyTime) {
                this.modifyTime = modifyTime;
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

            public GitRepositories build() {
                return new GitRepositories(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListGitRepositoriesResponseBody} extends {@link TeaModel}
     *
     * <p>ListGitRepositoriesResponseBody</p>
     */
    public static class PagingInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("GitRepositories")
        private java.util.List<GitRepositories> gitRepositories;

        @com.aliyun.core.annotation.NameInMap("PageNumber")
        private Integer pageNumber;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Integer totalCount;

        private PagingInfo(Builder builder) {
            this.gitRepositories = builder.gitRepositories;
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
         * @return gitRepositories
         */
        public java.util.List<GitRepositories> getGitRepositories() {
            return this.gitRepositories;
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
            private java.util.List<GitRepositories> gitRepositories; 
            private Integer pageNumber; 
            private Integer pageSize; 
            private Integer totalCount; 

            private Builder() {
            } 

            private Builder(PagingInfo model) {
                this.gitRepositories = model.gitRepositories;
                this.pageNumber = model.pageNumber;
                this.pageSize = model.pageSize;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The list of resources on the current page.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder gitRepositories(java.util.List<GitRepositories> gitRepositories) {
                this.gitRepositories = gitRepositories;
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
