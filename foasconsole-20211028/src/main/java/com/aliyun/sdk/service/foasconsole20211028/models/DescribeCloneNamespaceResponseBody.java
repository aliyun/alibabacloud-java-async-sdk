// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.foasconsole20211028.models;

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
 * {@link DescribeCloneNamespaceResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeCloneNamespaceResponseBody</p>
 */
public class DescribeCloneNamespaceResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CloneNamespaces")
    private java.util.List<CloneNamespaces> cloneNamespaces;

    @com.aliyun.core.annotation.NameInMap("PageIndex")
    private Integer pageIndex;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Long totalCount;

    @com.aliyun.core.annotation.NameInMap("TotalPage")
    private Integer totalPage;

    private DescribeCloneNamespaceResponseBody(Builder builder) {
        this.cloneNamespaces = builder.cloneNamespaces;
        this.pageIndex = builder.pageIndex;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.totalCount = builder.totalCount;
        this.totalPage = builder.totalPage;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeCloneNamespaceResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return cloneNamespaces
     */
    public java.util.List<CloneNamespaces> getCloneNamespaces() {
        return this.cloneNamespaces;
    }

    /**
     * @return pageIndex
     */
    public Integer getPageIndex() {
        return this.pageIndex;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return totalCount
     */
    public Long getTotalCount() {
        return this.totalCount;
    }

    /**
     * @return totalPage
     */
    public Integer getTotalPage() {
        return this.totalPage;
    }

    public static final class Builder {
        private java.util.List<CloneNamespaces> cloneNamespaces; 
        private Integer pageIndex; 
        private Integer pageSize; 
        private String requestId; 
        private Boolean success; 
        private Long totalCount; 
        private Integer totalPage; 

        private Builder() {
        } 

        private Builder(DescribeCloneNamespaceResponseBody model) {
            this.cloneNamespaces = model.cloneNamespaces;
            this.pageIndex = model.pageIndex;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.success = model.success;
            this.totalCount = model.totalCount;
            this.totalPage = model.totalPage;
        } 

        /**
         * <p>The list of project namespace cloning records.</p>
         */
        public Builder cloneNamespaces(java.util.List<CloneNamespaces> cloneNamespaces) {
            this.cloneNamespaces = cloneNamespaces;
            return this;
        }

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageIndex(Integer pageIndex) {
            this.pageIndex = pageIndex;
            return this;
        }

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>A1B2C3D4-E5F6-4718-9012-1234567890AB</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The total number of records.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        /**
         * <p>The total number of pages.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalPage(Integer totalPage) {
            this.totalPage = totalPage;
            return this;
        }

        public DescribeCloneNamespaceResponseBody build() {
            return new DescribeCloneNamespaceResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeCloneNamespaceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeCloneNamespaceResponseBody</p>
     */
    public static class NamespaceCloneConf extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CloneDeploymentWithState")
        private Boolean cloneDeploymentWithState;

        @com.aliyun.core.annotation.NameInMap("CloneType")
        private String cloneType;

        @com.aliyun.core.annotation.NameInMap("CloneVersion")
        private String cloneVersion;

        @com.aliyun.core.annotation.NameInMap("ErrorHandlingMode")
        private String errorHandlingMode;

        @com.aliyun.core.annotation.NameInMap("SelectedCloneTypes")
        private java.util.List<String> selectedCloneTypes;

        @com.aliyun.core.annotation.NameInMap("StorageType")
        private String storageType;

        private NamespaceCloneConf(Builder builder) {
            this.cloneDeploymentWithState = builder.cloneDeploymentWithState;
            this.cloneType = builder.cloneType;
            this.cloneVersion = builder.cloneVersion;
            this.errorHandlingMode = builder.errorHandlingMode;
            this.selectedCloneTypes = builder.selectedCloneTypes;
            this.storageType = builder.storageType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NamespaceCloneConf create() {
            return builder().build();
        }

        /**
         * @return cloneDeploymentWithState
         */
        public Boolean getCloneDeploymentWithState() {
            return this.cloneDeploymentWithState;
        }

        /**
         * @return cloneType
         */
        public String getCloneType() {
            return this.cloneType;
        }

        /**
         * @return cloneVersion
         */
        public String getCloneVersion() {
            return this.cloneVersion;
        }

        /**
         * @return errorHandlingMode
         */
        public String getErrorHandlingMode() {
            return this.errorHandlingMode;
        }

        /**
         * @return selectedCloneTypes
         */
        public java.util.List<String> getSelectedCloneTypes() {
            return this.selectedCloneTypes;
        }

        /**
         * @return storageType
         */
        public String getStorageType() {
            return this.storageType;
        }

        public static final class Builder {
            private Boolean cloneDeploymentWithState; 
            private String cloneType; 
            private String cloneVersion; 
            private String errorHandlingMode; 
            private java.util.List<String> selectedCloneTypes; 
            private String storageType; 

            private Builder() {
            } 

            private Builder(NamespaceCloneConf model) {
                this.cloneDeploymentWithState = model.cloneDeploymentWithState;
                this.cloneType = model.cloneType;
                this.cloneVersion = model.cloneVersion;
                this.errorHandlingMode = model.errorHandlingMode;
                this.selectedCloneTypes = model.selectedCloneTypes;
                this.storageType = model.storageType;
            } 

            /**
             * <p>Specifies whether to clone streaming jobs with state.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder cloneDeploymentWithState(Boolean cloneDeploymentWithState) {
                this.cloneDeploymentWithState = cloneDeploymentWithState;
                return this;
            }

            /**
             * <p>The cloning type.</p>
             * 
             * <strong>example:</strong>
             * <p>PART</p>
             */
            public Builder cloneType(String cloneType) {
                this.cloneType = cloneType;
                return this;
            }

            /**
             * <p>The version identifier in the cloning configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>V2</p>
             */
            public Builder cloneVersion(String cloneVersion) {
                this.cloneVersion = cloneVersion;
                return this;
            }

            /**
             * <p>The error handling policy for cloning failures.</p>
             * 
             * <strong>example:</strong>
             * <p>SKIP</p>
             */
            public Builder errorHandlingMode(String errorHandlingMode) {
                this.errorHandlingMode = errorHandlingMode;
                return this;
            }

            /**
             * <p>The list of selected resource types to clone.</p>
             */
            public Builder selectedCloneTypes(java.util.List<String> selectedCloneTypes) {
                this.selectedCloneTypes = selectedCloneTypes;
                return this;
            }

            /**
             * <p>The storage type.</p>
             * 
             * <strong>example:</strong>
             * <p>OSS</p>
             */
            public Builder storageType(String storageType) {
                this.storageType = storageType;
                return this;
            }

            public NamespaceCloneConf build() {
                return new NamespaceCloneConf(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeCloneNamespaceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeCloneNamespaceResponseBody</p>
     */
    public static class DeploymentsWithState extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TargetId")
        private String targetId;

        @com.aliyun.core.annotation.NameInMap("TargetName")
        private String targetName;

        private DeploymentsWithState(Builder builder) {
            this.targetId = builder.targetId;
            this.targetName = builder.targetName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DeploymentsWithState create() {
            return builder().build();
        }

        /**
         * @return targetId
         */
        public String getTargetId() {
            return this.targetId;
        }

        /**
         * @return targetName
         */
        public String getTargetName() {
            return this.targetName;
        }

        public static final class Builder {
            private String targetId; 
            private String targetName; 

            private Builder() {
            } 

            private Builder(DeploymentsWithState model) {
                this.targetId = model.targetId;
                this.targetName = model.targetName;
            } 

            /**
             * <p>The ID of the job in the target project namespace.</p>
             * 
             * <strong>example:</strong>
             * <p>58718c99-3b29-4c5e-93bb-c9fc4ec7****</p>
             */
            public Builder targetId(String targetId) {
                this.targetId = targetId;
                return this;
            }

            /**
             * <p>The name of the job in the target project namespace.</p>
             * 
             * <strong>example:</strong>
             * <p>flink-stateful-job</p>
             */
            public Builder targetName(String targetName) {
                this.targetName = targetName;
                return this;
            }

            public DeploymentsWithState build() {
                return new DeploymentsWithState(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeCloneNamespaceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeCloneNamespaceResponseBody</p>
     */
    public static class DeploymentsWithoutState extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TargetId")
        private String targetId;

        @com.aliyun.core.annotation.NameInMap("TargetName")
        private String targetName;

        private DeploymentsWithoutState(Builder builder) {
            this.targetId = builder.targetId;
            this.targetName = builder.targetName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DeploymentsWithoutState create() {
            return builder().build();
        }

        /**
         * @return targetId
         */
        public String getTargetId() {
            return this.targetId;
        }

        /**
         * @return targetName
         */
        public String getTargetName() {
            return this.targetName;
        }

        public static final class Builder {
            private String targetId; 
            private String targetName; 

            private Builder() {
            } 

            private Builder(DeploymentsWithoutState model) {
                this.targetId = model.targetId;
                this.targetName = model.targetName;
            } 

            /**
             * <p>The ID of the job in the target project namespace.</p>
             * 
             * <strong>example:</strong>
             * <p>58718c99-3b29-4c5e-93bb-c9fc4ec6****</p>
             */
            public Builder targetId(String targetId) {
                this.targetId = targetId;
                return this;
            }

            /**
             * <p>The name of the job in the target project namespace.</p>
             * 
             * <strong>example:</strong>
             * <p>flink-stateless-job</p>
             */
            public Builder targetName(String targetName) {
                this.targetName = targetName;
                return this;
            }

            public DeploymentsWithoutState build() {
                return new DeploymentsWithoutState(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeCloneNamespaceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeCloneNamespaceResponseBody</p>
     */
    public static class StateCloneContext extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DeploymentsWithState")
        private java.util.List<DeploymentsWithState> deploymentsWithState;

        @com.aliyun.core.annotation.NameInMap("DeploymentsWithoutState")
        private java.util.List<DeploymentsWithoutState> deploymentsWithoutState;

        private StateCloneContext(Builder builder) {
            this.deploymentsWithState = builder.deploymentsWithState;
            this.deploymentsWithoutState = builder.deploymentsWithoutState;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static StateCloneContext create() {
            return builder().build();
        }

        /**
         * @return deploymentsWithState
         */
        public java.util.List<DeploymentsWithState> getDeploymentsWithState() {
            return this.deploymentsWithState;
        }

        /**
         * @return deploymentsWithoutState
         */
        public java.util.List<DeploymentsWithoutState> getDeploymentsWithoutState() {
            return this.deploymentsWithoutState;
        }

        public static final class Builder {
            private java.util.List<DeploymentsWithState> deploymentsWithState; 
            private java.util.List<DeploymentsWithoutState> deploymentsWithoutState; 

            private Builder() {
            } 

            private Builder(StateCloneContext model) {
                this.deploymentsWithState = model.deploymentsWithState;
                this.deploymentsWithoutState = model.deploymentsWithoutState;
            } 

            /**
             * <p>The list of jobs cloned with state.</p>
             */
            public Builder deploymentsWithState(java.util.List<DeploymentsWithState> deploymentsWithState) {
                this.deploymentsWithState = deploymentsWithState;
                return this;
            }

            /**
             * <p>The list of jobs cloned without state.</p>
             */
            public Builder deploymentsWithoutState(java.util.List<DeploymentsWithoutState> deploymentsWithoutState) {
                this.deploymentsWithoutState = deploymentsWithoutState;
                return this;
            }

            public StateCloneContext build() {
                return new StateCloneContext(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeCloneNamespaceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeCloneNamespaceResponseBody</p>
     */
    public static class NamespaceCloneContext extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("RenamedMetaData")
        private java.util.Map<String, java.util.List<CloneNamespacesNamespaceCloneContextRenamedMetaDataValue>> renamedMetaData;

        @com.aliyun.core.annotation.NameInMap("StateCloneContext")
        private StateCloneContext stateCloneContext;

        private NamespaceCloneContext(Builder builder) {
            this.renamedMetaData = builder.renamedMetaData;
            this.stateCloneContext = builder.stateCloneContext;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NamespaceCloneContext create() {
            return builder().build();
        }

        /**
         * @return renamedMetaData
         */
        public java.util.Map<String, java.util.List<CloneNamespacesNamespaceCloneContextRenamedMetaDataValue>> getRenamedMetaData() {
            return this.renamedMetaData;
        }

        /**
         * @return stateCloneContext
         */
        public StateCloneContext getStateCloneContext() {
            return this.stateCloneContext;
        }

        public static final class Builder {
            private java.util.Map<String, java.util.List<CloneNamespacesNamespaceCloneContextRenamedMetaDataValue>> renamedMetaData; 
            private StateCloneContext stateCloneContext; 

            private Builder() {
            } 

            private Builder(NamespaceCloneContext model) {
                this.renamedMetaData = model.renamedMetaData;
                this.stateCloneContext = model.stateCloneContext;
            } 

            /**
             * <p>The metadata renaming records.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;CATALOG&quot;:[{&quot;OriginalName&quot;:&quot;example-catalog&quot;,&quot;NewName&quot;:&quot;example-catalog-copy&quot;}]}</p>
             */
            public Builder renamedMetaData(java.util.Map<String, java.util.List<CloneNamespacesNamespaceCloneContextRenamedMetaDataValue>> renamedMetaData) {
                this.renamedMetaData = renamedMetaData;
                return this;
            }

            /**
             * <p>The job information for stateful and stateless cloning.</p>
             */
            public Builder stateCloneContext(StateCloneContext stateCloneContext) {
                this.stateCloneContext = stateCloneContext;
                return this;
            }

            public NamespaceCloneContext build() {
                return new NamespaceCloneContext(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeCloneNamespaceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeCloneNamespaceResponseBody</p>
     */
    public static class CloneProgress extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Failed")
        private Integer failed;

        @com.aliyun.core.annotation.NameInMap("Failures")
        private java.util.Map<String, String> failures;

        @com.aliyun.core.annotation.NameInMap("Success")
        private Integer success;

        @com.aliyun.core.annotation.NameInMap("Total")
        private Integer total;

        private CloneProgress(Builder builder) {
            this.failed = builder.failed;
            this.failures = builder.failures;
            this.success = builder.success;
            this.total = builder.total;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CloneProgress create() {
            return builder().build();
        }

        /**
         * @return failed
         */
        public Integer getFailed() {
            return this.failed;
        }

        /**
         * @return failures
         */
        public java.util.Map<String, String> getFailures() {
            return this.failures;
        }

        /**
         * @return success
         */
        public Integer getSuccess() {
            return this.success;
        }

        /**
         * @return total
         */
        public Integer getTotal() {
            return this.total;
        }

        public static final class Builder {
            private Integer failed; 
            private java.util.Map<String, String> failures; 
            private Integer success; 
            private Integer total; 

            private Builder() {
            } 

            private Builder(CloneProgress model) {
                this.failed = model.failed;
                this.failures = model.failures;
                this.success = model.success;
                this.total = model.total;
            } 

            /**
             * <p>The resource count of resources that failed to clone.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder failed(Integer failed) {
                this.failed = failed;
                return this;
            }

            /**
             * <p>The details of cloning failures.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;catalog-1&quot;:&quot;Unexpected error&quot;}</p>
             */
            public Builder failures(java.util.Map<String, String> failures) {
                this.failures = failures;
                return this;
            }

            /**
             * <p>The resource count of successfully cloned resources.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder success(Integer success) {
                this.success = success;
                return this;
            }

            /**
             * <p>The total number of resources for the resource kind.</p>
             * 
             * <strong>example:</strong>
             * <p>4</p>
             */
            public Builder total(Integer total) {
                this.total = total;
                return this;
            }

            public CloneProgress build() {
                return new CloneProgress(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeCloneNamespaceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeCloneNamespaceResponseBody</p>
     */
    public static class NamespaceCloneProgress extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CloneProgress")
        private CloneProgress cloneProgress;

        @com.aliyun.core.annotation.NameInMap("ResourceKind")
        private String resourceKind;

        private NamespaceCloneProgress(Builder builder) {
            this.cloneProgress = builder.cloneProgress;
            this.resourceKind = builder.resourceKind;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NamespaceCloneProgress create() {
            return builder().build();
        }

        /**
         * @return cloneProgress
         */
        public CloneProgress getCloneProgress() {
            return this.cloneProgress;
        }

        /**
         * @return resourceKind
         */
        public String getResourceKind() {
            return this.resourceKind;
        }

        public static final class Builder {
            private CloneProgress cloneProgress; 
            private String resourceKind; 

            private Builder() {
            } 

            private Builder(NamespaceCloneProgress model) {
                this.cloneProgress = model.cloneProgress;
                this.resourceKind = model.resourceKind;
            } 

            /**
             * <p>The cloning statistics for the resource kind.</p>
             */
            public Builder cloneProgress(CloneProgress cloneProgress) {
                this.cloneProgress = cloneProgress;
                return this;
            }

            /**
             * <p>The resource kind.</p>
             * 
             * <strong>example:</strong>
             * <p>CATALOG</p>
             */
            public Builder resourceKind(String resourceKind) {
                this.resourceKind = resourceKind;
                return this;
            }

            public NamespaceCloneProgress build() {
                return new NamespaceCloneProgress(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeCloneNamespaceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeCloneNamespaceResponseBody</p>
     */
    public static class CloneNamespaces extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Failure")
        private String failure;

        @com.aliyun.core.annotation.NameInMap("NamespaceCloneConf")
        private NamespaceCloneConf namespaceCloneConf;

        @com.aliyun.core.annotation.NameInMap("NamespaceCloneContext")
        private NamespaceCloneContext namespaceCloneContext;

        @com.aliyun.core.annotation.NameInMap("NamespaceCloneId")
        private String namespaceCloneId;

        @com.aliyun.core.annotation.NameInMap("NamespaceCloneProgress")
        private java.util.List<NamespaceCloneProgress> namespaceCloneProgress;

        @com.aliyun.core.annotation.NameInMap("SourceInstanceId")
        private String sourceInstanceId;

        @com.aliyun.core.annotation.NameInMap("SourceInstanceName")
        private String sourceInstanceName;

        @com.aliyun.core.annotation.NameInMap("SourceNamespace")
        private String sourceNamespace;

        @com.aliyun.core.annotation.NameInMap("SourceWorkspace")
        private String sourceWorkspace;

        @com.aliyun.core.annotation.NameInMap("State")
        private String state;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("TargetInstanceId")
        private String targetInstanceId;

        @com.aliyun.core.annotation.NameInMap("TargetInstanceName")
        private String targetInstanceName;

        @com.aliyun.core.annotation.NameInMap("TargetNamespace")
        private String targetNamespace;

        @com.aliyun.core.annotation.NameInMap("TargetWorkspace")
        private String targetWorkspace;

        private CloneNamespaces(Builder builder) {
            this.failure = builder.failure;
            this.namespaceCloneConf = builder.namespaceCloneConf;
            this.namespaceCloneContext = builder.namespaceCloneContext;
            this.namespaceCloneId = builder.namespaceCloneId;
            this.namespaceCloneProgress = builder.namespaceCloneProgress;
            this.sourceInstanceId = builder.sourceInstanceId;
            this.sourceInstanceName = builder.sourceInstanceName;
            this.sourceNamespace = builder.sourceNamespace;
            this.sourceWorkspace = builder.sourceWorkspace;
            this.state = builder.state;
            this.status = builder.status;
            this.targetInstanceId = builder.targetInstanceId;
            this.targetInstanceName = builder.targetInstanceName;
            this.targetNamespace = builder.targetNamespace;
            this.targetWorkspace = builder.targetWorkspace;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CloneNamespaces create() {
            return builder().build();
        }

        /**
         * @return failure
         */
        public String getFailure() {
            return this.failure;
        }

        /**
         * @return namespaceCloneConf
         */
        public NamespaceCloneConf getNamespaceCloneConf() {
            return this.namespaceCloneConf;
        }

        /**
         * @return namespaceCloneContext
         */
        public NamespaceCloneContext getNamespaceCloneContext() {
            return this.namespaceCloneContext;
        }

        /**
         * @return namespaceCloneId
         */
        public String getNamespaceCloneId() {
            return this.namespaceCloneId;
        }

        /**
         * @return namespaceCloneProgress
         */
        public java.util.List<NamespaceCloneProgress> getNamespaceCloneProgress() {
            return this.namespaceCloneProgress;
        }

        /**
         * @return sourceInstanceId
         */
        public String getSourceInstanceId() {
            return this.sourceInstanceId;
        }

        /**
         * @return sourceInstanceName
         */
        public String getSourceInstanceName() {
            return this.sourceInstanceName;
        }

        /**
         * @return sourceNamespace
         */
        public String getSourceNamespace() {
            return this.sourceNamespace;
        }

        /**
         * @return sourceWorkspace
         */
        public String getSourceWorkspace() {
            return this.sourceWorkspace;
        }

        /**
         * @return state
         */
        public String getState() {
            return this.state;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return targetInstanceId
         */
        public String getTargetInstanceId() {
            return this.targetInstanceId;
        }

        /**
         * @return targetInstanceName
         */
        public String getTargetInstanceName() {
            return this.targetInstanceName;
        }

        /**
         * @return targetNamespace
         */
        public String getTargetNamespace() {
            return this.targetNamespace;
        }

        /**
         * @return targetWorkspace
         */
        public String getTargetWorkspace() {
            return this.targetWorkspace;
        }

        public static final class Builder {
            private String failure; 
            private NamespaceCloneConf namespaceCloneConf; 
            private NamespaceCloneContext namespaceCloneContext; 
            private String namespaceCloneId; 
            private java.util.List<NamespaceCloneProgress> namespaceCloneProgress; 
            private String sourceInstanceId; 
            private String sourceInstanceName; 
            private String sourceNamespace; 
            private String sourceWorkspace; 
            private String state; 
            private String status; 
            private String targetInstanceId; 
            private String targetInstanceName; 
            private String targetNamespace; 
            private String targetWorkspace; 

            private Builder() {
            } 

            private Builder(CloneNamespaces model) {
                this.failure = model.failure;
                this.namespaceCloneConf = model.namespaceCloneConf;
                this.namespaceCloneContext = model.namespaceCloneContext;
                this.namespaceCloneId = model.namespaceCloneId;
                this.namespaceCloneProgress = model.namespaceCloneProgress;
                this.sourceInstanceId = model.sourceInstanceId;
                this.sourceInstanceName = model.sourceInstanceName;
                this.sourceNamespace = model.sourceNamespace;
                this.sourceWorkspace = model.sourceWorkspace;
                this.state = model.state;
                this.status = model.status;
                this.targetInstanceId = model.targetInstanceId;
                this.targetInstanceName = model.targetInstanceName;
                this.targetNamespace = model.targetNamespace;
                this.targetWorkspace = model.targetWorkspace;
            } 

            /**
             * <p>The reason for the cloning failure.</p>
             * 
             * <strong>example:</strong>
             * <p>Unexpected error</p>
             */
            public Builder failure(String failure) {
                this.failure = failure;
                return this;
            }

            /**
             * <p>The project namespace cloning configuration.</p>
             */
            public Builder namespaceCloneConf(NamespaceCloneConf namespaceCloneConf) {
                this.namespaceCloneConf = namespaceCloneConf;
                return this;
            }

            /**
             * <p>The renaming and job status information during the cloning process.</p>
             */
            public Builder namespaceCloneContext(NamespaceCloneContext namespaceCloneContext) {
                this.namespaceCloneContext = namespaceCloneContext;
                return this;
            }

            /**
             * <p>The ID of the project namespace cloning record.</p>
             * 
             * <strong>example:</strong>
             * <p>5b95dc6a-4090-40c2-924f-32528197ec8b</p>
             */
            public Builder namespaceCloneId(String namespaceCloneId) {
                this.namespaceCloneId = namespaceCloneId;
                return this;
            }

            /**
             * <p>The cloning progress for each resource kind.</p>
             */
            public Builder namespaceCloneProgress(java.util.List<NamespaceCloneProgress> namespaceCloneProgress) {
                this.namespaceCloneProgress = namespaceCloneProgress;
                return this;
            }

            /**
             * <p>The instance ID of the source workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>f-cn-wwo36qj****</p>
             */
            public Builder sourceInstanceId(String sourceInstanceId) {
                this.sourceInstanceId = sourceInstanceId;
                return this;
            }

            /**
             * <p>The name of the source workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>flink-source</p>
             */
            public Builder sourceInstanceName(String sourceInstanceName) {
                this.sourceInstanceName = sourceInstanceName;
                return this;
            }

            /**
             * <p>The name of the source project namespace.</p>
             * 
             * <strong>example:</strong>
             * <p>di-59084344584****</p>
             */
            public Builder sourceNamespace(String sourceNamespace) {
                this.sourceNamespace = sourceNamespace;
                return this;
            }

            /**
             * <p>The ID of the source workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>edcef******b4f</p>
             */
            public Builder sourceWorkspace(String sourceWorkspace) {
                this.sourceWorkspace = sourceWorkspace;
                return this;
            }

            /**
             * <p>The expected state.</p>
             * 
             * <strong>example:</strong>
             * <p>CLONED</p>
             */
            public Builder state(String state) {
                this.state = state;
                return this;
            }

            /**
             * <p>The current status.</p>
             * 
             * <strong>example:</strong>
             * <p>INIT</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The instance ID of the target workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>f-cn-wwo36qk****</p>
             */
            public Builder targetInstanceId(String targetInstanceId) {
                this.targetInstanceId = targetInstanceId;
                return this;
            }

            /**
             * <p>The name of the target workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>flink-target</p>
             */
            public Builder targetInstanceName(String targetInstanceName) {
                this.targetInstanceName = targetInstanceName;
                return this;
            }

            /**
             * <p>The name of the target project namespace.</p>
             * 
             * <strong>example:</strong>
             * <p>di-59084344585****</p>
             */
            public Builder targetNamespace(String targetNamespace) {
                this.targetNamespace = targetNamespace;
                return this;
            }

            /**
             * <p>The ID of the target workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>f5c23******a9e</p>
             */
            public Builder targetWorkspace(String targetWorkspace) {
                this.targetWorkspace = targetWorkspace;
                return this;
            }

            public CloneNamespaces build() {
                return new CloneNamespaces(this);
            } 

        } 

    }
}
