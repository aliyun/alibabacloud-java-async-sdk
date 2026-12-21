// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sasrasp20240727.models;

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
 * {@link DescribeSasApplicationsRequest} extends {@link RequestModel}
 *
 * <p>DescribeSasApplicationsRequest</p>
 */
public class DescribeSasApplicationsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ApplicationName")
    private String applicationName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExcludeHasIpTask")
    private Boolean excludeHasIpTask;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProtectionMode")
    private String protectionMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProtectionSwitch")
    private Boolean protectionSwitch;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RaspType")
    private String raspType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SortField")
    private String sortField;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SortOrder")
    private String sortOrder;

    private DescribeSasApplicationsRequest(Builder builder) {
        super(builder);
        this.applicationName = builder.applicationName;
        this.excludeHasIpTask = builder.excludeHasIpTask;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.protectionMode = builder.protectionMode;
        this.protectionSwitch = builder.protectionSwitch;
        this.raspType = builder.raspType;
        this.sortField = builder.sortField;
        this.sortOrder = builder.sortOrder;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSasApplicationsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return applicationName
     */
    public String getApplicationName() {
        return this.applicationName;
    }

    /**
     * @return excludeHasIpTask
     */
    public Boolean getExcludeHasIpTask() {
        return this.excludeHasIpTask;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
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
     * @return protectionMode
     */
    public String getProtectionMode() {
        return this.protectionMode;
    }

    /**
     * @return protectionSwitch
     */
    public Boolean getProtectionSwitch() {
        return this.protectionSwitch;
    }

    /**
     * @return raspType
     */
    public String getRaspType() {
        return this.raspType;
    }

    /**
     * @return sortField
     */
    public String getSortField() {
        return this.sortField;
    }

    /**
     * @return sortOrder
     */
    public String getSortOrder() {
        return this.sortOrder;
    }

    public static final class Builder extends Request.Builder<DescribeSasApplicationsRequest, Builder> {
        private String applicationName; 
        private Boolean excludeHasIpTask; 
        private Integer maxResults; 
        private String nextToken; 
        private Long pageNumber; 
        private Long pageSize; 
        private String protectionMode; 
        private Boolean protectionSwitch; 
        private String raspType; 
        private String sortField; 
        private String sortOrder; 

        private Builder() {
            super();
        } 

        private Builder(DescribeSasApplicationsRequest request) {
            super(request);
            this.applicationName = request.applicationName;
            this.excludeHasIpTask = request.excludeHasIpTask;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.protectionMode = request.protectionMode;
            this.protectionSwitch = request.protectionSwitch;
            this.raspType = request.raspType;
            this.sortField = request.sortField;
            this.sortOrder = request.sortOrder;
        } 

        /**
         * <p>The name of the application group.</p>
         * 
         * <strong>example:</strong>
         * <p>open-iam</p>
         */
        public Builder applicationName(String applicationName) {
            this.putQueryParameter("ApplicationName", applicationName);
            this.applicationName = applicationName;
            return this;
        }

        /**
         * <p>Specifies whether to exclude application groups that have IP tasks. When determining whether an IP task exists, the access mode and rule enabling status are not distinguished. Valid values:</p>
         * <ul>
         * <li>true: Exclude.</li>
         * <li>false: Do not exclude.</li>
         * </ul>
         */
        public Builder excludeHasIpTask(Boolean excludeHasIpTask) {
            this.putQueryParameter("ExcludeHasIpTask", excludeHasIpTask);
            this.excludeHasIpTask = excludeHasIpTask;
            return this;
        }

        /**
         * <p>A compatibility parameter. Specifying this parameter does not affect pagination or the number of returned entries. Pagination is controlled by PageNumber and PageSize.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("MaxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>A compatibility parameter. This parameter does not take effect.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The page number. Pages start from 1. Default value: 1.</p>
         * <p>This parameter is required.</p>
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
         * <p>The number of application groups to return on each page. Valid values: 1 to 100. Default value: 10.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Long pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The protection pattern. Valid values:</p>
         * <ul>
         * <li>monitor: Monitoring.</li>
         * <li>block: Blocking.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>block</p>
         */
        public Builder protectionMode(String protectionMode) {
            this.putQueryParameter("ProtectionMode", protectionMode);
            this.protectionMode = protectionMode;
            return this;
        }

        /**
         * <p>The protection status. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder protectionSwitch(Boolean protectionSwitch) {
            this.putQueryParameter("ProtectionSwitch", protectionSwitch);
            this.protectionSwitch = protectionSwitch;
            return this;
        }

        /**
         * <p>The application language.</p>
         * 
         * <strong>example:</strong>
         * <p>php</p>
         */
        public Builder raspType(String raspType) {
            this.putQueryParameter("RaspType", raspType);
            this.raspType = raspType;
            return this;
        }

        /**
         * <p>The sort field. Valid values:</p>
         * <ul>
         * <li>authorizedProcess: The number of authorized processes.</li>
         * <li>accessedProcess: The number of accessed processes.</li>
         * <li>attackCount: The attack statistics.</li>
         * </ul>
         * <p>The number of processes is counted based on active instances. The attack statistics indicate the number of alerts in the last 30 days. If this parameter is not specified, the application groups are sorted in descending order of creation time, with the most recently created application groups displayed first. If a sort field is specified, a maximum of 10,000 matched application groups are sorted and paginated.</p>
         * 
         * <strong>example:</strong>
         * <p>attackCount</p>
         */
        public Builder sortField(String sortField) {
            this.putQueryParameter("SortField", sortField);
            this.sortField = sortField;
            return this;
        }

        /**
         * <p>The sort order. Valid values:</p>
         * <ul>
         * <li>asc: Ascending order.</li>
         * <li>desc: Descending order.</li>
         * </ul>
         * <p>Default value: desc.</p>
         * 
         * <strong>example:</strong>
         * <p>desc</p>
         */
        public Builder sortOrder(String sortOrder) {
            this.putQueryParameter("SortOrder", sortOrder);
            this.sortOrder = sortOrder;
            return this;
        }

        @Override
        public DescribeSasApplicationsRequest build() {
            return new DescribeSasApplicationsRequest(this);
        } 

    } 

}
