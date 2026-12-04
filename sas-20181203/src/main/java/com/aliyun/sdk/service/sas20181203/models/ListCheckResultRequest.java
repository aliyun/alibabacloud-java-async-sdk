// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link ListCheckResultRequest} extends {@link RequestModel}
 *
 * <p>ListCheckResultRequest</p>
 */
public class ListCheckResultRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CheckIds")
    private java.util.List<Long> checkIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CheckKey")
    private String checkKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CheckTypes")
    private java.util.List<String> checkTypes;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ConfigIds")
    private java.util.List<String> configIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    private Integer currentPage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CustomParam")
    private Boolean customParam;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceIds")
    private java.util.List<String> instanceIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceTypes")
    private java.util.List<String> instanceTypes;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LastCheckTimeEnd")
    private Long lastCheckTimeEnd;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LastCheckTimeStart")
    private Long lastCheckTimeStart;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OperationTypes")
    private java.util.List<String> operationTypes;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(maximum = 100)
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RequirementIds")
    private java.util.List<Long> requirementIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RiskLevels")
    private java.util.List<String> riskLevels;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SortTypes")
    private java.util.List<String> sortTypes;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StandardIds")
    private java.util.List<Long> standardIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Statuses")
    private java.util.List<String> statuses;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TaskSources")
    private java.util.List<String> taskSources;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Types")
    private java.util.List<String> types;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Vendors")
    private java.util.List<String> vendors;

    private ListCheckResultRequest(Builder builder) {
        super(builder);
        this.checkIds = builder.checkIds;
        this.checkKey = builder.checkKey;
        this.checkTypes = builder.checkTypes;
        this.configIds = builder.configIds;
        this.currentPage = builder.currentPage;
        this.customParam = builder.customParam;
        this.instanceIds = builder.instanceIds;
        this.instanceTypes = builder.instanceTypes;
        this.lang = builder.lang;
        this.lastCheckTimeEnd = builder.lastCheckTimeEnd;
        this.lastCheckTimeStart = builder.lastCheckTimeStart;
        this.operationTypes = builder.operationTypes;
        this.pageSize = builder.pageSize;
        this.regionId = builder.regionId;
        this.requirementIds = builder.requirementIds;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.riskLevels = builder.riskLevels;
        this.sortTypes = builder.sortTypes;
        this.standardIds = builder.standardIds;
        this.statuses = builder.statuses;
        this.taskSources = builder.taskSources;
        this.types = builder.types;
        this.vendors = builder.vendors;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListCheckResultRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return checkIds
     */
    public java.util.List<Long> getCheckIds() {
        return this.checkIds;
    }

    /**
     * @return checkKey
     */
    public String getCheckKey() {
        return this.checkKey;
    }

    /**
     * @return checkTypes
     */
    public java.util.List<String> getCheckTypes() {
        return this.checkTypes;
    }

    /**
     * @return configIds
     */
    public java.util.List<String> getConfigIds() {
        return this.configIds;
    }

    /**
     * @return currentPage
     */
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    /**
     * @return customParam
     */
    public Boolean getCustomParam() {
        return this.customParam;
    }

    /**
     * @return instanceIds
     */
    public java.util.List<String> getInstanceIds() {
        return this.instanceIds;
    }

    /**
     * @return instanceTypes
     */
    public java.util.List<String> getInstanceTypes() {
        return this.instanceTypes;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return lastCheckTimeEnd
     */
    public Long getLastCheckTimeEnd() {
        return this.lastCheckTimeEnd;
    }

    /**
     * @return lastCheckTimeStart
     */
    public Long getLastCheckTimeStart() {
        return this.lastCheckTimeStart;
    }

    /**
     * @return operationTypes
     */
    public java.util.List<String> getOperationTypes() {
        return this.operationTypes;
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
     * @return requirementIds
     */
    public java.util.List<Long> getRequirementIds() {
        return this.requirementIds;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return riskLevels
     */
    public java.util.List<String> getRiskLevels() {
        return this.riskLevels;
    }

    /**
     * @return sortTypes
     */
    public java.util.List<String> getSortTypes() {
        return this.sortTypes;
    }

    /**
     * @return standardIds
     */
    public java.util.List<Long> getStandardIds() {
        return this.standardIds;
    }

    /**
     * @return statuses
     */
    public java.util.List<String> getStatuses() {
        return this.statuses;
    }

    /**
     * @return taskSources
     */
    public java.util.List<String> getTaskSources() {
        return this.taskSources;
    }

    /**
     * @return types
     */
    public java.util.List<String> getTypes() {
        return this.types;
    }

    /**
     * @return vendors
     */
    public java.util.List<String> getVendors() {
        return this.vendors;
    }

    public static final class Builder extends Request.Builder<ListCheckResultRequest, Builder> {
        private java.util.List<Long> checkIds; 
        private String checkKey; 
        private java.util.List<String> checkTypes; 
        private java.util.List<String> configIds; 
        private Integer currentPage; 
        private Boolean customParam; 
        private java.util.List<String> instanceIds; 
        private java.util.List<String> instanceTypes; 
        private String lang; 
        private Long lastCheckTimeEnd; 
        private Long lastCheckTimeStart; 
        private java.util.List<String> operationTypes; 
        private Integer pageSize; 
        private String regionId; 
        private java.util.List<Long> requirementIds; 
        private Long resourceDirectoryAccountId; 
        private java.util.List<String> riskLevels; 
        private java.util.List<String> sortTypes; 
        private java.util.List<Long> standardIds; 
        private java.util.List<String> statuses; 
        private java.util.List<String> taskSources; 
        private java.util.List<String> types; 
        private java.util.List<String> vendors; 

        private Builder() {
            super();
        } 

        private Builder(ListCheckResultRequest request) {
            super(request);
            this.checkIds = request.checkIds;
            this.checkKey = request.checkKey;
            this.checkTypes = request.checkTypes;
            this.configIds = request.configIds;
            this.currentPage = request.currentPage;
            this.customParam = request.customParam;
            this.instanceIds = request.instanceIds;
            this.instanceTypes = request.instanceTypes;
            this.lang = request.lang;
            this.lastCheckTimeEnd = request.lastCheckTimeEnd;
            this.lastCheckTimeStart = request.lastCheckTimeStart;
            this.operationTypes = request.operationTypes;
            this.pageSize = request.pageSize;
            this.regionId = request.regionId;
            this.requirementIds = request.requirementIds;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.riskLevels = request.riskLevels;
            this.sortTypes = request.sortTypes;
            this.standardIds = request.standardIds;
            this.statuses = request.statuses;
            this.taskSources = request.taskSources;
            this.types = request.types;
            this.vendors = request.vendors;
        } 

        /**
         * <p>The list of check item IDs.</p>
         */
        public Builder checkIds(java.util.List<Long> checkIds) {
            this.putQueryParameter("CheckIds", checkIds);
            this.checkIds = checkIds;
            return this;
        }

        /**
         * <p>The keyword for fuzzy search of check items.</p>
         * 
         * <strong>example:</strong>
         * <p>OSS</p>
         */
        public Builder checkKey(String checkKey) {
            this.putQueryParameter("CheckKey", checkKey);
            this.checkKey = checkKey;
            return this;
        }

        /**
         * <p>The source type of the Threat Detection Service check item.</p>
         */
        public Builder checkTypes(java.util.List<String> checkTypes) {
            this.putQueryParameter("CheckTypes", checkTypes);
            this.checkTypes = checkTypes;
            return this;
        }

        /**
         * <p>The list of policy IDs.</p>
         */
        public Builder configIds(java.util.List<String> configIds) {
            this.putQueryParameter("ConfigIds", configIds);
            this.configIds = configIds;
            return this;
        }

        /**
         * <p>The page number of the current page for a paging query.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder currentPage(Integer currentPage) {
            this.putQueryParameter("CurrentPage", currentPage);
            this.currentPage = currentPage;
            return this;
        }

        /**
         * <p>Specifies whether the check item supports custom parameters. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Supported.</li>
         * <li><strong>false</strong>: Not supported.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder customParam(Boolean customParam) {
            this.putQueryParameter("CustomParam", customParam);
            this.customParam = customParam;
            return this;
        }

        /**
         * <p>The instance IDs of the cloud services to query. Separate multiple instance IDs with commas (,).</p>
         */
        public Builder instanceIds(java.util.List<String> instanceIds) {
            this.putQueryParameter("InstanceIds", instanceIds);
            this.instanceIds = instanceIds;
            return this;
        }

        /**
         * <p>The asset types of the cloud services. Valid values:</p>
         * <ul>
         * <li><strong>ECS</strong>: Elastic Compute Service (ECS) server.</li>
         * <li><strong>SLB</strong>: load balancing.</li>
         * <li><strong>RDS</strong>: RDS database.</li>
         * <li><strong>MONGODB</strong>: MongoDB database.</li>
         * <li><strong>KVSTORE</strong>: Redis database.</li>
         * <li><strong>ACR</strong>: Container Registry.</li>
         * <li><strong>CSK</strong>: Container Service for Kubernetes.</li>
         * <li><strong>VPC</strong>: Virtual Private Cloud (VPC).</li>
         * <li><strong>ACTIONTRAIL</strong>: ActionTrail.</li>
         * <li><strong>CDN</strong>: Content Delivery Network (CDN).</li>
         * <li><strong>CAS</strong>: Certificate Management Service.</li>
         * <li><strong>RDC</strong>: Apsara Devops.</li>
         * <li><strong>RAM</strong>: Resource Access Management (RAM).</li>
         * <li><strong>DDOS</strong>: distributed deny of service.</li>
         * <li><strong>WAF</strong>: Web Application Firewall (WAF).</li>
         * <li><strong>OSS</strong>: Object Storage Service (OSS).</li>
         * <li><strong>POLARDB</strong>: PolarDB.</li>
         * <li><strong>POSTGRESQL</strong>: PostgreSQL.</li>
         * <li><strong>MSE</strong>: Microservices Engine (MSE).</li>
         * <li><strong>NAS</strong>: File Storage NAS.</li>
         * <li><strong>SDDP</strong>: Data Security Center.</li>
         * <li><strong>EIP</strong>: Elastic IP Address (EIP).</li>
         * </ul>
         */
        public Builder instanceTypes(java.util.List<String> instanceTypes) {
            this.putQueryParameter("InstanceTypes", instanceTypes);
            this.instanceTypes = instanceTypes;
            return this;
        }

        /**
         * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese.</li>
         * <li><strong>en</strong>: English.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The end time for the last check filter.</p>
         * 
         * <strong>example:</strong>
         * <p>1794153700000</p>
         */
        public Builder lastCheckTimeEnd(Long lastCheckTimeEnd) {
            this.putQueryParameter("LastCheckTimeEnd", lastCheckTimeEnd);
            this.lastCheckTimeEnd = lastCheckTimeEnd;
            return this;
        }

        /**
         * <p>The start time for the last check filter.</p>
         * 
         * <strong>example:</strong>
         * <p>1794153600000</p>
         */
        public Builder lastCheckTimeStart(Long lastCheckTimeStart) {
            this.putQueryParameter("LastCheckTimeStart", lastCheckTimeStart);
            this.lastCheckTimeStart = lastCheckTimeStart;
            return this;
        }

        /**
         * <p>Specifies whether repair is supported. Valid values:</p>
         * <ul>
         * <li><strong>SUPPORT_REPAIR</strong>: Supported.</li>
         * <li><strong>NOT_SUPPORT_REPAIR</strong>: Not supported.</li>
         * </ul>
         */
        public Builder operationTypes(java.util.List<String> operationTypes) {
            this.putQueryParameter("OperationTypes", operationTypes);
            this.operationTypes = operationTypes;
            return this;
        }

        /**
         * <p>The maximum number of entries per page for a paging query. Maximum value: 100.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The region ID of the instance. Valid values:</p>
         * <ul>
         * <li><strong>cn-hangzhou</strong>: China (Hangzhou).</li>
         * <li><strong>ap-southeast-1</strong>: Singapore.</li>
         * </ul>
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
         * <p>The list of requirement IDs.</p>
         */
        public Builder requirementIds(java.util.List<Long> requirementIds) {
            this.putQueryParameter("RequirementIds", requirementIds);
            this.requirementIds = requirementIds;
            return this;
        }

        /**
         * <p>The ID of the resource folder member accounts (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The risk levels of the check items. Separate multiple risk levels with commas (,). Valid values:</p>
         * <ul>
         * <li><strong>HIGH</strong>: High.</li>
         * <li><strong>MEDIUM</strong>: Medium.</li>
         * <li><strong>LOW</strong>: Low.</li>
         * </ul>
         */
        public Builder riskLevels(java.util.List<String> riskLevels) {
            this.putQueryParameter("RiskLevels", riskLevels);
            this.riskLevels = riskLevels;
            return this;
        }

        /**
         * <p>The sort type for check items. Valid values:</p>
         * <ul>
         * <li><strong>RISK_LEVEL</strong>: Risk level.</li>
         * <li><strong>STATUS</strong>: Check item status.</li>
         * </ul>
         */
        public Builder sortTypes(java.util.List<String> sortTypes) {
            this.putQueryParameter("SortTypes", sortTypes);
            this.sortTypes = sortTypes;
            return this;
        }

        /**
         * <p>The list of standard IDs.</p>
         */
        public Builder standardIds(java.util.List<Long> standardIds) {
            this.putQueryParameter("StandardIds", standardIds);
            this.standardIds = standardIds;
            return this;
        }

        /**
         * <p>The list of check item statuses. Separate multiple statuses with commas (,). Valid values:</p>
         * <ul>
         * <li><strong>PASS</strong>: Passed.</li>
         * <li><strong>NOT_PASS</strong>: Not passed.</li>
         * <li><strong>CHECKING</strong>: Checking.</li>
         * <li><strong>NOT_CHECK</strong>: Not checked.</li>
         * <li><strong>WHITELIST</strong>: Whitelisted.</li>
         * <li><strong>FAILED</strong>: Failed.</li>
         * </ul>
         */
        public Builder statuses(java.util.List<String> statuses) {
            this.putQueryParameter("Statuses", statuses);
            this.statuses = statuses;
            return this;
        }

        /**
         * <p>Deletes the custom category in custom check items.</p>
         */
        public Builder taskSources(java.util.List<String> taskSources) {
            this.putQueryParameter("TaskSources", taskSources);
            this.taskSources = taskSources;
            return this;
        }

        /**
         * <p>The list of check standard types.</p>
         */
        public Builder types(java.util.List<String> types) {
            this.putQueryParameter("Types", types);
            this.types = types;
            return this;
        }

        /**
         * <p>The cloud provider. Valid values:</p>
         * <ul>
         * <li><strong>ALIYUN</strong>: Alibaba Cloud.</li>
         * <li><strong>TENCENT</strong>: Other cloud providers.</li>
         * <li><strong>AWS</strong>: Other cloud providers.</li>
         * <li><strong>MICROSOFT</strong>: Other cloud providers.</li>
         * </ul>
         */
        public Builder vendors(java.util.List<String> vendors) {
            this.putQueryParameter("Vendors", vendors);
            this.vendors = vendors;
            return this;
        }

        @Override
        public ListCheckResultRequest build() {
            return new ListCheckResultRequest(this);
        } 

    } 

}
