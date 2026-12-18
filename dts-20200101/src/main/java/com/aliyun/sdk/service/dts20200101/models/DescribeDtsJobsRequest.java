// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dts20200101.models;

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
 * {@link DescribeDtsJobsRequest} extends {@link RequestModel}
 *
 * <p>DescribeDtsJobsRequest</p>
 */
public class DescribeDtsJobsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DedicatedClusterId")
    private String dedicatedClusterId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DestProductType")
    private String destProductType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DtsBisLabel")
    private String dtsBisLabel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DtsInstanceId")
    private String dtsInstanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DtsJobId")
    private String dtsJobId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GroupId")
    private String groupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceType")
    private String instanceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("JobType")
    private String jobType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OrderColumn")
    private String orderColumn;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OrderDirection")
    private String orderDirection;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private String ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    @com.aliyun.core.annotation.Validation(maximum = 1000)
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(maximum = 1000, minimum = 1)
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Params")
    private String params;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Region")
    private String region;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SrcProductType")
    private String srcProductType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Tags")
    private String tags;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Type")
    private String type;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WithoutDbList")
    private Boolean withoutDbList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ZeroEtlJob")
    private Boolean zeroEtlJob;

    private DescribeDtsJobsRequest(Builder builder) {
        super(builder);
        this.dedicatedClusterId = builder.dedicatedClusterId;
        this.destProductType = builder.destProductType;
        this.dtsBisLabel = builder.dtsBisLabel;
        this.dtsInstanceId = builder.dtsInstanceId;
        this.dtsJobId = builder.dtsJobId;
        this.groupId = builder.groupId;
        this.instanceId = builder.instanceId;
        this.instanceType = builder.instanceType;
        this.jobType = builder.jobType;
        this.orderColumn = builder.orderColumn;
        this.orderDirection = builder.orderDirection;
        this.ownerId = builder.ownerId;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.params = builder.params;
        this.region = builder.region;
        this.regionId = builder.regionId;
        this.resourceGroupId = builder.resourceGroupId;
        this.srcProductType = builder.srcProductType;
        this.status = builder.status;
        this.tags = builder.tags;
        this.type = builder.type;
        this.withoutDbList = builder.withoutDbList;
        this.zeroEtlJob = builder.zeroEtlJob;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeDtsJobsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dedicatedClusterId
     */
    public String getDedicatedClusterId() {
        return this.dedicatedClusterId;
    }

    /**
     * @return destProductType
     */
    public String getDestProductType() {
        return this.destProductType;
    }

    /**
     * @return dtsBisLabel
     */
    public String getDtsBisLabel() {
        return this.dtsBisLabel;
    }

    /**
     * @return dtsInstanceId
     */
    public String getDtsInstanceId() {
        return this.dtsInstanceId;
    }

    /**
     * @return dtsJobId
     */
    public String getDtsJobId() {
        return this.dtsJobId;
    }

    /**
     * @return groupId
     */
    public String getGroupId() {
        return this.groupId;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return instanceType
     */
    public String getInstanceType() {
        return this.instanceType;
    }

    /**
     * @return jobType
     */
    public String getJobType() {
        return this.jobType;
    }

    /**
     * @return orderColumn
     */
    public String getOrderColumn() {
        return this.orderColumn;
    }

    /**
     * @return orderDirection
     */
    public String getOrderDirection() {
        return this.orderDirection;
    }

    /**
     * @return ownerId
     */
    public String getOwnerId() {
        return this.ownerId;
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
     * @return params
     */
    public String getParams() {
        return this.params;
    }

    /**
     * @return region
     */
    public String getRegion() {
        return this.region;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    /**
     * @return srcProductType
     */
    public String getSrcProductType() {
        return this.srcProductType;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return tags
     */
    public String getTags() {
        return this.tags;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    /**
     * @return withoutDbList
     */
    public Boolean getWithoutDbList() {
        return this.withoutDbList;
    }

    /**
     * @return zeroEtlJob
     */
    public Boolean getZeroEtlJob() {
        return this.zeroEtlJob;
    }

    public static final class Builder extends Request.Builder<DescribeDtsJobsRequest, Builder> {
        private String dedicatedClusterId; 
        private String destProductType; 
        private String dtsBisLabel; 
        private String dtsInstanceId; 
        private String dtsJobId; 
        private String groupId; 
        private String instanceId; 
        private String instanceType; 
        private String jobType; 
        private String orderColumn; 
        private String orderDirection; 
        private String ownerId; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String params; 
        private String region; 
        private String regionId; 
        private String resourceGroupId; 
        private String srcProductType; 
        private String status; 
        private String tags; 
        private String type; 
        private Boolean withoutDbList; 
        private Boolean zeroEtlJob; 

        private Builder() {
            super();
        } 

        private Builder(DescribeDtsJobsRequest request) {
            super(request);
            this.dedicatedClusterId = request.dedicatedClusterId;
            this.destProductType = request.destProductType;
            this.dtsBisLabel = request.dtsBisLabel;
            this.dtsInstanceId = request.dtsInstanceId;
            this.dtsJobId = request.dtsJobId;
            this.groupId = request.groupId;
            this.instanceId = request.instanceId;
            this.instanceType = request.instanceType;
            this.jobType = request.jobType;
            this.orderColumn = request.orderColumn;
            this.orderDirection = request.orderDirection;
            this.ownerId = request.ownerId;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.params = request.params;
            this.region = request.region;
            this.regionId = request.regionId;
            this.resourceGroupId = request.resourceGroupId;
            this.srcProductType = request.srcProductType;
            this.status = request.status;
            this.tags = request.tags;
            this.type = request.type;
            this.withoutDbList = request.withoutDbList;
            this.zeroEtlJob = request.zeroEtlJob;
        } 

        /**
         * <p>The ID of the DTS dedicated cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>dtscluster_atyl3b5214uk***</p>
         */
        public Builder dedicatedClusterId(String dedicatedClusterId) {
            this.putQueryParameter("DedicatedClusterId", dedicatedClusterId);
            this.dedicatedClusterId = dedicatedClusterId;
            return this;
        }

        /**
         * <p>The type of the destination database instance.</p>
         * 
         * <strong>example:</strong>
         * <p>RDS</p>
         */
        public Builder destProductType(String destProductType) {
            this.putQueryParameter("DestProductType", destProductType);
            this.destProductType = destProductType;
            return this;
        }

        /**
         * <p>The environment tag of the DTS instance. Valid values:</p>
         * <ul>
         * <li><strong>normal</strong>: Normal.</li>
         * <li><strong>online</strong>: Online.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>normal</p>
         */
        public Builder dtsBisLabel(String dtsBisLabel) {
            this.putQueryParameter("DtsBisLabel", dtsBisLabel);
            this.dtsBisLabel = dtsBisLabel;
            return this;
        }

        /**
         * <p>The ID of the data migration, data synchronization, or change tracking instance.</p>
         * <blockquote>
         * <p>Separate multiple instance IDs with commas (,). Make sure that the <strong>JobType</strong> parameter is set as expected.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>dtsi03e3zty16i****</p>
         */
        public Builder dtsInstanceId(String dtsInstanceId) {
            this.putQueryParameter("DtsInstanceId", dtsInstanceId);
            this.dtsInstanceId = dtsInstanceId;
            return this;
        }

        /**
         * <p>The ID of the data migration, data synchronization, or change tracking task.</p>
         * <blockquote>
         * <ul>
         * <li>Separate multiple task IDs with commas (,). Make sure that the <strong>JobType</strong> parameter is set as expected.</li>
         * </ul>
         * </blockquote>
         * <ul>
         * <li>This parameter does not fully support exact filtering by DtsJobId. To query the details of a single task by DtsJobId, call the <a href="https://help.aliyun.com/document_detail/208925.html">DescribeDtsJobDetail</a> operation.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>qa110wq5r93hb49</p>
         */
        public Builder dtsJobId(String dtsJobId) {
            this.putQueryParameter("DtsJobId", dtsJobId);
            this.dtsJobId = dtsJobId;
            return this;
        }

        /**
         * <p>The ID of the DTS task.</p>
         * <blockquote>
         * <p>Generally, you do not need to specify this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>pk13r731m****</p>
         */
        public Builder groupId(String groupId) {
            this.putQueryParameter("GroupId", groupId);
            this.groupId = groupId;
            return this;
        }

        /**
         * <p>The ID of the source or destination database instance corresponding to the <strong>InstanceType</strong> request parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-bp1966yuut4w3****</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The type of the source or destination database instance.</p>
         * 
         * <strong>example:</strong>
         * <p>RDS</p>
         */
        public Builder instanceType(String instanceType) {
            this.putQueryParameter("InstanceType", instanceType);
            this.instanceType = instanceType;
            return this;
        }

        /**
         * <p>The task type of the DTS instance. Valid values:</p>
         * <ul>
         * <li><strong>MIGRATION</strong>: Data migration (default).</li>
         * <li><strong>SYNC</strong>: Data synchronization.</li>
         * <li><strong>SUBSCRIBE</strong>: Change tracking.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>MIGRATION</p>
         */
        public Builder jobType(String jobType) {
            this.putQueryParameter("JobType", jobType);
            this.jobType = jobType;
            return this;
        }

        /**
         * <p>Specifies the sorting basis for the instances when the response contains multiple DTS instances. Valid values:</p>
         * <ul>
         * <li><strong>CreateTime</strong>: Sorts by the creation time of the tasks.</li>
         * <li><strong>FinishTime</strong>: Sorts by the completion time of the tasks.</li>
         * <li><strong>duLimit</strong> (dedicated cluster tasks): Sorts by the upper limit of DUs used by the DTS tasks. This value is supported only for dedicated clusters.</li>
         * </ul>
         * <blockquote>
         * <p>You can also specify the <strong>OrderDirection</strong> parameter to set the sort order to ascending or descending.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>CreateTime</p>
         */
        public Builder orderColumn(String orderColumn) {
            this.putQueryParameter("OrderColumn", orderColumn);
            this.orderColumn = orderColumn;
            return this;
        }

        /**
         * <p>Specifies the sort order of the instances. Valid values:</p>
         * <ul>
         * <li><strong>ASC</strong>: Ascending order.</li>
         * <li><strong>DESC</strong>: Descending order (default).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ASC</p>
         */
        public Builder orderDirection(String orderDirection) {
            this.putQueryParameter("OrderDirection", orderDirection);
            this.orderDirection = orderDirection;
            return this;
        }

        /**
         * OwnerId.
         */
        public Builder ownerId(String ownerId) {
            this.putQueryParameter("OwnerId", ownerId);
            this.ownerId = ownerId;
            return this;
        }

        /**
         * <p>The page number. The value must be greater than <strong>0</strong> and cannot exceed the maximum value of the Integer data type. Default value: <strong>1</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putQueryParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page. Valid values: <strong>10</strong>, <strong>20</strong>, and <strong>30</strong>. Default value: <strong>20</strong>. Maximum value: <strong>30</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The specific content of the query condition.</p>
         * <blockquote>
         * <p>You must specify the <strong>Type</strong> parameter in advance to define the query condition.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>dtspk3f13r731m****</p>
         */
        public Builder params(String params) {
            this.putQueryParameter("Params", params);
            this.params = params;
            return this;
        }

        /**
         * <p>The region where the DTS instance resides. For more information, see <a href="https://help.aliyun.com/document_detail/141033.html">Supported regions</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder region(String region) {
            this.putQueryParameter("Region", region);
            this.region = region;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong> This parameter is deprecated.</p>
         * 
         * <strong>example:</strong>
         * <p>None</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The ID of the resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acfmzawhxxc****</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.putQueryParameter("ResourceGroupId", resourceGroupId);
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The type of the source database instance.</p>
         * 
         * <strong>example:</strong>
         * <p>RDS</p>
         */
        public Builder srcProductType(String srcProductType) {
            this.putQueryParameter("SrcProductType", srcProductType);
            this.srcProductType = srcProductType;
            return this;
        }

        /**
         * <p>The status of the DTS instance. Valid values:</p>
         * <p>Status of a data migration task:</p>
         * <ul>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Prechecking</strong>: Prechecking.</li>
         * <li><strong>PrecheckFailed</strong>: Precheck failed.</li>
         * <li><strong>PreCheckPass</strong>: Precheck passed.</li>
         * <li><strong>NotConfigured</strong>: Not configured.</li>
         * <li><strong>Migrating</strong>: Migrating.</li>
         * <li><strong>Suspending</strong>: Suspending.</li>
         * <li><strong>MigrationFailed</strong>: Migration failed.</li>
         * <li><strong>Finished</strong>: Completed.</li>
         * <li><strong>Retrying</strong>: Retrying.</li>
         * <li><strong>Upgrade</strong>: Upgrading.</li>
         * <li><strong>Locked</strong>: Locked.</li>
         * <li><strong>Downgrade</strong>: Downgrading.</li>
         * </ul>
         * <p>Status of a data synchronization task:</p>
         * <ul>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Prechecking</strong>: Prechecking.</li>
         * <li><strong>PrecheckFailed</strong>: Precheck failed.</li>
         * <li><strong>PreCheckPass</strong>: Precheck passed.</li>
         * <li><strong>NotConfigured</strong>: Not configured.</li>
         * <li><strong>Initializing</strong>: Initial synchronization in progress.</li>
         * <li><strong>InitializeFailed</strong>: Initial synchronization failed.</li>
         * <li><strong>Synchronizing</strong>: Synchronizing.</li>
         * <li><strong>Failed</strong>: Synchronization failed.</li>
         * <li><strong>Suspending</strong>: Suspending.</li>
         * <li><strong>Modifying</strong>: Modifying synchronization objects.</li>
         * <li><strong>Finished</strong>: Completed.</li>
         * <li><strong>Retrying</strong>: Retrying.</li>
         * <li><strong>Upgrade</strong>: Upgrading.</li>
         * <li><strong>Locked</strong>: Locked.</li>
         * <li><strong>Downgrade</strong>: Downgrading.</li>
         * </ul>
         * <p>Status of a change tracking task:</p>
         * <ul>
         * <li><strong>NotConfigured</strong>: Not configured.</li>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Prechecking</strong>: Prechecking.</li>
         * <li><strong>PrecheckFailed</strong>: Precheck failed.</li>
         * <li><strong>PreCheckPass</strong>: Precheck passed.</li>
         * <li><strong>Starting</strong>: Starting.</li>
         * <li><strong>Normal</strong>: Normal.</li>
         * <li><strong>Retrying</strong>: Retrying.</li>
         * <li><strong>Abnormal</strong>: Abnormal.</li>
         * <li><strong>Upgrade</strong>: Upgrading.</li>
         * <li><strong>Locked</strong>: Locked.</li>
         * <li><strong>Downgrade</strong>: Downgrading.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Migrating</p>
         */
        public Builder status(String status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        /**
         * <p>The tag search condition in JSON format.</p>
         * <blockquote>
         * <p>You can call the <strong>ListTagResources</strong> operation to query the keys and values of tags.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>[     {         &quot;key&quot;: &quot;testK&quot;,         &quot;value&quot;: &quot;testV&quot;     }  ]</p>
         */
        public Builder tags(String tags) {
            this.putQueryParameter("Tags", tags);
            this.tags = tags;
            return this;
        }

        /**
         * <p>Specifies the query condition. Valid values:</p>
         * <ul>
         * <li><strong>instance</strong>: queries by DTS instance ID.</li>
         * <li><strong>name</strong>: queries by DTS instance name. Fuzzy match is supported.</li>
         * <li><strong>srcRds</strong>: queries by the ID of the source RDS instance.</li>
         * <li><strong>rds</strong>: queries by the ID of the destination RDS instance.</li>
         * </ul>
         * <blockquote>
         * <p>You must specify the <strong>Params</strong> parameter to define the specific content of the query condition.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>instance</p>
         */
        public Builder type(String type) {
            this.putQueryParameter("Type", type);
            this.type = type;
            return this;
        }

        /**
         * <p>Specifies whether to exclude task objects from the response parameters (the <strong>DbObject</strong> parameter is not returned). Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes. The <strong>DbObject</strong> parameter is not included in the response.</li>
         * <li><strong>false</strong>: No. The <strong>DbObject</strong> parameter is included in the response, which can improve the response speed of the operation.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder withoutDbList(Boolean withoutDbList) {
            this.putQueryParameter("WithoutDbList", withoutDbList);
            this.withoutDbList = withoutDbList;
            return this;
        }

        /**
         * <p>Specifies whether the task is a seamless integration (Zero-ETL) task. Valid values:</p>
         * <ul>
         * <li><strong>false</strong>: No.</li>
         * <li><strong>true</strong>: Yes.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder zeroEtlJob(Boolean zeroEtlJob) {
            this.putQueryParameter("ZeroEtlJob", zeroEtlJob);
            this.zeroEtlJob = zeroEtlJob;
            return this;
        }

        @Override
        public DescribeDtsJobsRequest build() {
            return new DescribeDtsJobsRequest(this);
        } 

    } 

}
