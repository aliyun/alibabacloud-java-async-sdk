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
 * {@link ListGitMergeRequestChangesResponseBody} extends {@link TeaModel}
 *
 * <p>ListGitMergeRequestChangesResponseBody</p>
 */
public class ListGitMergeRequestChangesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("PagingInfo")
    private PagingInfo pagingInfo;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListGitMergeRequestChangesResponseBody(Builder builder) {
        this.pagingInfo = builder.pagingInfo;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListGitMergeRequestChangesResponseBody create() {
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

        private Builder(ListGitMergeRequestChangesResponseBody model) {
            this.pagingInfo = model.pagingInfo;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The paging information.</p>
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

        public ListGitMergeRequestChangesResponseBody build() {
            return new ListGitMergeRequestChangesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListGitMergeRequestChangesResponseBody} extends {@link TeaModel}
     *
     * <p>ListGitMergeRequestChangesResponseBody</p>
     */
    public static class Changes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Command")
        private String command;

        @com.aliyun.core.annotation.NameInMap("LogicalName")
        private String logicalName;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("ObjectId")
        private String objectId;

        @com.aliyun.core.annotation.NameInMap("OpType")
        private String opType;

        @com.aliyun.core.annotation.NameInMap("OriginalName")
        private String originalName;

        @com.aliyun.core.annotation.NameInMap("OriginalPath")
        private String originalPath;

        @com.aliyun.core.annotation.NameInMap("Path")
        private String path;

        @com.aliyun.core.annotation.NameInMap("RootDirectory")
        private String rootDirectory;

        private Changes(Builder builder) {
            this.command = builder.command;
            this.logicalName = builder.logicalName;
            this.name = builder.name;
            this.objectId = builder.objectId;
            this.opType = builder.opType;
            this.originalName = builder.originalName;
            this.originalPath = builder.originalPath;
            this.path = builder.path;
            this.rootDirectory = builder.rootDirectory;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Changes create() {
            return builder().build();
        }

        /**
         * @return command
         */
        public String getCommand() {
            return this.command;
        }

        /**
         * @return logicalName
         */
        public String getLogicalName() {
            return this.logicalName;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return objectId
         */
        public String getObjectId() {
            return this.objectId;
        }

        /**
         * @return opType
         */
        public String getOpType() {
            return this.opType;
        }

        /**
         * @return originalName
         */
        public String getOriginalName() {
            return this.originalName;
        }

        /**
         * @return originalPath
         */
        public String getOriginalPath() {
            return this.originalPath;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return rootDirectory
         */
        public String getRootDirectory() {
            return this.rootDirectory;
        }

        public static final class Builder {
            private String command; 
            private String logicalName; 
            private String name; 
            private String objectId; 
            private String opType; 
            private String originalName; 
            private String originalPath; 
            private String path; 
            private String rootDirectory; 

            private Builder() {
            } 

            private Builder(Changes model) {
                this.command = model.command;
                this.logicalName = model.logicalName;
                this.name = model.name;
                this.objectId = model.objectId;
                this.opType = model.opType;
                this.originalName = model.originalName;
                this.originalPath = model.originalPath;
                this.path = model.path;
                this.rootDirectory = model.rootDirectory;
            } 

            /**
             * <p>The node command.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder command(String command) {
                this.command = command;
                return this;
            }

            /**
             * <p>The logical identifier of the object.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder logicalName(String logicalName) {
                this.logicalName = logicalName;
                return this;
            }

            /**
             * <p>The object name after the change.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The UUID of the object. This parameter may be empty.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder objectId(String objectId) {
                this.objectId = objectId;
                return this;
            }

            /**
             * <p>The operation type. Valid values: Add, Modify, Delete, and Rename.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder opType(String opType) {
                this.opType = opType;
                return this;
            }

            /**
             * <p>The original object name.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder originalName(String originalName) {
                this.originalName = originalName;
                return this;
            }

            /**
             * <p>The original path.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder originalPath(String originalPath) {
                this.originalPath = originalPath;
                return this;
            }

            /**
             * <p>The path after the change.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>The root directory of the scenario to which the object belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder rootDirectory(String rootDirectory) {
                this.rootDirectory = rootDirectory;
                return this;
            }

            public Changes build() {
                return new Changes(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListGitMergeRequestChangesResponseBody} extends {@link TeaModel}
     *
     * <p>ListGitMergeRequestChangesResponseBody</p>
     */
    public static class PagingInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Changes")
        private java.util.List<Changes> changes;

        @com.aliyun.core.annotation.NameInMap("PageNumber")
        private Integer pageNumber;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Integer totalCount;

        private PagingInfo(Builder builder) {
            this.changes = builder.changes;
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
         * @return changes
         */
        public java.util.List<Changes> getChanges() {
            return this.changes;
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
            private java.util.List<Changes> changes; 
            private Integer pageNumber; 
            private Integer pageSize; 
            private Integer totalCount; 

            private Builder() {
            } 

            private Builder(PagingInfo model) {
                this.changes = model.changes;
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
            public Builder changes(java.util.List<Changes> changes) {
                this.changes = changes;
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
