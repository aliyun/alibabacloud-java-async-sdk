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
 * {@link ListCrossCloudDeploymentEnvironmentsResponseBody} extends {@link TeaModel}
 *
 * <p>ListCrossCloudDeploymentEnvironmentsResponseBody</p>
 */
public class ListCrossCloudDeploymentEnvironmentsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private ListCrossCloudDeploymentEnvironmentsResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListCrossCloudDeploymentEnvironmentsResponseBody create() {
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

        private Builder(ListCrossCloudDeploymentEnvironmentsResponseBody model) {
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
         * <p>Indicates whether the API request was successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public ListCrossCloudDeploymentEnvironmentsResponseBody build() {
            return new ListCrossCloudDeploymentEnvironmentsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListCrossCloudDeploymentEnvironmentsResponseBody} extends {@link TeaModel}
     *
     * <p>ListCrossCloudDeploymentEnvironmentsResponseBody</p>
     */
    public static class DeploymentEnvironments extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DeploymentEnvironmentId")
        private Long deploymentEnvironmentId;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private DeploymentEnvironments(Builder builder) {
            this.deploymentEnvironmentId = builder.deploymentEnvironmentId;
            this.name = builder.name;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DeploymentEnvironments create() {
            return builder().build();
        }

        /**
         * @return deploymentEnvironmentId
         */
        public Long getDeploymentEnvironmentId() {
            return this.deploymentEnvironmentId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private Long deploymentEnvironmentId; 
            private String name; 
            private String status; 

            private Builder() {
            } 

            private Builder(DeploymentEnvironments model) {
                this.deploymentEnvironmentId = model.deploymentEnvironmentId;
                this.name = model.name;
                this.status = model.status;
            } 

            /**
             * <p>The ID of the cross-cloud deployment environment.</p>
             * 
             * <strong>example:</strong>
             * <p>101</p>
             */
            public Builder deploymentEnvironmentId(Long deploymentEnvironmentId) {
                this.deploymentEnvironmentId = deploymentEnvironmentId;
                return this;
            }

            /**
             * <p>The name of the deployment environment.</p>
             * 
             * <strong>example:</strong>
             * <p>SIT to UAT</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The status of the environment. Only enabled environments are returned.</p>
             * 
             * <strong>example:</strong>
             * <p>Enabled</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public DeploymentEnvironments build() {
                return new DeploymentEnvironments(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListCrossCloudDeploymentEnvironmentsResponseBody} extends {@link TeaModel}
     *
     * <p>ListCrossCloudDeploymentEnvironmentsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DeploymentEnvironments")
        private java.util.List<DeploymentEnvironments> deploymentEnvironments;

        @com.aliyun.core.annotation.NameInMap("PageNumber")
        private Integer pageNumber;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("RequestId")
        private String requestId;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Integer totalCount;

        private Data(Builder builder) {
            this.deploymentEnvironments = builder.deploymentEnvironments;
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
         * @return deploymentEnvironments
         */
        public java.util.List<DeploymentEnvironments> getDeploymentEnvironments() {
            return this.deploymentEnvironments;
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
            private java.util.List<DeploymentEnvironments> deploymentEnvironments; 
            private Integer pageNumber; 
            private Integer pageSize; 
            private String requestId; 
            private Integer totalCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.deploymentEnvironments = model.deploymentEnvironments;
                this.pageNumber = model.pageNumber;
                this.pageSize = model.pageSize;
                this.requestId = model.requestId;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The cross-cloud deployment environments.</p>
             */
            public Builder deploymentEnvironments(java.util.List<DeploymentEnvironments> deploymentEnvironments) {
                this.deploymentEnvironments = deploymentEnvironments;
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
             * <p>The total number of records that meet the query conditions.</p>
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
