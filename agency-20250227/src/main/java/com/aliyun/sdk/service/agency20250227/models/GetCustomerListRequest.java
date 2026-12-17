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
 * {@link GetCustomerListRequest} extends {@link RequestModel}
 *
 * <p>GetCustomerListRequest</p>
 */
public class GetCustomerListRequest extends Request {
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
    @com.aliyun.core.annotation.NameInMap("GlobalConsumptionTag")
    private java.util.List<String> globalConsumptionTag;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IsNewCustomer")
    private Integer isNewCustomer;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaasConsumptionTag")
    private java.util.List<String> maasConsumptionTag;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaasLibraryType")
    private Integer maasLibraryType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNum")
    @com.aliyun.core.annotation.Validation(required = true, minimum = 1)
    private Integer pageNum;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(maximum = 20, minimum = 1)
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
    @com.aliyun.core.annotation.NameInMap("PlanReleaseDateEnd")
    private Long planReleaseDateEnd;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PlanReleaseDateStart")
    private Long planReleaseDateStart;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PlanReleaseReason")
    private Integer planReleaseReason;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RealName")
    private String realName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReportType")
    private Integer reportType;

    private GetCustomerListRequest(Builder builder) {
        super(builder);
        this.businessRelationType = builder.businessRelationType;
        this.cashBalanceMax = builder.cashBalanceMax;
        this.cashBalanceMin = builder.cashBalanceMin;
        this.customerAccount = builder.customerAccount;
        this.customerClassification = builder.customerClassification;
        this.customerPk = builder.customerPk;
        this.customerRebateType = builder.customerRebateType;
        this.globalConsumptionTag = builder.globalConsumptionTag;
        this.isNewCustomer = builder.isNewCustomer;
        this.maasConsumptionTag = builder.maasConsumptionTag;
        this.maasLibraryType = builder.maasLibraryType;
        this.pageNum = builder.pageNum;
        this.pageSize = builder.pageSize;
        this.paymentNotificationStatus = builder.paymentNotificationStatus;
        this.pendingInvoiceAmountMax = builder.pendingInvoiceAmountMax;
        this.pendingInvoiceAmountMin = builder.pendingInvoiceAmountMin;
        this.planReleaseDateEnd = builder.planReleaseDateEnd;
        this.planReleaseDateStart = builder.planReleaseDateStart;
        this.planReleaseReason = builder.planReleaseReason;
        this.realName = builder.realName;
        this.reportType = builder.reportType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetCustomerListRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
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
     * @return globalConsumptionTag
     */
    public java.util.List<String> getGlobalConsumptionTag() {
        return this.globalConsumptionTag;
    }

    /**
     * @return isNewCustomer
     */
    public Integer getIsNewCustomer() {
        return this.isNewCustomer;
    }

    /**
     * @return maasConsumptionTag
     */
    public java.util.List<String> getMaasConsumptionTag() {
        return this.maasConsumptionTag;
    }

    /**
     * @return maasLibraryType
     */
    public Integer getMaasLibraryType() {
        return this.maasLibraryType;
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
     * @return planReleaseDateEnd
     */
    public Long getPlanReleaseDateEnd() {
        return this.planReleaseDateEnd;
    }

    /**
     * @return planReleaseDateStart
     */
    public Long getPlanReleaseDateStart() {
        return this.planReleaseDateStart;
    }

    /**
     * @return planReleaseReason
     */
    public Integer getPlanReleaseReason() {
        return this.planReleaseReason;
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

    public static final class Builder extends Request.Builder<GetCustomerListRequest, Builder> {
        private Integer businessRelationType; 
        private Double cashBalanceMax; 
        private Double cashBalanceMin; 
        private String customerAccount; 
        private String customerClassification; 
        private Long customerPk; 
        private Integer customerRebateType; 
        private java.util.List<String> globalConsumptionTag; 
        private Integer isNewCustomer; 
        private java.util.List<String> maasConsumptionTag; 
        private Integer maasLibraryType; 
        private Integer pageNum; 
        private Integer pageSize; 
        private Integer paymentNotificationStatus; 
        private Double pendingInvoiceAmountMax; 
        private Double pendingInvoiceAmountMin; 
        private Long planReleaseDateEnd; 
        private Long planReleaseDateStart; 
        private Integer planReleaseReason; 
        private String realName; 
        private Integer reportType; 

        private Builder() {
            super();
        } 

        private Builder(GetCustomerListRequest request) {
            super(request);
            this.businessRelationType = request.businessRelationType;
            this.cashBalanceMax = request.cashBalanceMax;
            this.cashBalanceMin = request.cashBalanceMin;
            this.customerAccount = request.customerAccount;
            this.customerClassification = request.customerClassification;
            this.customerPk = request.customerPk;
            this.customerRebateType = request.customerRebateType;
            this.globalConsumptionTag = request.globalConsumptionTag;
            this.isNewCustomer = request.isNewCustomer;
            this.maasConsumptionTag = request.maasConsumptionTag;
            this.maasLibraryType = request.maasLibraryType;
            this.pageNum = request.pageNum;
            this.pageSize = request.pageSize;
            this.paymentNotificationStatus = request.paymentNotificationStatus;
            this.pendingInvoiceAmountMax = request.pendingInvoiceAmountMax;
            this.pendingInvoiceAmountMin = request.pendingInvoiceAmountMin;
            this.planReleaseDateEnd = request.planReleaseDateEnd;
            this.planReleaseDateStart = request.planReleaseDateStart;
            this.planReleaseReason = request.planReleaseReason;
            this.realName = request.realName;
            this.reportType = request.reportType;
        } 

        /**
         * <p>The account association type. Valid values:</p>
         * <ul>
         * <li>3: Cloud association only.</li>
         * <li>4: MaaS association only.</li>
         * <li>5: Dual association.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>3</p>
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
         * <p>The customer classification. This is mainly used to determine partner performance and commission calculations. Valid values:</p>
         * <ul>
         * <li>1: Domestic channel.</li>
         * <li>2: Partner customer.</li>
         * <li>3: Customer associated after public pool open report.</li>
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
         * <p>The account ID of the customer.</p>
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
         * <p>The global consumption tags. Multiple values are supported. Pass the Chinese tags. Valid values: 头部客户, 重点客户, 腰部客户, and 其他客户.</p>
         */
        public Builder globalConsumptionTag(java.util.List<String> globalConsumptionTag) {
            String globalConsumptionTagShrink = shrink(globalConsumptionTag, "GlobalConsumptionTag", "json");
            this.putQueryParameter("GlobalConsumptionTag", globalConsumptionTagShrink);
            this.globalConsumptionTag = globalConsumptionTag;
            return this;
        }

        /**
         * <p>Specifies whether the customer is a new customer. Valid values:</p>
         * <ul>
         * <li>0: Not a new customer.</li>
         * <li>1: New customer.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder isNewCustomer(Integer isNewCustomer) {
            this.putQueryParameter("IsNewCustomer", isNewCustomer);
            this.isNewCustomer = isNewCustomer;
            return this;
        }

        /**
         * <p>The MaaS consumption tags. Multiple values are supported. Pass the Chinese tags. Valid values: MaaS重点 and MaaS其他.</p>
         */
        public Builder maasConsumptionTag(java.util.List<String> maasConsumptionTag) {
            String maasConsumptionTagShrink = shrink(maasConsumptionTag, "MaasConsumptionTag", "json");
            this.putQueryParameter("MaasConsumptionTag", maasConsumptionTagShrink);
            this.maasConsumptionTag = maasConsumptionTag;
            return this;
        }

        /**
         * <p>The library to which you associate the MaaS customer. Valid values:</p>
         * <ul>
         * <li>1: Dynamic library. Occupies a capacity slot for job personnel. If the consumption reaches the standard within 30 days after you associate the customer, the customer is transferred to the locked library and the capacity slot is released.</li>
         * <li>2: Locked library. Has no capacity limit. If the consumption fails to reach the standard for 60 consecutive days, the customer is automatically dissociated.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder maasLibraryType(Integer maasLibraryType) {
            this.putQueryParameter("MaasLibraryType", maasLibraryType);
            this.maasLibraryType = maasLibraryType;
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
         * <p>The number of entries per page. Default value: 10. Maximum value: 20.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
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
         * <p>The end time of the planned release. The value is a millisecond timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1741008566000</p>
         */
        public Builder planReleaseDateEnd(Long planReleaseDateEnd) {
            this.putQueryParameter("PlanReleaseDateEnd", planReleaseDateEnd);
            this.planReleaseDateEnd = planReleaseDateEnd;
            return this;
        }

        /**
         * <p>The start time of the planned release. The value is a millisecond timestamp and cannot be later than the end time.</p>
         * 
         * <strong>example:</strong>
         * <p>1727789348000</p>
         */
        public Builder planReleaseDateStart(Long planReleaseDateStart) {
            this.putQueryParameter("PlanReleaseDateStart", planReleaseDateStart);
            this.planReleaseDateStart = planReleaseDateStart;
            return this;
        }

        /**
         * <p>The planned release reason. Valid values:</p>
         * <ul>
         * <li>2: No consumption for 60 days.</li>
         * <li>3: No consumption in the last 12 months.</li>
         * <li>4: No consumption for 90 days.</li>
         * <li>5: Consumption did not reach 10,000 CNY within 12 months of association.</li>
         * <li>6: Distribution relationship unbound through a ticket.</li>
         * <li>7: Customer account closed.</li>
         * <li>10: MaaS association consumption did not reach the standard within 30 days.</li>
         * <li>11: MaaS association consumption did not reach the standard within 60 days.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder planReleaseReason(Integer planReleaseReason) {
            this.putQueryParameter("PlanReleaseReason", planReleaseReason);
            this.planReleaseReason = planReleaseReason;
            return this;
        }

        /**
         * <p>The real-name authentication name.</p>
         * 
         * <strong>example:</strong>
         * <p>John Doe</p>
         */
        public Builder realName(String realName) {
            this.putQueryParameter("RealName", realName);
            this.realName = realName;
            return this;
        }

        /**
         * <p>The report type. Valid values:</p>
         * <ul>
         * <li>1: Purely new.</li>
         * <li>2: Public pool without consumption.</li>
         * <li>3: Opportunity report.</li>
         * <li>4: Public pool with consumption.
         * For MaaS associations, the valid values are:</li>
         * <li>1: Purely new.</li>
         * <li>2: Existing account customer.</li>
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
        public GetCustomerListRequest build() {
            return new GetCustomerListRequest(this);
        } 

    } 

}
