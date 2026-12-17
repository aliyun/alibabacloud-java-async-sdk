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
 * {@link LeadsListRequest} extends {@link RequestModel}
 *
 * <p>LeadsListRequest</p>
 */
public class LeadsListRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AssignedEmpId")
    private String assignedEmpId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("BusinessRelationType")
    private Integer businessRelationType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("CustomerName")
    private String customerName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("GmtCreateEnd")
    private Long gmtCreateEnd;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("GmtCreateStart")
    private Long gmtCreateStart;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("GmtProtectionEndEnd")
    private Long gmtProtectionEndEnd;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("GmtProtectionEndStart")
    private Long gmtProtectionEndStart;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("LeadsName")
    private String leadsName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("LeadsStatus")
    private Integer leadsStatus;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("LeadsTag")
    private String leadsTag;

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

    private LeadsListRequest(Builder builder) {
        super(builder);
        this.assignedEmpId = builder.assignedEmpId;
        this.businessRelationType = builder.businessRelationType;
        this.customerName = builder.customerName;
        this.gmtCreateEnd = builder.gmtCreateEnd;
        this.gmtCreateStart = builder.gmtCreateStart;
        this.gmtProtectionEndEnd = builder.gmtProtectionEndEnd;
        this.gmtProtectionEndStart = builder.gmtProtectionEndStart;
        this.leadsName = builder.leadsName;
        this.leadsStatus = builder.leadsStatus;
        this.leadsTag = builder.leadsTag;
        this.orderDirection = builder.orderDirection;
        this.orderField = builder.orderField;
        this.pageNo = builder.pageNo;
        this.pageSize = builder.pageSize;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static LeadsListRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return assignedEmpId
     */
    public String getAssignedEmpId() {
        return this.assignedEmpId;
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
     * @return gmtCreateEnd
     */
    public Long getGmtCreateEnd() {
        return this.gmtCreateEnd;
    }

    /**
     * @return gmtCreateStart
     */
    public Long getGmtCreateStart() {
        return this.gmtCreateStart;
    }

    /**
     * @return gmtProtectionEndEnd
     */
    public Long getGmtProtectionEndEnd() {
        return this.gmtProtectionEndEnd;
    }

    /**
     * @return gmtProtectionEndStart
     */
    public Long getGmtProtectionEndStart() {
        return this.gmtProtectionEndStart;
    }

    /**
     * @return leadsName
     */
    public String getLeadsName() {
        return this.leadsName;
    }

    /**
     * @return leadsStatus
     */
    public Integer getLeadsStatus() {
        return this.leadsStatus;
    }

    /**
     * @return leadsTag
     */
    public String getLeadsTag() {
        return this.leadsTag;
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

    public static final class Builder extends Request.Builder<LeadsListRequest, Builder> {
        private String assignedEmpId; 
        private Integer businessRelationType; 
        private String customerName; 
        private Long gmtCreateEnd; 
        private Long gmtCreateStart; 
        private Long gmtProtectionEndEnd; 
        private Long gmtProtectionEndStart; 
        private String leadsName; 
        private Integer leadsStatus; 
        private String leadsTag; 
        private String orderDirection; 
        private String orderField; 
        private Integer pageNo; 
        private Integer pageSize; 

        private Builder() {
            super();
        } 

        private Builder(LeadsListRequest request) {
            super(request);
            this.assignedEmpId = request.assignedEmpId;
            this.businessRelationType = request.businessRelationType;
            this.customerName = request.customerName;
            this.gmtCreateEnd = request.gmtCreateEnd;
            this.gmtCreateStart = request.gmtCreateStart;
            this.gmtProtectionEndEnd = request.gmtProtectionEndEnd;
            this.gmtProtectionEndStart = request.gmtProtectionEndStart;
            this.leadsName = request.leadsName;
            this.leadsStatus = request.leadsStatus;
            this.leadsTag = request.leadsTag;
            this.orderDirection = request.orderDirection;
            this.orderField = request.orderField;
            this.pageNo = request.pageNo;
            this.pageSize = request.pageSize;
        } 

        /**
         * <p>The ID of the assigned employee. Only exact match is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>234322</p>
         */
        public Builder assignedEmpId(String assignedEmpId) {
            this.putBodyParameter("AssignedEmpId", assignedEmpId);
            this.assignedEmpId = assignedEmpId;
            return this;
        }

        /**
         * <p>The account association type. Valid values:</p>
         * <ul>
         * <li>1: Cloud lead</li>
         * <li>2: MaaS lead</li>
         * </ul>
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
         * <p>XXXX有限公司</p>
         */
        public Builder customerName(String customerName) {
            this.putBodyParameter("CustomerName", customerName);
            this.customerName = customerName;
            return this;
        }

        /**
         * <p>The end of the creation time range. The value is a timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1796731012000</p>
         */
        public Builder gmtCreateEnd(Long gmtCreateEnd) {
            this.putBodyParameter("GmtCreateEnd", gmtCreateEnd);
            this.gmtCreateEnd = gmtCreateEnd;
            return this;
        }

        /**
         * <p>The start of the creation time range. The value is a timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1796731012000</p>
         */
        public Builder gmtCreateStart(Long gmtCreateStart) {
            this.putBodyParameter("GmtCreateStart", gmtCreateStart);
            this.gmtCreateStart = gmtCreateStart;
            return this;
        }

        /**
         * <p>The end of the protection period expiration time range. The value is a timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1796731012000</p>
         */
        public Builder gmtProtectionEndEnd(Long gmtProtectionEndEnd) {
            this.putBodyParameter("GmtProtectionEndEnd", gmtProtectionEndEnd);
            this.gmtProtectionEndEnd = gmtProtectionEndEnd;
            return this;
        }

        /**
         * <p>The start of the protection period expiration time range. The value is a timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1796731012000</p>
         */
        public Builder gmtProtectionEndStart(Long gmtProtectionEndStart) {
            this.putBodyParameter("GmtProtectionEndStart", gmtProtectionEndStart);
            this.gmtProtectionEndStart = gmtProtectionEndStart;
            return this;
        }

        /**
         * <p>The lead name. Fuzzy match is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>MaaS-近30天在百炼有较多调用次数-企业</p>
         */
        public Builder leadsName(String leadsName) {
            this.putBodyParameter("LeadsName", leadsName);
            this.leadsName = leadsName;
            return this;
        }

        /**
         * <p>The lead status. Valid values:</p>
         * <ul>
         * <li>1: Pending</li>
         * <li>2: Following up</li>
         * <li>3: Not interested</li>
         * <li>4: Interested</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder leadsStatus(Integer leadsStatus) {
            this.putBodyParameter("LeadsStatus", leadsStatus);
            this.leadsStatus = leadsStatus;
            return this;
        }

        /**
         * <p>The lead tag. Only exact match is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>Maas</p>
         */
        public Builder leadsTag(String leadsTag) {
            this.putBodyParameter("LeadsTag", leadsTag);
            this.leadsTag = leadsTag;
            return this;
        }

        /**
         * <p>The sort order. Valid values: ASC and DESC.</p>
         * 
         * <strong>example:</strong>
         * <p>DESC</p>
         */
        public Builder orderDirection(String orderDirection) {
            this.putBodyParameter("OrderDirection", orderDirection);
            this.orderDirection = orderDirection;
            return this;
        }

        /**
         * <p>The field used for sorting. Supported fields: gmtCreate, gmtProtectionEnd, and gmtLastOperate.</p>
         * 
         * <strong>example:</strong>
         * <p>GmtCreate</p>
         */
        public Builder orderField(String orderField) {
            this.putBodyParameter("OrderField", orderField);
            this.orderField = orderField;
            return this;
        }

        /**
         * <p>The page number. Pages start from 1.</p>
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
        public LeadsListRequest build() {
            return new LeadsListRequest(this);
        } 

    } 

}
