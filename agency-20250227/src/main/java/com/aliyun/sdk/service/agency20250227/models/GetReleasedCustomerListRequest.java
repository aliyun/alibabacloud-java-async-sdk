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
 * {@link GetReleasedCustomerListRequest} extends {@link RequestModel}
 *
 * <p>GetReleasedCustomerListRequest</p>
 */
public class GetReleasedCustomerListRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ActualReleaseDateEnd")
    private Long actualReleaseDateEnd;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ActualReleaseDateStart")
    private Long actualReleaseDateStart;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ActualReleaseReason")
    private Integer actualReleaseReason;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BusinessRelationType")
    private Integer businessRelationType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CashBalanceMax")
    private Double cashBalanceMax;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CashBalanceMin")
    private Double cashBalanceMin;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CustomerAccount")
    private String customerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CustomerClassification")
    private String customerClassification;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CustomerPk")
    private Long customerPk;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CustomerRebateType")
    private Integer customerRebateType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNum")
    @com.aliyun.core.annotation.Validation(required = true, minimum = 1)
    private Integer pageNum;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(required = true, maximum = 100, minimum = 1)
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PaymentNotificationStatus")
    private Integer paymentNotificationStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PendingInvoiceAmountMax")
    private Double pendingInvoiceAmountMax;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PendingInvoiceAmountMin")
    private Double pendingInvoiceAmountMin;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RealName")
    private String realName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReportType")
    private Integer reportType;

    private GetReleasedCustomerListRequest(Builder builder) {
        super(builder);
        this.actualReleaseDateEnd = builder.actualReleaseDateEnd;
        this.actualReleaseDateStart = builder.actualReleaseDateStart;
        this.actualReleaseReason = builder.actualReleaseReason;
        this.businessRelationType = builder.businessRelationType;
        this.cashBalanceMax = builder.cashBalanceMax;
        this.cashBalanceMin = builder.cashBalanceMin;
        this.customerAccount = builder.customerAccount;
        this.customerClassification = builder.customerClassification;
        this.customerPk = builder.customerPk;
        this.customerRebateType = builder.customerRebateType;
        this.pageNum = builder.pageNum;
        this.pageSize = builder.pageSize;
        this.paymentNotificationStatus = builder.paymentNotificationStatus;
        this.pendingInvoiceAmountMax = builder.pendingInvoiceAmountMax;
        this.pendingInvoiceAmountMin = builder.pendingInvoiceAmountMin;
        this.realName = builder.realName;
        this.reportType = builder.reportType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetReleasedCustomerListRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return actualReleaseDateEnd
     */
    public Long getActualReleaseDateEnd() {
        return this.actualReleaseDateEnd;
    }

    /**
     * @return actualReleaseDateStart
     */
    public Long getActualReleaseDateStart() {
        return this.actualReleaseDateStart;
    }

    /**
     * @return actualReleaseReason
     */
    public Integer getActualReleaseReason() {
        return this.actualReleaseReason;
    }

    /**
     * @return businessRelationType
     */
    public Integer getBusinessRelationType() {
        return this.businessRelationType;
    }

    /**
     * @return cashBalanceMax
     */
    public Double getCashBalanceMax() {
        return this.cashBalanceMax;
    }

    /**
     * @return cashBalanceMin
     */
    public Double getCashBalanceMin() {
        return this.cashBalanceMin;
    }

    /**
     * @return customerAccount
     */
    public String getCustomerAccount() {
        return this.customerAccount;
    }

    /**
     * @return customerClassification
     */
    public String getCustomerClassification() {
        return this.customerClassification;
    }

    /**
     * @return customerPk
     */
    public Long getCustomerPk() {
        return this.customerPk;
    }

    /**
     * @return customerRebateType
     */
    public Integer getCustomerRebateType() {
        return this.customerRebateType;
    }

    /**
     * @return pageNum
     */
    public Integer getPageNum() {
        return this.pageNum;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return paymentNotificationStatus
     */
    public Integer getPaymentNotificationStatus() {
        return this.paymentNotificationStatus;
    }

    /**
     * @return pendingInvoiceAmountMax
     */
    public Double getPendingInvoiceAmountMax() {
        return this.pendingInvoiceAmountMax;
    }

    /**
     * @return pendingInvoiceAmountMin
     */
    public Double getPendingInvoiceAmountMin() {
        return this.pendingInvoiceAmountMin;
    }

    /**
     * @return realName
     */
    public String getRealName() {
        return this.realName;
    }

    /**
     * @return reportType
     */
    public Integer getReportType() {
        return this.reportType;
    }

    public static final class Builder extends Request.Builder<GetReleasedCustomerListRequest, Builder> {
        private Long actualReleaseDateEnd; 
        private Long actualReleaseDateStart; 
        private Integer actualReleaseReason; 
        private Integer businessRelationType; 
        private Double cashBalanceMax; 
        private Double cashBalanceMin; 
        private String customerAccount; 
        private String customerClassification; 
        private Long customerPk; 
        private Integer customerRebateType; 
        private Integer pageNum; 
        private Integer pageSize; 
        private Integer paymentNotificationStatus; 
        private Double pendingInvoiceAmountMax; 
        private Double pendingInvoiceAmountMin; 
        private String realName; 
        private Integer reportType; 

        private Builder() {
            super();
        } 

        private Builder(GetReleasedCustomerListRequest request) {
            super(request);
            this.actualReleaseDateEnd = request.actualReleaseDateEnd;
            this.actualReleaseDateStart = request.actualReleaseDateStart;
            this.actualReleaseReason = request.actualReleaseReason;
            this.businessRelationType = request.businessRelationType;
            this.cashBalanceMax = request.cashBalanceMax;
            this.cashBalanceMin = request.cashBalanceMin;
            this.customerAccount = request.customerAccount;
            this.customerClassification = request.customerClassification;
            this.customerPk = request.customerPk;
            this.customerRebateType = request.customerRebateType;
            this.pageNum = request.pageNum;
            this.pageSize = request.pageSize;
            this.paymentNotificationStatus = request.paymentNotificationStatus;
            this.pendingInvoiceAmountMax = request.pendingInvoiceAmountMax;
            this.pendingInvoiceAmountMin = request.pendingInvoiceAmountMin;
            this.realName = request.realName;
            this.reportType = request.reportType;
        } 

        /**
         * <p>The end time of the actual release. The value is a millisecond timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1741008566000</p>
         */
        public Builder actualReleaseDateEnd(Long actualReleaseDateEnd) {
            this.putQueryParameter("ActualReleaseDateEnd", actualReleaseDateEnd);
            this.actualReleaseDateEnd = actualReleaseDateEnd;
            return this;
        }

        /**
         * <p>The start time of the actual release. The value is a millisecond timestamp and cannot be later than the end time.</p>
         * 
         * <strong>example:</strong>
         * <p>1727789348000</p>
         */
        public Builder actualReleaseDateStart(Long actualReleaseDateStart) {
            this.putQueryParameter("ActualReleaseDateStart", actualReleaseDateStart);
            this.actualReleaseDateStart = actualReleaseDateStart;
            return this;
        }

        /**
         * <p>The actual release reason. Valid values:</p>
         * <ul>
         * <li>2: No consumption in 60 days.</li>
         * <li>3: No consumption in the last 12 months.</li>
         * <li>4: No consumption in 90 days.</li>
         * <li>5: Consumption did not reach 10,000 CNY within 12 months after association.</li>
         * <li>6: Distribution relationship unbound through a ticket.</li>
         * <li>7: Customer account closed.</li>
         * <li>10: MaaS association consumption did not meet the standard within 30 days.</li>
         * <li>11: MaaS association consumption did not meet the standard within 60 days.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder actualReleaseReason(Integer actualReleaseReason) {
            this.putQueryParameter("ActualReleaseReason", actualReleaseReason);
            this.actualReleaseReason = actualReleaseReason;
            return this;
        }

        /**
         * <p>The account association type. Valid values:</p>
         * <ul>
         * <li>1: Cloud association.</li>
         * <li>2: MaaS association.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder businessRelationType(Integer businessRelationType) {
            this.putQueryParameter("BusinessRelationType", businessRelationType);
            this.businessRelationType = businessRelationType;
            return this;
        }

        /**
         * <p>The maximum cash balance of the account.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        public Builder cashBalanceMax(Double cashBalanceMax) {
            this.putQueryParameter("CashBalanceMax", cashBalanceMax);
            this.cashBalanceMax = cashBalanceMax;
            return this;
        }

        /**
         * <p>The minimum cash balance of the account.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder cashBalanceMin(Double cashBalanceMin) {
            this.putQueryParameter("CashBalanceMin", cashBalanceMin);
            this.cashBalanceMin = cashBalanceMin;
            return this;
        }

        /**
         * <p>The customer account.</p>
         * 
         * <strong>example:</strong>
         * <p>test_123</p>
         */
        public Builder customerAccount(String customerAccount) {
            this.putQueryParameter("CustomerAccount", customerAccount);
            this.customerAccount = customerAccount;
            return this;
        }

        /**
         * <p>The customer classification. Valid values:</p>
         * <ul>
         * <li>1: Domestic channel.</li>
         * <li>2: Partner customer.</li>
         * <li>3: Associated customer after public pool open report.</li>
         * <li>4: International customer.</li>
         * <li>5: Domestic direct sales.</li>
         * <li>6: Telesales.</li>
         * <li>7: Other.</li>
         * <li>8: Public pool.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder customerClassification(String customerClassification) {
            this.putQueryParameter("CustomerClassification", customerClassification);
            this.customerClassification = customerClassification;
            return this;
        }

        /**
         * <p>The account ID, which is the customer UID.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        public Builder customerPk(Long customerPk) {
            this.putQueryParameter("CustomerPk", customerPk);
            this.customerPk = customerPk;
            return this;
        }

        /**
         * <p>The transaction mode. Valid values:</p>
         * <ul>
         * <li>1: Domestic agency.</li>
         * <li>2: Domestic payment on behalf.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder customerRebateType(Integer customerRebateType) {
            this.putQueryParameter("CustomerRebateType", customerRebateType);
            this.customerRebateType = customerRebateType;
            return this;
        }

        /**
         * <p>The page number. Pages start from 1. Default value: 1.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNum(Integer pageNum) {
            this.putQueryParameter("PageNum", pageNum);
            this.pageNum = pageNum;
            return this;
        }

        /**
         * <p>The number of entries per page. Default value: 50. Maximum value: 100.</p>
         * <p>This parameter is required.</p>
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
         * <p>The notification status for payment on behalf. Valid values:</p>
         * <ul>
         * <li>0: Not pushed.</li>
         * <li>1: Pending to take effect.</li>
         * <li>2: In effect.</li>
         * <li>3: Voided.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder paymentNotificationStatus(Integer paymentNotificationStatus) {
            this.putQueryParameter("PaymentNotificationStatus", paymentNotificationStatus);
            this.paymentNotificationStatus = paymentNotificationStatus;
            return this;
        }

        /**
         * <p>The maximum pending invoice amount.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        public Builder pendingInvoiceAmountMax(Double pendingInvoiceAmountMax) {
            this.putQueryParameter("PendingInvoiceAmountMax", pendingInvoiceAmountMax);
            this.pendingInvoiceAmountMax = pendingInvoiceAmountMax;
            return this;
        }

        /**
         * <p>The minimum pending invoice amount.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder pendingInvoiceAmountMin(Double pendingInvoiceAmountMin) {
            this.putQueryParameter("PendingInvoiceAmountMin", pendingInvoiceAmountMin);
            this.pendingInvoiceAmountMin = pendingInvoiceAmountMin;
            return this;
        }

        /**
         * <p>The real-name verification name.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhang San</p>
         */
        public Builder realName(String realName) {
            this.putQueryParameter("RealName", realName);
            this.realName = realName;
            return this;
        }

        /**
         * <p>The report type. Valid values:</p>
         * <ul>
         * <li>1: Purely new customer.</li>
         * <li>2: Public pool without consumption.</li>
         * <li>3: Opportunity report.</li>
         * <li>4: Public pool with consumption.
         * For MaaS associations, valid values are 1 (Purely new customer) and 2 (Existing account customer).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder reportType(Integer reportType) {
            this.putQueryParameter("ReportType", reportType);
            this.reportType = reportType;
            return this;
        }

        @Override
        public GetReleasedCustomerListRequest build() {
            return new GetReleasedCustomerListRequest(this);
        } 

    } 

}
