// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.adb20211201.models;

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
 * {@link ListEdgeEvidenceRequest} extends {@link RequestModel}
 *
 * <p>ListEdgeEvidenceRequest</p>
 */
public class ListEdgeEvidenceRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AfterProcessId")
    private String afterProcessId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBClusterId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String DBClusterId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(maximum = 100, minimum = 1)
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceObjectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sourceObjectName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetObjectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String targetObjectName;

    private ListEdgeEvidenceRequest(Builder builder) {
        super(builder);
        this.afterProcessId = builder.afterProcessId;
        this.DBClusterId = builder.DBClusterId;
        this.pageSize = builder.pageSize;
        this.regionId = builder.regionId;
        this.sourceObjectName = builder.sourceObjectName;
        this.targetObjectName = builder.targetObjectName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListEdgeEvidenceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return afterProcessId
     */
    public String getAfterProcessId() {
        return this.afterProcessId;
    }

    /**
     * @return DBClusterId
     */
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return sourceObjectName
     */
    public String getSourceObjectName() {
        return this.sourceObjectName;
    }

    /**
     * @return targetObjectName
     */
    public String getTargetObjectName() {
        return this.targetObjectName;
    }

    public static final class Builder extends Request.Builder<ListEdgeEvidenceRequest, Builder> {
        private String afterProcessId; 
        private String DBClusterId; 
        private Integer pageSize; 
        private String regionId; 
        private String sourceObjectName; 
        private String targetObjectName; 

        private Builder() {
            super();
        } 

        private Builder(ListEdgeEvidenceRequest request) {
            super(request);
            this.afterProcessId = request.afterProcessId;
            this.DBClusterId = request.DBClusterId;
            this.pageSize = request.pageSize;
            this.regionId = request.regionId;
            this.sourceObjectName = request.sourceObjectName;
            this.targetObjectName = request.targetObjectName;
        } 

        /**
         * <p>The pagination cursor. Do not specify this parameter for the first query. For subsequent queries, specify the NextProcessId returned from the previous page. The result does not include the evidence corresponding to the cursor.</p>
         * 
         * <strong>example:</strong>
         * <p>202608061300000000</p>
         */
        public Builder afterProcessId(String afterProcessId) {
            this.putQueryParameter("AfterProcessId", afterProcessId);
            this.afterProcessId = afterProcessId;
            return this;
        }

        /**
         * <p>The ID of the AnalyticDB for MySQL Data Lakehouse Edition cluster for which you want to query lineage information.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>amv-bp1d8lbdj22rx****</p>
         */
        public Builder DBClusterId(String DBClusterId) {
            this.putQueryParameter("DBClusterId", DBClusterId);
            this.DBClusterId = DBClusterId;
            return this;
        }

        /**
         * <p>The maximum number of evidence records to return per page. Valid values: 1 to 100. Default value: 20.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The ID of the region where the target cluster resides. You can call DescribeRegions to query supported regions.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The canonical physical identifier of the source object. Use the SourceObjectName and TargetObjectName of the same relationship returned by GetLineageEdges.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>TABLE.adb.123456</p>
         */
        public Builder sourceObjectName(String sourceObjectName) {
            this.putQueryParameter("SourceObjectName", sourceObjectName);
            this.sourceObjectName = sourceObjectName;
            return this;
        }

        /**
         * <p>The canonical physical identifier of the target object. The source object points to the target object. Keep the direction consistent when you query the lineage.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>TABLE.adb.654321</p>
         */
        public Builder targetObjectName(String targetObjectName) {
            this.putQueryParameter("TargetObjectName", targetObjectName);
            this.targetObjectName = targetObjectName;
            return this;
        }

        @Override
        public ListEdgeEvidenceRequest build() {
            return new ListEdgeEvidenceRequest(this);
        } 

    } 

}
