// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.polardb20170801.models;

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
 * {@link DescribeDBClusterBranchesResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeDBClusterBranchesResponseBody</p>
 */
public class DescribeDBClusterBranchesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("BranchEnabled")
    private Boolean branchEnabled;

    @com.aliyun.core.annotation.NameInMap("ConnectionPoolDisabled")
    private Boolean connectionPoolDisabled;

    @com.aliyun.core.annotation.NameInMap("DBClusterId")
    private String DBClusterId;

    @com.aliyun.core.annotation.NameInMap("Items")
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Long totalCount;

    private DescribeDBClusterBranchesResponseBody(Builder builder) {
        this.branchEnabled = builder.branchEnabled;
        this.connectionPoolDisabled = builder.connectionPoolDisabled;
        this.DBClusterId = builder.DBClusterId;
        this.items = builder.items;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.status = builder.status;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeDBClusterBranchesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return branchEnabled
     */
    public Boolean getBranchEnabled() {
        return this.branchEnabled;
    }

    /**
     * @return connectionPoolDisabled
     */
    public Boolean getConnectionPoolDisabled() {
        return this.connectionPoolDisabled;
    }

    /**
     * @return DBClusterId
     */
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    /**
     * @return items
     */
    public java.util.List<Items> getItems() {
        return this.items;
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
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return totalCount
     */
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private Boolean branchEnabled; 
        private Boolean connectionPoolDisabled; 
        private String DBClusterId; 
        private java.util.List<Items> items; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String requestId; 
        private String status; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(DescribeDBClusterBranchesResponseBody model) {
            this.branchEnabled = model.branchEnabled;
            this.connectionPoolDisabled = model.connectionPoolDisabled;
            this.DBClusterId = model.DBClusterId;
            this.items = model.items;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.status = model.status;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>Indicates whether the branch feature is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder branchEnabled(Boolean branchEnabled) {
            this.branchEnabled = branchEnabled;
            return this;
        }

        /**
         * <p>Indicates whether the proxy connection pool is disabled due to the branch feature.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder connectionPoolDisabled(Boolean connectionPoolDisabled) {
            this.connectionPoolDisabled = connectionPoolDisabled;
            return this;
        }

        /**
         * <p>The ID of the PolarDB for MySQL cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>pc-bp1example</p>
         */
        public Builder DBClusterId(String DBClusterId) {
            this.DBClusterId = DBClusterId;
            return this;
        }

        /**
         * <p>This field is returned only when StatusOnly is set to false. An empty array in list mode has a different meaning from the absence of this field in status mode.</p>
         */
        public Builder items(java.util.List<Items> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>This field is returned only in branch list mode. It is not returned in status query mode.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>This field is returned only in branch list mode. It is not returned in status query mode.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>F45FFACC-8A34-4D8C-8D98-4313C73D3529</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The status of the branch feature. Valid values: ON, OFF, and UNKNOWN. ON indicates that the feature is enabled. OFF indicates that the feature is disabled. UNKNOWN indicates that the control status cannot be determined. The backend status is retained, and UNKNOWN is not converted to OFF.</p>
         * 
         * <strong>example:</strong>
         * <p>ON</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>This field is returned only in branch list mode. It is not returned in status query mode.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeDBClusterBranchesResponseBody build() {
            return new DescribeDBClusterBranchesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeDBClusterBranchesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDBClusterBranchesResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BranchName")
        private String branchName;

        private Items(Builder builder) {
            this.branchName = builder.branchName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return branchName
         */
        public String getBranchName() {
            return this.branchName;
        }

        public static final class Builder {
            private String branchName; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.branchName = model.branchName;
            } 

            /**
             * <p>The branch name. The name and letter case returned by the backend are retained.</p>
             * 
             * <strong>example:</strong>
             * <p>dev</p>
             */
            public Builder branchName(String branchName) {
                this.branchName = branchName;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
}
