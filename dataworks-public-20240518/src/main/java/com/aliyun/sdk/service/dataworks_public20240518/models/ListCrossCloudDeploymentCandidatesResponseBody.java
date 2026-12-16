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
 * {@link ListCrossCloudDeploymentCandidatesResponseBody} extends {@link TeaModel}
 *
 * <p>ListCrossCloudDeploymentCandidatesResponseBody</p>
 */
public class ListCrossCloudDeploymentCandidatesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private ListCrossCloudDeploymentCandidatesResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListCrossCloudDeploymentCandidatesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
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

    public static final class Builder {
        private Data data; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(ListCrossCloudDeploymentCandidatesResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The response data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>req-cross-cloud</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the API request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public ListCrossCloudDeploymentCandidatesResponseBody build() {
            return new ListCrossCloudDeploymentCandidatesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListCrossCloudDeploymentCandidatesResponseBody} extends {@link TeaModel}
     *
     * <p>ListCrossCloudDeploymentCandidatesResponseBody</p>
     */
    public static class DeploymentCandidates extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ObjectId")
        private String objectId;

        @com.aliyun.core.annotation.NameInMap("ObjectName")
        private String objectName;

        @com.aliyun.core.annotation.NameInMap("ObjectType")
        private String objectType;

        @com.aliyun.core.annotation.NameInMap("ObjectVersion")
        private String objectVersion;

        private DeploymentCandidates(Builder builder) {
            this.objectId = builder.objectId;
            this.objectName = builder.objectName;
            this.objectType = builder.objectType;
            this.objectVersion = builder.objectVersion;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DeploymentCandidates create() {
            return builder().build();
        }

        /**
         * @return objectId
         */
        public String getObjectId() {
            return this.objectId;
        }

        /**
         * @return objectName
         */
        public String getObjectName() {
            return this.objectName;
        }

        /**
         * @return objectType
         */
        public String getObjectType() {
            return this.objectType;
        }

        /**
         * @return objectVersion
         */
        public String getObjectVersion() {
            return this.objectVersion;
        }

        public static final class Builder {
            private String objectId; 
            private String objectName; 
            private String objectType; 
            private String objectVersion; 

            private Builder() {
            } 

            private Builder(DeploymentCandidates model) {
                this.objectId = model.objectId;
                this.objectName = model.objectName;
                this.objectType = model.objectType;
                this.objectVersion = model.objectVersion;
            } 

            /**
             * <p>The ID of the object in the source workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>8600000000000000001</p>
             */
            public Builder objectId(String objectId) {
                this.objectId = objectId;
                return this;
            }

            /**
             * <p>The name of the object.</p>
             * 
             * <strong>example:</strong>
             * <p>Premium statistics</p>
             */
            public Builder objectName(String objectName) {
                this.objectName = objectName;
                return this;
            }

            /**
             * <p>The registered name of the node type.</p>
             * 
             * <strong>example:</strong>
             * <p>ODPS_SQL</p>
             */
            public Builder objectType(String objectType) {
                this.objectType = objectType;
                return this;
            }

            /**
             * <p>The source publish baseline version at the time of the query.</p>
             * 
             * <strong>example:</strong>
             * <p>7</p>
             */
            public Builder objectVersion(String objectVersion) {
                this.objectVersion = objectVersion;
                return this;
            }

            public DeploymentCandidates build() {
                return new DeploymentCandidates(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListCrossCloudDeploymentCandidatesResponseBody} extends {@link TeaModel}
     *
     * <p>ListCrossCloudDeploymentCandidatesResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DeploymentCandidates")
        private java.util.List<DeploymentCandidates> deploymentCandidates;

        @com.aliyun.core.annotation.NameInMap("PageNumber")
        private Integer pageNumber;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("RequestId")
        private String requestId;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Integer totalCount;

        private Data(Builder builder) {
            this.deploymentCandidates = builder.deploymentCandidates;
            this.pageNumber = builder.pageNumber;
            this.pageSize = builder.pageSize;
            this.requestId = builder.requestId;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return deploymentCandidates
         */
        public java.util.List<DeploymentCandidates> getDeploymentCandidates() {
            return this.deploymentCandidates;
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
         * @return requestId
         */
        public String getRequestId() {
            return this.requestId;
        }

        /**
         * @return totalCount
         */
        public Integer getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private java.util.List<DeploymentCandidates> deploymentCandidates; 
            private Integer pageNumber; 
            private Integer pageSize; 
            private String requestId; 
            private Integer totalCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.deploymentCandidates = model.deploymentCandidates;
                this.pageNumber = model.pageNumber;
                this.pageSize = model.pageSize;
                this.requestId = model.requestId;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The cross-cloud deployment candidates.</p>
             */
            public Builder deploymentCandidates(java.util.List<DeploymentCandidates> deploymentCandidates) {
                this.deploymentCandidates = deploymentCandidates;
                return this;
            }

            /**
             * <p>The page number. Pages start from 1.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder pageNumber(Integer pageNumber) {
                this.pageNumber = pageNumber;
                return this;
            }

            /**
             * <p>The number of entries per page. Valid values: 1 to 100. Default value: 10.</p>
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
             * <p>req-cross-cloud</p>
             */
            public Builder requestId(String requestId) {
                this.requestId = requestId;
                return this;
            }

            /**
             * <p>The total number of matching records.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder totalCount(Integer totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
