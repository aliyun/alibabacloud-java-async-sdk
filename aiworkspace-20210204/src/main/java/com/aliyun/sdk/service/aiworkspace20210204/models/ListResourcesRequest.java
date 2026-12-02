// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aiworkspace20210204.models;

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
 * {@link ListResourcesRequest} extends {@link RequestModel}
 *
 * <p>ListResourcesRequest</p>
 */
public class ListResourcesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GroupName")
    private String groupName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Labels")
    private String labels;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Option")
    private String option;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Long pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProductTypes")
    private String productTypes;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("QuotaIds")
    private String quotaIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceName")
    private String resourceName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceTypes")
    private String resourceTypes;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Verbose")
    private Boolean verbose;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VerboseFields")
    private String verboseFields;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    private String workspaceId;

    private ListResourcesRequest(Builder builder) {
        super(builder);
        this.groupName = builder.groupName;
        this.labels = builder.labels;
        this.option = builder.option;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.productTypes = builder.productTypes;
        this.quotaIds = builder.quotaIds;
        this.resourceName = builder.resourceName;
        this.resourceTypes = builder.resourceTypes;
        this.verbose = builder.verbose;
        this.verboseFields = builder.verboseFields;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListResourcesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return groupName
     */
    public String getGroupName() {
        return this.groupName;
    }

    /**
     * @return labels
     */
    public String getLabels() {
        return this.labels;
    }

    /**
     * @return option
     */
    public String getOption() {
        return this.option;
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
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return productTypes
     */
    public String getProductTypes() {
        return this.productTypes;
    }

    /**
     * @return quotaIds
     */
    public String getQuotaIds() {
        return this.quotaIds;
    }

    /**
     * @return resourceName
     */
    public String getResourceName() {
        return this.resourceName;
    }

    /**
     * @return resourceTypes
     */
    public String getResourceTypes() {
        return this.resourceTypes;
    }

    /**
     * @return verbose
     */
    public Boolean getVerbose() {
        return this.verbose;
    }

    /**
     * @return verboseFields
     */
    public String getVerboseFields() {
        return this.verboseFields;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder extends Request.Builder<ListResourcesRequest, Builder> {
        private String groupName; 
        private String labels; 
        private String option; 
        private Long pageNumber; 
        private Integer pageSize; 
        private String productTypes; 
        private String quotaIds; 
        private String resourceName; 
        private String resourceTypes; 
        private Boolean verbose; 
        private String verboseFields; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(ListResourcesRequest request) {
            super(request);
            this.groupName = request.groupName;
            this.labels = request.labels;
            this.option = request.option;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.productTypes = request.productTypes;
            this.quotaIds = request.quotaIds;
            this.resourceName = request.resourceName;
            this.resourceTypes = request.resourceTypes;
            this.verbose = request.verbose;
            this.verboseFields = request.verboseFields;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * <p>The name of the resource group. For more information about how to obtain the name of a resource group, see <a href="https://help.aliyun.com/document_detail/449143.html">ListResources</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>group</p>
         */
        public Builder groupName(String groupName) {
            this.putQueryParameter("GroupName", groupName);
            this.groupName = groupName;
            return this;
        }

        /**
         * <p>The collection of label filter conditions, separated by commas. Only resources that meet all these label conditions are returned.</p>
         * <p>Currently, only resources whose ProductType is set to ACS support filtering by this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>system.supported.dsw=true,system.supported.dlc=true</p>
         */
        public Builder labels(String labels) {
            this.putQueryParameter("Labels", labels);
            this.labels = labels;
            return this;
        }

        /**
         * <p>The option. Valid values:</p>
         * <ul>
         * <li>ListResourceByWorkspace (default): Retrieves the list of resources in a workspace.</li>
         * <li>ListResource: Retrieves the list of resources of a user.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ListResourceByWorkspace</p>
         */
        public Builder option(String option) {
            this.putQueryParameter("Option", option);
            this.option = option;
            return this;
        }

        /**
         * <p>The page number of the resources. Pages start from 1. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Long pageNumber) {
            this.putQueryParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries to return on each page in a paged query. Default value: 20.</p>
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
         * <p><strong>[Deprecated]</strong> This field is deprecated and will be removed. Use the ResourceType field instead.</p>
         * 
         * <strong>example:</strong>
         * <p>MaxCompute</p>
         */
        public Builder productTypes(String productTypes) {
            this.putQueryParameter("ProductTypes", productTypes);
            this.productTypes = productTypes;
            return this;
        }

        /**
         * <p>The collection of quota IDs, separated by commas. Only resources that have all these quota IDs are returned.</p>
         * <blockquote>
         * <p>Currently, only resources whose ResourceTypes is set to ACS support filtering by this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>quota-k<strong><strong><strong>da,quota-cd</strong></strong></strong>w</p>
         */
        public Builder quotaIds(String quotaIds) {
            this.putQueryParameter("QuotaIds", quotaIds);
            this.quotaIds = quotaIds;
            return this;
        }

        /**
         * <p>The name of the resource. The name must meet the following requirements:</p>
         * <ul>
         * <li>The name must be 3 to 28 characters in length.</li>
         * <li>The name must be unique within the same region.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>resource</p>
         */
        public Builder resourceName(String resourceName) {
            this.putQueryParameter("ResourceName", resourceName);
            this.resourceName = resourceName;
            return this;
        }

        /**
         * <p>The list of resource types. Valid values:</p>
         * <ul>
         * <li><p>MaxCompute: MaxCompute resources</p>
         * </li>
         * <li><p>ECS: general computing resources</p>
         * </li>
         * <li><p>Lingjun: Lingjun AI computing resources</p>
         * </li>
         * <li><p>ACS: ACS compute resources</p>
         * </li>
         * <li><p>FLINK: Flink resources</p>
         * </li>
         * <li><p>SelfManagedAckPro: ACK Pro unified management cluster resources</p>
         * </li>
         * <li><p>SelfManagedAckLingjun: ACK Lingjun unified management cluster resources</p>
         * </li>
         * <li><p>SelfManagedASI: ASI unified management cluster resources (third-party cloud)</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>MaxCompute</p>
         */
        public Builder resourceTypes(String resourceTypes) {
            this.putQueryParameter("ResourceTypes", resourceTypes);
            this.resourceTypes = resourceTypes;
            return this;
        }

        /**
         * <p>Specifies whether to display detailed information. Currently, the detailed information includes the Quotas field. Valid values:</p>
         * <ul>
         * <li>true (default): Displays detailed information.</li>
         * <li>false: Does not display detailed information.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder verbose(Boolean verbose) {
            this.putQueryParameter("Verbose", verbose);
            this.verbose = verbose;
            return this;
        }

        /**
         * <p>The collection of fields to return, separated by commas. Valid values:</p>
         * <ul>
         * <li>Quota</li>
         * <li>Label</li>
         * <li>IsDefault</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Quota,IsDefault</p>
         */
        public Builder verboseFields(String verboseFields) {
            this.putQueryParameter("VerboseFields", verboseFields);
            this.verboseFields = verboseFields;
            return this;
        }

        /**
         * <p>The workspace ID. For more information about how to obtain a workspace ID, see <a href="https://help.aliyun.com/document_detail/449124.html">ListWorkspaces</a>.</p>
         * <ul>
         * <li>If the Option parameter is set to ListResourceByWorkspace, this parameter is required.</li>
         * <li>If the Option parameter is set to ListResource, you do not need to specify this parameter.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putQueryParameter("WorkspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        @Override
        public ListResourcesRequest build() {
            return new ListResourcesRequest(this);
        } 

    } 

}
