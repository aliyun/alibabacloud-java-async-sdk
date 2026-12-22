// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ehpcinstant20230701.models;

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
 * {@link ListVpcConnectionsResponseBody} extends {@link TeaModel}
 *
 * <p>ListVpcConnectionsResponseBody</p>
 */
public class ListVpcConnectionsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    @com.aliyun.core.annotation.NameInMap("VpcConnections")
    private java.util.List<VpcConnections> vpcConnections;

    private ListVpcConnectionsResponseBody(Builder builder) {
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
        this.vpcConnections = builder.vpcConnections;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListVpcConnectionsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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

    /**
     * @return vpcConnections
     */
    public java.util.List<VpcConnections> getVpcConnections() {
        return this.vpcConnections;
    }

    public static final class Builder {
        private Integer pageNumber; 
        private Integer pageSize; 
        private String requestId; 
        private Integer totalCount; 
        private java.util.List<VpcConnections> vpcConnections; 

        private Builder() {
        } 

        private Builder(ListVpcConnectionsResponseBody model) {
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
            this.vpcConnections = model.vpcConnections;
        } 

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The page size.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>896D338C-E4F4-41EC-A154-D605E5DE****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of entries that meet the request conditions. This parameter is optional and is not returned by default.</p>
         * 
         * <strong>example:</strong>
         * <p>40</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        /**
         * <p>The array of network connections.</p>
         */
        public Builder vpcConnections(java.util.List<VpcConnections> vpcConnections) {
            this.vpcConnections = vpcConnections;
            return this;
        }

        public ListVpcConnectionsResponseBody build() {
            return new ListVpcConnectionsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListVpcConnectionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListVpcConnectionsResponseBody</p>
     */
    public static class ManagedVpc extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("VpcCidr")
        private String vpcCidr;

        @com.aliyun.core.annotation.NameInMap("VpcId")
        private String vpcId;

        private ManagedVpc(Builder builder) {
            this.vpcCidr = builder.vpcCidr;
            this.vpcId = builder.vpcId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ManagedVpc create() {
            return builder().build();
        }

        /**
         * @return vpcCidr
         */
        public String getVpcCidr() {
            return this.vpcCidr;
        }

        /**
         * @return vpcId
         */
        public String getVpcId() {
            return this.vpcId;
        }

        public static final class Builder {
            private String vpcCidr; 
            private String vpcId; 

            private Builder() {
            } 

            private Builder(ManagedVpc model) {
                this.vpcCidr = model.vpcCidr;
                this.vpcId = model.vpcId;
            } 

            /**
             * <p>The CIDR block of the managed VPC.</p>
             * 
             * <strong>example:</strong>
             * <p>10.0.0.0/8</p>
             */
            public Builder vpcCidr(String vpcCidr) {
                this.vpcCidr = vpcCidr;
                return this;
            }

            /**
             * <p>The ID of the managed VPC.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-xxx</p>
             */
            public Builder vpcId(String vpcId) {
                this.vpcId = vpcId;
                return this;
            }

            public ManagedVpc build() {
                return new ManagedVpc(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListVpcConnectionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListVpcConnectionsResponseBody</p>
     */
    public static class UserVpc extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("VpcCidr")
        private String vpcCidr;

        @com.aliyun.core.annotation.NameInMap("VpcId")
        private String vpcId;

        private UserVpc(Builder builder) {
            this.vpcCidr = builder.vpcCidr;
            this.vpcId = builder.vpcId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UserVpc create() {
            return builder().build();
        }

        /**
         * @return vpcCidr
         */
        public String getVpcCidr() {
            return this.vpcCidr;
        }

        /**
         * @return vpcId
         */
        public String getVpcId() {
            return this.vpcId;
        }

        public static final class Builder {
            private String vpcCidr; 
            private String vpcId; 

            private Builder() {
            } 

            private Builder(UserVpc model) {
                this.vpcCidr = model.vpcCidr;
                this.vpcId = model.vpcId;
            } 

            /**
             * <p>The CIDR block of the user VPC.</p>
             * 
             * <strong>example:</strong>
             * <p>10.0.0.0/8</p>
             */
            public Builder vpcCidr(String vpcCidr) {
                this.vpcCidr = vpcCidr;
                return this;
            }

            /**
             * <p>The ID of the user VPC.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-xxx</p>
             */
            public Builder vpcId(String vpcId) {
                this.vpcId = vpcId;
                return this;
            }

            public UserVpc build() {
                return new UserVpc(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListVpcConnectionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListVpcConnectionsResponseBody</p>
     */
    public static class VpcConnections extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("ManagedVpc")
        private ManagedVpc managedVpc;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("UpdateTime")
        private String updateTime;

        @com.aliyun.core.annotation.NameInMap("UserVpc")
        private UserVpc userVpc;

        @com.aliyun.core.annotation.NameInMap("VpcConnectionId")
        private String vpcConnectionId;

        private VpcConnections(Builder builder) {
            this.createTime = builder.createTime;
            this.description = builder.description;
            this.managedVpc = builder.managedVpc;
            this.name = builder.name;
            this.status = builder.status;
            this.updateTime = builder.updateTime;
            this.userVpc = builder.userVpc;
            this.vpcConnectionId = builder.vpcConnectionId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static VpcConnections create() {
            return builder().build();
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return managedVpc
         */
        public ManagedVpc getManagedVpc() {
            return this.managedVpc;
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

        /**
         * @return updateTime
         */
        public String getUpdateTime() {
            return this.updateTime;
        }

        /**
         * @return userVpc
         */
        public UserVpc getUserVpc() {
            return this.userVpc;
        }

        /**
         * @return vpcConnectionId
         */
        public String getVpcConnectionId() {
            return this.vpcConnectionId;
        }

        public static final class Builder {
            private String createTime; 
            private String description; 
            private ManagedVpc managedVpc; 
            private String name; 
            private String status; 
            private String updateTime; 
            private UserVpc userVpc; 
            private String vpcConnectionId; 

            private Builder() {
            } 

            private Builder(VpcConnections model) {
                this.createTime = model.createTime;
                this.description = model.description;
                this.managedVpc = model.managedVpc;
                this.name = model.name;
                this.status = model.status;
                this.updateTime = model.updateTime;
                this.userVpc = model.userVpc;
                this.vpcConnectionId = model.vpcConnectionId;
            } 

            /**
             * <p>The creation time of the network connection.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-25 16:25:31</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The description of the network connection.</p>
             * 
             * <strong>example:</strong>
             * <p>connection1</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The VPC information on the managed side.</p>
             */
            public Builder managedVpc(ManagedVpc managedVpc) {
                this.managedVpc = managedVpc;
                return this;
            }

            /**
             * <p>The name of the network connection.</p>
             * 
             * <strong>example:</strong>
             * <p>vpcconnection</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The status of the network connection.</p>
             * 
             * <strong>example:</strong>
             * <p>Available</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The update time of the network connection.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-25 16:25:31</p>
             */
            public Builder updateTime(String updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            /**
             * <p>The VPC information on the user side.</p>
             */
            public Builder userVpc(UserVpc userVpc) {
                this.userVpc = userVpc;
                return this;
            }

            /**
             * <p>The ID of the network connection.</p>
             * 
             * <strong>example:</strong>
             * <p>vc-xxx</p>
             */
            public Builder vpcConnectionId(String vpcConnectionId) {
                this.vpcConnectionId = vpcConnectionId;
                return this;
            }

            public VpcConnections build() {
                return new VpcConnections(this);
            } 

        } 

    }
}
