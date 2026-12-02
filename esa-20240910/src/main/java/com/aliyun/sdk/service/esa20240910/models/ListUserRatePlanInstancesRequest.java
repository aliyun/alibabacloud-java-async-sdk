// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.esa20240910.models;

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
 * {@link ListUserRatePlanInstancesRequest} extends {@link RequestModel}
 *
 * <p>ListUserRatePlanInstancesRequest</p>
 */
public class ListUserRatePlanInstancesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CheckRemainingSiteQuota")
    private String checkRemainingSiteQuota;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IsShared")
    private Boolean isShared;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PlanNameEn")
    private String planNameEn;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PlanType")
    private String planType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RemainingExpireDays")
    private Integer remainingExpireDays;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwner")
    private Long resourceOwner;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SortBy")
    private String sortBy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SortOrder")
    private String sortOrder;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SubscribeType")
    private String subscribeType;

    private ListUserRatePlanInstancesRequest(Builder builder) {
        super(builder);
        this.checkRemainingSiteQuota = builder.checkRemainingSiteQuota;
        this.instanceId = builder.instanceId;
        this.isShared = builder.isShared;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.planNameEn = builder.planNameEn;
        this.planType = builder.planType;
        this.remainingExpireDays = builder.remainingExpireDays;
        this.resourceOwner = builder.resourceOwner;
        this.sortBy = builder.sortBy;
        this.sortOrder = builder.sortOrder;
        this.status = builder.status;
        this.subscribeType = builder.subscribeType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListUserRatePlanInstancesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return checkRemainingSiteQuota
     */
    public String getCheckRemainingSiteQuota() {
        return this.checkRemainingSiteQuota;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return isShared
     */
    public Boolean getIsShared() {
        return this.isShared;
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
     * @return planNameEn
     */
    public String getPlanNameEn() {
        return this.planNameEn;
    }

    /**
     * @return planType
     */
    public String getPlanType() {
        return this.planType;
    }

    /**
     * @return remainingExpireDays
     */
    public Integer getRemainingExpireDays() {
        return this.remainingExpireDays;
    }

    /**
     * @return resourceOwner
     */
    public Long getResourceOwner() {
        return this.resourceOwner;
    }

    /**
     * @return sortBy
     */
    public String getSortBy() {
        return this.sortBy;
    }

    /**
     * @return sortOrder
     */
    public String getSortOrder() {
        return this.sortOrder;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return subscribeType
     */
    public String getSubscribeType() {
        return this.subscribeType;
    }

    public static final class Builder extends Request.Builder<ListUserRatePlanInstancesRequest, Builder> {
        private String checkRemainingSiteQuota; 
        private String instanceId; 
        private Boolean isShared; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String planNameEn; 
        private String planType; 
        private Integer remainingExpireDays; 
        private Long resourceOwner; 
        private String sortBy; 
        private String sortOrder; 
        private String status; 
        private String subscribeType; 

        private Builder() {
            super();
        } 

        private Builder(ListUserRatePlanInstancesRequest request) {
            super(request);
            this.checkRemainingSiteQuota = request.checkRemainingSiteQuota;
            this.instanceId = request.instanceId;
            this.isShared = request.isShared;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.planNameEn = request.planNameEn;
            this.planType = request.planType;
            this.remainingExpireDays = request.remainingExpireDays;
            this.resourceOwner = request.resourceOwner;
            this.sortBy = request.sortBy;
            this.sortOrder = request.sortOrder;
            this.status = request.status;
            this.subscribeType = request.subscribeType;
        } 

        /**
         * <p>Specifies whether to filter plan instances that have remaining site quotas. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Filters plan instances that have remaining site quotas.</li>
         * <li><strong>false</strong>: Queries all plan instances under the user.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder checkRemainingSiteQuota(String checkRemainingSiteQuota) {
            this.putQueryParameter("CheckRemainingSiteQuota", checkRemainingSiteQuota);
            this.checkRemainingSiteQuota = checkRemainingSiteQuota;
            return this;
        }

        /**
         * <p>Instance ID of the plan instance. You can obtain instance ID by calling the <a href="https://help.aliyun.com/document_detail/2850189.html">ListSites</a> operation.</p>
         * 
         * <strong>example:</strong>
         * <p>sp-xcdn-96wblslz****</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>Specifies whether to filter site plan instances by sharing status. Valid values:</p>
         * <ul>
         * <li><code>true</code>: Queries only shared site plan instances.</li>
         * <li><code>false</code>: Queries only site plan instances owned by the current account.</li>
         * <li>If this parameter is not specified, all site plan instances are queried.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder isShared(Boolean isShared) {
            this.putQueryParameter("IsShared", isShared);
            this.isShared = isShared;
            return this;
        }

        /**
         * <p>The page number for a paged query. Default value: <strong>1</strong>. Valid values: <strong>1</strong> to <strong>100000</strong>.</p>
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
         * <p>The number of entries per page for a paged query. Valid values: 1 to 500.</p>
         * 
         * <strong>example:</strong>
         * <p>500</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The name of the plan in English.</p>
         * 
         * <strong>example:</strong>
         * <p>entranceplan</p>
         */
        public Builder planNameEn(String planNameEn) {
            this.putQueryParameter("PlanNameEn", planNameEn);
            this.planNameEn = planNameEn;
            return this;
        }

        /**
         * <p>The type of the plan. Valid values:</p>
         * <ul>
         * <li>normal: Fixed plan.</li>
         * <li>enterprise: Enterprise plan.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>enterprise</p>
         */
        public Builder planType(String planType) {
            this.putQueryParameter("PlanType", planType);
            this.planType = planType;
            return this;
        }

        /**
         * <p>The specified number of days to filter plan instances by their remaining validity period. Only positive integers are supported. Unit: days.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder remainingExpireDays(Integer remainingExpireDays) {
            this.putQueryParameter("RemainingExpireDays", remainingExpireDays);
            this.remainingExpireDays = remainingExpireDays;
            return this;
        }

        /**
         * <p>The UID of the owner of the site plan. By default, this parameter is not required. It is required only when a site plan is shared across accounts.</p>
         * 
         * <strong>example:</strong>
         * <p>122********801267</p>
         */
        public Builder resourceOwner(Long resourceOwner) {
            this.putQueryParameter("ResourceOwner", resourceOwner);
            this.resourceOwner = resourceOwner;
            return this;
        }

        /**
         * <p>The field by which to sort the results. By default, the results are sorted by creation time. Valid values:</p>
         * <ul>
         * <li><strong>CreateTime</strong>: Creation time.</li>
         * <li><strong>ExpireTime</strong>: Expiration time.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CreateTime</p>
         */
        public Builder sortBy(String sortBy) {
            this.putQueryParameter("SortBy", sortBy);
            this.sortBy = sortBy;
            return this;
        }

        /**
         * <p>The sort order. By default, the results are sorted in descending order. Valid values:</p>
         * <ul>
         * <li><strong>asc</strong>: Ascending order.</li>
         * <li><strong>desc</strong>: Descending order.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>asc</p>
         */
        public Builder sortOrder(String sortOrder) {
            this.putQueryParameter("SortOrder", sortOrder);
            this.sortOrder = sortOrder;
            return this;
        }

        /**
         * <p>The instance status. Valid values:</p>
         * <ul>
         * <li><strong>online</strong>: The instance is in normal service.</li>
         * <li><strong>offline</strong>: The instance is expired but not overdue and is inactive.</li>
         * <li><strong>disable</strong>: The instance is released.</li>
         * <li><strong>overdue</strong>: The instance has an overdue payment.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>online</p>
         */
        public Builder status(String status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        /**
         * <p>The subscription type of the plan. Valid values:</p>
         * <ul>
         * <li>entranceplan: Free Edition (Chinese mainland)</li>
         * <li>entranceplan_intl: Free Edition (International)</li>
         * <li>basicplan: Basic Edition</li>
         * <li>standardplan: Standard Edition</li>
         * <li>advancedplan: Advanced Edition</li>
         * <li>enterpriseplan: Enterprise Edition</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>basicplan</p>
         */
        public Builder subscribeType(String subscribeType) {
            this.putQueryParameter("SubscribeType", subscribeType);
            this.subscribeType = subscribeType;
            return this;
        }

        @Override
        public ListUserRatePlanInstancesRequest build() {
            return new ListUserRatePlanInstancesRequest(this);
        } 

    } 

}
