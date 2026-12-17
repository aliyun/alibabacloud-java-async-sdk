// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agency20250227.models;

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
 * {@link IntelligenceListRequest} extends {@link RequestModel}
 *
 * <p>IntelligenceListRequest</p>
 */
public class IntelligenceListRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AccountName")
    private String accountName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("BusinessRelationType")
    private Integer businessRelationType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("CustomerName")
    private String customerName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EmployeeAccountName")
    private String employeeAccountName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("FollowDaysMax")
    private Integer followDaysMax;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("FollowDaysMin")
    private Integer followDaysMin;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("GmtCreateEnd")
    private String gmtCreateEnd;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("GmtCreateStart")
    private String gmtCreateStart;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("IntelligenceName")
    private String intelligenceName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("IntelligenceStatusList")
    private java.util.List<Integer> intelligenceStatusList;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("OrderDirection")
    private String orderDirection;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("OrderField")
    private String orderField;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PageNo")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer pageNo;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer pageSize;

    private IntelligenceListRequest(Builder builder) {
        super(builder);
        this.accountName = builder.accountName;
        this.businessRelationType = builder.businessRelationType;
        this.customerName = builder.customerName;
        this.employeeAccountName = builder.employeeAccountName;
        this.followDaysMax = builder.followDaysMax;
        this.followDaysMin = builder.followDaysMin;
        this.gmtCreateEnd = builder.gmtCreateEnd;
        this.gmtCreateStart = builder.gmtCreateStart;
        this.intelligenceName = builder.intelligenceName;
        this.intelligenceStatusList = builder.intelligenceStatusList;
        this.orderDirection = builder.orderDirection;
        this.orderField = builder.orderField;
        this.pageNo = builder.pageNo;
        this.pageSize = builder.pageSize;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static IntelligenceListRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accountName
     */
    public String getAccountName() {
        return this.accountName;
    }

    /**
     * @return businessRelationType
     */
    public Integer getBusinessRelationType() {
        return this.businessRelationType;
    }

    /**
     * @return customerName
     */
    public String getCustomerName() {
        return this.customerName;
    }

    /**
     * @return employeeAccountName
     */
    public String getEmployeeAccountName() {
        return this.employeeAccountName;
    }

    /**
     * @return followDaysMax
     */
    public Integer getFollowDaysMax() {
        return this.followDaysMax;
    }

    /**
     * @return followDaysMin
     */
    public Integer getFollowDaysMin() {
        return this.followDaysMin;
    }

    /**
     * @return gmtCreateEnd
     */
    public String getGmtCreateEnd() {
        return this.gmtCreateEnd;
    }

    /**
     * @return gmtCreateStart
     */
    public String getGmtCreateStart() {
        return this.gmtCreateStart;
    }

    /**
     * @return intelligenceName
     */
    public String getIntelligenceName() {
        return this.intelligenceName;
    }

    /**
     * @return intelligenceStatusList
     */
    public java.util.List<Integer> getIntelligenceStatusList() {
        return this.intelligenceStatusList;
    }

    /**
     * @return orderDirection
     */
    public String getOrderDirection() {
        return this.orderDirection;
    }

    /**
     * @return orderField
     */
    public String getOrderField() {
        return this.orderField;
    }

    /**
     * @return pageNo
     */
    public Integer getPageNo() {
        return this.pageNo;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    public static final class Builder extends Request.Builder<IntelligenceListRequest, Builder> {
        private String accountName; 
        private Integer businessRelationType; 
        private String customerName; 
        private String employeeAccountName; 
        private Integer followDaysMax; 
        private Integer followDaysMin; 
        private String gmtCreateEnd; 
        private String gmtCreateStart; 
        private String intelligenceName; 
        private java.util.List<Integer> intelligenceStatusList; 
        private String orderDirection; 
        private String orderField; 
        private Integer pageNo; 
        private Integer pageSize; 

        private Builder() {
            super();
        } 

        private Builder(IntelligenceListRequest request) {
            super(request);
            this.accountName = request.accountName;
            this.businessRelationType = request.businessRelationType;
            this.customerName = request.customerName;
            this.employeeAccountName = request.employeeAccountName;
            this.followDaysMax = request.followDaysMax;
            this.followDaysMin = request.followDaysMin;
            this.gmtCreateEnd = request.gmtCreateEnd;
            this.gmtCreateStart = request.gmtCreateStart;
            this.intelligenceName = request.intelligenceName;
            this.intelligenceStatusList = request.intelligenceStatusList;
            this.orderDirection = request.orderDirection;
            this.orderField = request.orderField;
            this.pageNo = request.pageNo;
            this.pageSize = request.pageSize;
        } 

        /**
         * <p>The customer logon name. Exact match is supported. The system first queries the corresponding UID based on the logon name and then filters the list based on the UID.</p>
         * 
         * <strong>example:</strong>
         * <p>tradesecond</p>
         */
        public Builder accountName(String accountName) {
            this.putBodyParameter("AccountName", accountName);
            this.accountName = accountName;
            return this;
        }

        /**
         * <p>The account relation type filter. Valid values: 1 (Cloud relation) and 2 (MaaS relation).</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder businessRelationType(Integer businessRelationType) {
            this.putBodyParameter("BusinessRelationType", businessRelationType);
            this.businessRelationType = businessRelationType;
            return this;
        }

        /**
         * <p>The customer name. Fuzzy match is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>XXXX Co., Ltd</p>
         */
        public Builder customerName(String customerName) {
            this.putBodyParameter("CustomerName", customerName);
            this.customerName = customerName;
            return this;
        }

        /**
         * <p>The account name of the follow-up employee. Exact match is supported. Returns customers directly followed up by this employee and that the caller has permission to view.</p>
         * 
         * <strong>example:</strong>
         * <p>abc</p>
         */
        public Builder employeeAccountName(String employeeAccountName) {
            this.putBodyParameter("EmployeeAccountName", employeeAccountName);
            this.employeeAccountName = employeeAccountName;
            return this;
        }

        /**
         * <p>The maximum follow-up duration in business days. This parameter takes effect only for groups that are being followed up. Only groups with a follow-up duration less than or equal to this value are returned.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        public Builder followDaysMax(Integer followDaysMax) {
            this.putBodyParameter("FollowDaysMax", followDaysMax);
            this.followDaysMax = followDaysMax;
            return this;
        }

        /**
         * <p>The minimum follow-up duration in business days. This parameter takes effect only for groups that are being followed up. Only groups with a follow-up duration greater than or equal to this value are returned.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder followDaysMin(Integer followDaysMin) {
            this.putBodyParameter("FollowDaysMin", followDaysMin);
            this.followDaysMin = followDaysMin;
            return this;
        }

        /**
         * <p>The end time of the group creation time range. The value is inclusive. Format: yyyy-MM-dd.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-01</p>
         */
        public Builder gmtCreateEnd(String gmtCreateEnd) {
            this.putBodyParameter("GmtCreateEnd", gmtCreateEnd);
            this.gmtCreateEnd = gmtCreateEnd;
            return this;
        }

        /**
         * <p>The start time of the group creation time range. The value is inclusive. Format: yyyy-MM-dd.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-01</p>
         */
        public Builder gmtCreateStart(String gmtCreateStart) {
            this.putBodyParameter("GmtCreateStart", gmtCreateStart);
            this.gmtCreateStart = gmtCreateStart;
            return this;
        }

        /**
         * <p>The intelligence name. Fuzzy match is supported. If any intelligence name in a group matches, the group is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>Customers with insufficient MaaS-Qoder seats - Enterprise</p>
         */
        public Builder intelligenceName(String intelligenceName) {
            this.putBodyParameter("IntelligenceName", intelligenceName);
            this.intelligenceName = intelligenceName;
            return this;
        }

        /**
         * <p>The group status filter. Multiple values are supported and evaluated as a union. Valid values: 1 (Unprocessed), 2 (Following up), 3 (No intention), 4 (Interested), and 5 (Invalid).</p>
         * 
         * <strong>example:</strong>
         * <p>[1,2]</p>
         */
        public Builder intelligenceStatusList(java.util.List<Integer> intelligenceStatusList) {
            String intelligenceStatusListShrink = shrink(intelligenceStatusList, "IntelligenceStatusList", "json");
            this.putBodyParameter("IntelligenceStatusList", intelligenceStatusListShrink);
            this.intelligenceStatusList = intelligenceStatusList;
            return this;
        }

        /**
         * <p>The sort direction. This parameter takes effect only when OrderField is set to followDays. Valid value: asc (ascending order of follow-up duration, with the shortest duration first).</p>
         * 
         * <strong>example:</strong>
         * <p>desc</p>
         */
        public Builder orderDirection(String orderDirection) {
            this.putBodyParameter("OrderDirection", orderDirection);
            this.orderDirection = orderDirection;
            return this;
        }

        /**
         * <p>The sort field. Default value: latest (descending order of the latest intelligence time). You can also sort by follow-up duration by setting this parameter to followDays.</p>
         * 
         * <strong>example:</strong>
         * <p>followDays</p>
         */
        public Builder orderField(String orderField) {
            this.putBodyParameter("OrderField", orderField);
            this.orderField = orderField;
            return this;
        }

        /**
         * <p>The page number. Pages start from 1. Default value: 1.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNo(Integer pageNo) {
            this.putBodyParameter("PageNo", pageNo);
            this.pageNo = pageNo;
            return this;
        }

        /**
         * <p>The number of entries per page. Default value: 20.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putBodyParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        @Override
        public IntelligenceListRequest build() {
            return new IntelligenceListRequest(this);
        } 

    } 

}
