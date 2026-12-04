// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link ListCrossRegionReplicationsRequest} extends {@link RequestModel}
 *
 * <p>ListCrossRegionReplicationsRequest</p>
 */
public class ListCrossRegionReplicationsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("backupRegion")
    private String backupRegion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("marker")
    private Long marker;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxItem")
    private Long maxItem;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("pageNumber")
    private Long pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("pageSize")
    private Long pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("projectName")
    private String projectName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tenantId")
    private String tenantId;

    private ListCrossRegionReplicationsRequest(Builder builder) {
        super(builder);
        this.backupRegion = builder.backupRegion;
        this.marker = builder.marker;
        this.maxItem = builder.maxItem;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.projectName = builder.projectName;
        this.tenantId = builder.tenantId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListCrossRegionReplicationsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return backupRegion
     */
    public String getBackupRegion() {
        return this.backupRegion;
    }

    /**
     * @return marker
     */
    public Long getMarker() {
        return this.marker;
    }

    /**
     * @return maxItem
     */
    public Long getMaxItem() {
        return this.maxItem;
    }

    /**
     * @return pageNumber
     */
    public Long getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Long getPageSize() {
        return this.pageSize;
    }

    /**
     * @return projectName
     */
    public String getProjectName() {
        return this.projectName;
    }

    /**
     * @return tenantId
     */
    public String getTenantId() {
        return this.tenantId;
    }

    public static final class Builder extends Request.Builder<ListCrossRegionReplicationsRequest, Builder> {
        private String backupRegion; 
        private Long marker; 
        private Long maxItem; 
        private Long pageNumber; 
        private Long pageSize; 
        private String projectName; 
        private String tenantId; 

        private Builder() {
            super();
        } 

        private Builder(ListCrossRegionReplicationsRequest request) {
            super(request);
            this.backupRegion = request.backupRegion;
            this.marker = request.marker;
            this.maxItem = request.maxItem;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.projectName = request.projectName;
            this.tenantId = request.tenantId;
        } 

        /**
         * <p>The ID of the backup region. If this parameter is omitted or left empty, the query scope includes all backup regions that meet the other conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder backupRegion(String backupRegion) {
            this.putQueryParameter("backupRegion", backupRegion);
            this.backupRegion = backupRegion;
            return this;
        }

        /**
         * <p>A legacy compatibility parameter. You can omit this parameter. Passing a value for this parameter does not change the query start point. Use pageNumber to specify the page number.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder marker(Long marker) {
            this.putQueryParameter("marker", marker);
            this.marker = marker;
            return this;
        }

        /**
         * <p>A legacy compatibility parameter. You can omit this parameter. Passing a value for this parameter does not change the number of entries per page. Use pageSize to specify the number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxItem(Long maxItem) {
            this.putQueryParameter("maxItem", maxItem);
            this.maxItem = maxItem;
            return this;
        }

        /**
         * <p>The page number. Pages start from 1. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Long pageNumber) {
            this.putQueryParameter("pageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The maximum number of tasks to return per page. Default value: 10. The value must be greater than 0. If the value exceeds 50, it is processed as 50.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Long pageSize) {
            this.putQueryParameter("pageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The name of the source MaxCompute project. The name is matched exactly. If this parameter is omitted or left empty, the query scope includes all projects that meet the other conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        public Builder projectName(String projectName) {
            this.putQueryParameter("projectName", projectName);
            this.projectName = projectName;
            return this;
        }

        /**
         * <p>The tenant ID, which is used to filter the replication tasks of the tenant. If this parameter is omitted or left empty, the tenant ID corresponding to the current request identity is used.</p>
         * 
         * <strong>example:</strong>
         * <p>1000000000000000</p>
         */
        public Builder tenantId(String tenantId) {
            this.putQueryParameter("tenantId", tenantId);
            this.tenantId = tenantId;
            return this;
        }

        @Override
        public ListCrossRegionReplicationsRequest build() {
            return new ListCrossRegionReplicationsRequest(this);
        } 

    } 

}
